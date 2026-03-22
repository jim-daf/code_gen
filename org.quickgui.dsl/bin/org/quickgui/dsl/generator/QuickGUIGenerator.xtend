package org.quickgui.dsl.generator

import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.generator.AbstractGenerator
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.eclipse.xtext.generator.IGeneratorContext
import org.quickgui.dsl.quickGUI.Program
import org.quickgui.dsl.quickGUI.Window
import org.quickgui.dsl.quickGUI.Panel
import org.quickgui.dsl.quickGUI.Label
import org.quickgui.dsl.quickGUI.Button
import org.quickgui.dsl.quickGUI.TextField
import org.quickgui.dsl.quickGUI.TextArea
import org.quickgui.dsl.quickGUI.CheckBox
import org.quickgui.dsl.quickGUI.ComboBox
import org.quickgui.dsl.quickGUI.Slider
import org.quickgui.dsl.quickGUI.Separator
import org.quickgui.dsl.quickGUI.Element
import org.quickgui.dsl.quickGUI.WhenRule
import org.quickgui.dsl.quickGUI.OnBlock
import org.quickgui.dsl.quickGUI.ClassifyEntry
import java.util.List
import java.util.ArrayList

/**
 * QuickGUI Code Generator
 * 
 * Transforms .qg DSL files into self-contained Java Swing source files.
 * Applies auto-layout intelligence during generation:
 *   - Window level: BorderLayout with header labels in NORTH, trailing buttons in SOUTH
 *   - Panel level: form-like → GridLayout(rows, 2), toolbar-like → FlowLayout,
 *     status-bar-like → FlowLayout, otherwise → vertical GridLayout
 *   - TextArea detection: if a TextArea exists among center children, it gets CENTER
 * 
 * Also generates behavioral code for when/classify/on rules (slider change listeners
 * that show/hide conditional panels dynamically).
 */
class QuickGUIGenerator extends AbstractGenerator {

    // Counter for generating unique variable names
    var int varCounter = 0

    override void doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
        for (program : resource.allContents.filter(Program).toIterable) {
            val window = program.window
            val className = toClassName(window.title)
            fsa.generateFile(className + ".java", generateWindowClass(window, className))
        }
    }

    // =========================================================================
    // Window-level code generation
    // =========================================================================

    def String generateWindowClass(Window window, String className) {
        varCounter = 0

        // Split children into header (leading labels), center, and footer (trailing buttons)
        val children = window.elements
        val headerEnd = countLeadingLabels(children)
        val footerStart = countTrailingButtons(children, headerEnd)

        val header = children.subList(0, headerEnd)
        val center = children.subList(headerEnd, footerStart)
        val footer = children.subList(footerStart, children.size)

        '''
        import javax.swing.*;
        import java.awt.*;
        import javax.swing.event.ChangeListener;
        import javax.swing.event.ChangeEvent;
        
        public class «className» {
            public static void main(String[] args) {
                SwingUtilities.invokeLater(() -> {
                    JFrame frame = new JFrame("«escapeJava(window.title)»");
                    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    «IF window.size !== null»
                    frame.setSize(«window.size.width», «window.size.height»);
                    «ELSE»
                    frame.setSize(400, 300);
                    «ENDIF»
                    frame.setLayout(new BorderLayout());
        
                    «IF !header.isEmpty»
                    // --- NORTH region: header labels ---
                    «generateHeaderRegion(header)»
                    «ENDIF»
        
                    «IF !center.isEmpty»
                    // --- CENTER region: content ---
                    «generateCenterRegion(center)»
                    «ENDIF»
        
                    «IF !footer.isEmpty»
                    // --- SOUTH region: trailing buttons ---
                    «generateFooterRegion(footer)»
                    «ENDIF»
        
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
                });
            }
        }
        '''
    }

    // =========================================================================
    // Header region — leading labels (bold, 14pt)
    // =========================================================================

    def String generateHeaderRegion(List<Element> labels) {
        '''
        JPanel headerPanel = new JPanel(new GridLayout(«labels.size», 1));
        «FOR label : labels»
        «val lbl = label as Label»
        JLabel headerLabel«varCounter» = new JLabel("«escapeJava(lbl.text)»");
        headerLabel«varCounter».setFont(new Font(headerLabel«varCounter».getFont().getName(), Font.BOLD, 14));
        headerPanel.add(headerLabel«varCounter»);
        «{ varCounter++ ; "" }»
        «ENDFOR»
        frame.add(headerPanel, BorderLayout.NORTH);
        '''
    }

    // =========================================================================
    // Footer region — trailing buttons (centered FlowLayout)
    // =========================================================================

    def String generateFooterRegion(List<Element> buttons) {
        '''
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        «FOR btn : buttons»
        «val b = btn as Button»
        buttonPanel.add(new JButton("«escapeJava(b.text)»"));
        «ENDFOR»
        frame.add(buttonPanel, BorderLayout.SOUTH);
        '''
    }

    // =========================================================================
    // Center region — auto-layout based on content structure
    // =========================================================================

    def String generateCenterRegion(List<Element> center) {
        // Check if there's a standalone TextArea in center (not inside a panel)
        val textAreaIndex = findStandaloneTextArea(center)

        if (textAreaIndex >= 0) {
            // TextArea-centric layout: toolbar NORTH, textarea CENTER, status SOUTH
            generateTextAreaCentricLayout(center, textAreaIndex)
        } else if (center.size == 1) {
            generateSingleCenterElement(center.get(0))
        } else {
            // Multiple panels / elements — stack in a GridLayout
            generateStackedCenterPanels(center)
        }
    }

    def String generateTextAreaCentricLayout(List<Element> center, int taIndex) {
        val before = center.subList(0, taIndex)
        val ta = center.get(taIndex) as TextArea
        val after = center.subList(taIndex + 1, center.size)

        '''
        «IF !before.isEmpty»
        «FOR el : before»
        «generateTopLevelElement(el, "BorderLayout.NORTH")»
        «ENDFOR»
        «ENDIF»
        
        // --- TextArea "«ta.name»" — gets CENTER (maximum space) ---
        «val taVar = toVarName(ta.name) + "Area"»
        JTextArea «taVar» = new JTextArea(«IF ta.rows !== null»«ta.rows.value»«ELSE»5«ENDIF», «IF ta.cols !== null»«ta.cols.value»«ELSE»30«ENDIF»);
        «taVar».setLineWrap(true);
        «taVar».setWrapStyleWord(true);
        JScrollPane «toVarName(ta.name)»Scroll = new JScrollPane(«taVar»);
        frame.add(«toVarName(ta.name)»Scroll, BorderLayout.CENTER);
        
        «IF !after.isEmpty»
        «FOR el : after»
        «generateTopLevelElement(el, "BorderLayout.SOUTH")»
        «ENDFOR»
        «ENDIF»
        '''
    }

    def String generateSingleCenterElement(Element el) {
        '''
        «generateTopLevelElement(el, "BorderLayout.CENTER")»
        '''
    }

    def String generateStackedCenterPanels(List<Element> center) {
        '''
        JPanel centerPanel = new JPanel(new GridLayout(«center.size», 1));
        «FOR el : center»
        «IF el instanceof Panel»
        «generatePanel(el as Panel, "centerPanel")»
        «ELSE»
        «generateWidget(el, "centerPanel")»
        «ENDIF»
        «ENDFOR»
        frame.add(centerPanel, BorderLayout.CENTER);
        '''
    }

    // =========================================================================
    // Top-level element (adds directly to frame at a given position)
    // =========================================================================

    def String generateTopLevelElement(Element el, String position) {
        if (el instanceof Panel) {
            val panel = el as Panel
            val panelVar = toVarName(panel.title) + "Panel"
            '''
            «generatePanelContent(panel, panelVar)»
            frame.add(«panelVar», «position»);
            '''
        } else {
            '''
            «generateWidget(el, "frame")»
            '''
        }
    }

    // =========================================================================
    // Panel generation — auto-detects layout type
    // =========================================================================

    def String generatePanel(Panel panel, String parentVar) {
        val panelVar = toVarName(panel.title) + "Panel"
        '''
        «generatePanelContent(panel, panelVar)»
        «parentVar».add(«panelVar»);
        '''
    }

    def String generatePanelContent(Panel panel, String panelVar) {
        val elements = panel.elements
        val widgetElements = elements.filter[!(it instanceof WhenRule)].toList
        val whenRules = elements.filter(WhenRule).toList

        // Determine panel type
        if (isFormLike(widgetElements)) {
            generateFormPanel(panel, panelVar, widgetElements, whenRules)
        } else if (isToolbarLike(widgetElements)) {
            generateToolbarPanel(panel, panelVar, widgetElements, whenRules)
        } else if (isStatusBarLike(widgetElements)) {
            generateStatusBarPanel(panel, panelVar, widgetElements, whenRules)
        } else if (hasOnlyCheckBoxes(widgetElements)) {
            generateCheckBoxPanel(panel, panelVar, widgetElements, whenRules)
        } else {
            generateGenericPanel(panel, panelVar, widgetElements, whenRules)
        }
    }

    // --- Form-like panel: label+input pairs → GridLayout(rows, 2) ---

    def String generateFormPanel(Panel panel, String panelVar, List<Element> elements, List<WhenRule> whenRules) {
        // Count form rows
        val rows = countFormRows(elements)

        '''
        // Panel "«panel.title»" — auto-detected as form-like → GridLayout(«rows», 2)
        «IF whenRules.isEmpty»
        JPanel «panelVar» = new JPanel(new GridLayout(«rows», 2, 5, 5));
        «ELSE»
        JPanel «panelVar»Inner = new JPanel(new GridLayout(«rows», 2, 5, 5));
        «ENDIF»
        «val targetPanel = if (whenRules.isEmpty) panelVar else panelVar + "Inner"»
        «panelVar»«IF !whenRules.isEmpty»Inner«ENDIF».setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), "«escapeJava(panel.title)»"));
        «generateFormRows(elements, targetPanel)»
        «IF !whenRules.isEmpty»
        JPanel «panelVar» = new JPanel();
        «panelVar».setLayout(new BoxLayout(«panelVar», BoxLayout.Y_AXIS));
        «panelVar»Inner.setAlignmentX(Component.LEFT_ALIGNMENT);
        «panelVar».add(«panelVar»Inner);
        «FOR rule : whenRules»
        «generateWhenRule(rule, panelVar)»
        «ENDFOR»
        «ENDIF»
        '''
    }

    def String generateFormRows(List<Element> elements, String panelVar) {
        val sb = new StringBuilder
        var i = 0
        while (i < elements.size) {
            val el = elements.get(i)
            if (el instanceof Label && i + 1 < elements.size && isInputWidget(elements.get(i + 1))) {
                sb.append(generateWidget(el, panelVar))
                sb.append(generateWidget(elements.get(i + 1), panelVar))
                i = i + 2
            } else if (el instanceof Label) {
                sb.append(generateWidget(el, panelVar))
                sb.append(panelVar).append('''.add(new JLabel());  // empty cell
''')
                i = i + 1
            } else {
                sb.append(panelVar).append('''.add(new JLabel());  // empty cell
''')
                sb.append(generateWidget(el, panelVar))
                i = i + 1
            }
        }
        return sb.toString
    }

    // --- Toolbar-like panel: only buttons, separators, combos ---

    def String generateToolbarPanel(Panel panel, String panelVar, List<Element> elements, List<WhenRule> whenRules) {
        '''
        // Panel "«panel.title»" — auto-detected as toolbar-like → FlowLayout
        JPanel «panelVar» = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
        «panelVar».setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), "«escapeJava(panel.title)»"));
        «FOR el : elements»
        «generateWidget(el, panelVar)»
        «ENDFOR»
        '''
    }

    // --- Status-bar-like panel: only labels ---

    def String generateStatusBarPanel(Panel panel, String panelVar, List<Element> elements, List<WhenRule> whenRules) {
        '''
        // Panel "«panel.title»" — auto-detected as status-bar-like → FlowLayout
        JPanel «panelVar» = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 2));
        «panelVar».setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), "«escapeJava(panel.title)»"));
        «FOR el : elements»
        «generateWidget(el, panelVar)»
        «ENDFOR»
        '''
    }

    // --- CheckBox-only panel: vertical stack ---

    def String generateCheckBoxPanel(Panel panel, String panelVar, List<Element> elements, List<WhenRule> whenRules) {
        '''
        // Panel "«panel.title»" — only checkboxes → vertical stack
        JPanel «panelVar» = new JPanel(new GridLayout(«elements.size», 1));
        «panelVar».setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), "«escapeJava(panel.title)»"));
        «FOR el : elements»
        «generateWidget(el, panelVar)»
        «ENDFOR»
        '''
    }

    // --- Generic panel: vertical grid ---

    def String generateGenericPanel(Panel panel, String panelVar, List<Element> elements, List<WhenRule> whenRules) {
        '''
        JPanel «panelVar» = new JPanel(new GridLayout(«elements.size», 1, 0, 5));
        «panelVar».setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), "«escapeJava(panel.title)»"));
        «FOR el : elements»
        «generateWidget(el, panelVar)»
        «ENDFOR»
        «IF !whenRules.isEmpty»
        «FOR rule : whenRules»
        «generateWhenRule(rule, panelVar)»
        «ENDFOR»
        «ENDIF»
        '''
    }

    // =========================================================================
    // Individual widget generation
    // =========================================================================

    def String generateWidget(Element el, String parentVar) {
        switch el {
            Label:     generateLabel(el, parentVar)
            Button:    generateButton(el, parentVar)
            TextField: generateTextField(el, parentVar)
            TextArea:  generateTextAreaWidget(el, parentVar)
            CheckBox:  generateCheckBox(el, parentVar)
            ComboBox:  generateComboBox(el, parentVar)
            Slider:    generateSlider(el, parentVar)
            Separator: generateSeparator(el, parentVar)
            default: ""
        }
    }

    def String generateLabel(Label label, String parentVar) {
        '''«parentVar».add(new JLabel("«escapeJava(label.text)»"));
        '''
    }

    def String generateButton(Button button, String parentVar) {
        '''«parentVar».add(new JButton("«escapeJava(button.text)»"));
        '''
    }

    def String generateTextField(TextField tf, String parentVar) {
        val cols = if (tf.columns !== null) tf.columns.value else 20
        '''«parentVar».add(new JTextField(«cols»));
        '''
    }

    def String generateTextAreaWidget(TextArea ta, String parentVar) {
        val rows = if (ta.rows !== null) ta.rows.value else 5
        val cols = if (ta.cols !== null) ta.cols.value else 30
        val varName = toVarName(ta.name) + "Area"
        '''
        JTextArea «varName» = new JTextArea(«rows», «cols»);
        «varName».setLineWrap(true);
        «varName».setWrapStyleWord(true);
        «parentVar».add(new JScrollPane(«varName»));
        '''
    }

    def String generateCheckBox(CheckBox cb, String parentVar) {
        '''«parentVar».add(new JCheckBox("«escapeJava(cb.text)»"));
        '''
    }

    def String generateComboBox(ComboBox cb, String parentVar) {
        val items = cb.items.items.map['''"«escapeJava(it)»"'''].join(", ")
        '''«parentVar».add(new JComboBox<>(new String[]{«items»}));
        '''
    }

    def String generateSlider(Slider slider, String parentVar) {
        val varName = toVarName(slider.name) + "Slider"
        '''
        JSlider «varName» = new JSlider(«slider.range.min», «slider.range.max», «slider.value.value»);
        «parentVar».add(«varName»);
        '''
    }

    def String generateSeparator(Separator sep, String parentVar) {
        '''«parentVar».add(new JSeparator(SwingConstants.VERTICAL));
        '''
    }

    // =========================================================================
    // Behavioral rule generation (when / classify / on)
    // =========================================================================

    def String generateWhenRule(WhenRule rule, String panelVar) {
        val sliderVar = toVarName(rule.target) + "Slider"
        val entries = rule.classify.entries

        '''
        // --- Behavior: when "«rule.target»" changes ---
        «FOR onBlock : rule.onBlocks»
        «val groupVar = toVarName(onBlock.category) + "Group"»
        JPanel «groupVar» = new JPanel();
        «groupVar».setLayout(new BoxLayout(«groupVar», BoxLayout.Y_AXIS));
        «groupVar».setAlignmentX(Component.LEFT_ALIGNMENT);
        «FOR el : onBlock.elements»
        «generateWidget(el, groupVar)»
        «ENDFOR»
        «groupVar».setVisible(«isInitiallyVisible(rule, onBlock)»);
        «panelVar».add(«groupVar»);
        «ENDFOR»
        
        «sliderVar».addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int val = «sliderVar».getValue();
                «FOR onBlock : rule.onBlocks»
                «val groupVar = toVarName(onBlock.category) + "Group"»
                «groupVar».setVisible(«generateCategoryCondition(onBlock.category, entries)»);
                «ENDFOR»
                «panelVar».revalidate();
                «panelVar».repaint();
            }
        });
        '''
    }

    def String generateCategoryCondition(String category, List<ClassifyEntry> entries) {
        val matching = entries.filter[it.category == category]
        if (matching.isEmpty) {
            return "false"
        }
        matching.map['''(val >= «it.range.min» && val <= «it.range.max»)'''].join(" || ")
    }

    def String isInitiallyVisible(WhenRule rule, OnBlock onBlock) {
        // Check if the initial slider value falls into this category
        val initialValue = rule.eContainer.eContents
            .filter(Slider)
            .filter[it.name == rule.target]
            .head
        if (initialValue !== null) {
            val v = initialValue.value.value
            for (entry : rule.classify.entries) {
                if (v >= entry.range.min && v <= entry.range.max) {
                    if (entry.category == onBlock.category) {
                        return "true"
                    }
                }
            }
        }
        return "false"
    }

    // =========================================================================
    // Auto-layout detection helpers
    // =========================================================================

    // A panel is form-like if it contains label + input widget pairs
    def boolean isFormLike(List<Element> elements) {
        for (var i = 0; i < elements.size - 1; i++) {
            if (elements.get(i) instanceof Label && isInputWidget(elements.get(i + 1))) {
                return true
            }
        }
        return false
    }

    def boolean isInputWidget(Element el) {
        el instanceof TextField || el instanceof TextArea ||
        el instanceof ComboBox || el instanceof Slider || el instanceof CheckBox
    }

    // Toolbar = only buttons, separators, combos
    def boolean isToolbarLike(List<Element> elements) {
        if (elements.isEmpty) return false
        elements.forall[it instanceof Button || it instanceof Separator || it instanceof ComboBox]
    }

    // Status bar = only labels
    def boolean isStatusBarLike(List<Element> elements) {
        if (elements.isEmpty) return false
        elements.forall[it instanceof Label]
    }

    // Only checkboxes
    def boolean hasOnlyCheckBoxes(List<Element> elements) {
        if (elements.isEmpty) return false
        elements.forall[it instanceof CheckBox]
    }

    // Count leading labels at start of children list
    def int countLeadingLabels(List<Element> elements) {
        var count = 0
        for (el : elements) {
            if (el instanceof Label) count++ else return count
        }
        return count
    }

    // Find where trailing buttons start
    def int countTrailingButtons(List<Element> elements, int headerEnd) {
        var footerStart = elements.size
        while (footerStart > headerEnd && elements.get(footerStart - 1) instanceof Button) {
            footerStart--
        }
        return footerStart
    }

    // Count form rows (label+input pairs, standalone labels, standalone inputs)
    def int countFormRows(List<Element> elements) {
        var rows = 0
        var i = 0
        while (i < elements.size) {
            if (elements.get(i) instanceof Label && i + 1 < elements.size && isInputWidget(elements.get(i + 1))) {
                rows++
                i = i + 2
            } else {
                rows++
                i++
            }
        }
        return rows
    }

    // Find a standalone TextArea (not inside a panel) in the children list
    def int findStandaloneTextArea(List<Element> elements) {
        for (var i = 0; i < elements.size; i++) {
            if (elements.get(i) instanceof TextArea) return i
        }
        return -1
    }

    // =========================================================================
    // String utilities
    // =========================================================================

    // "Customer Survey" → "CustomerSurvey"
    def String toClassName(String title) {
        title.split("\\s+").map[it.toFirstUpper].join.replaceAll("[^a-zA-Z0-9]", "")
    }

    // "rating" → "rating",  "good Feedback" → "goodFeedback"
    def String toVarName(String name) {
        val parts = name.split("\\s+")
        if (parts.size == 1) return parts.get(0).toFirstLower
        val first = parts.get(0).toFirstLower
        val rest = parts.drop(1).map[it.toFirstUpper].join
        return first + rest
    }

    // Escape special characters for Java strings
    def String escapeJava(String s) {
        s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n")
    }
}
