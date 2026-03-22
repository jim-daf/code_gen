package org.quickgui.dsl.generator;

import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import java.util.List;
import java.util.Objects;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.generator.AbstractGenerator;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;
import org.eclipse.xtext.xbase.lib.Conversions;
import org.eclipse.xtext.xbase.lib.Functions.Function1;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.IteratorExtensions;
import org.eclipse.xtext.xbase.lib.ListExtensions;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.quickgui.dsl.quickGUI.Button;
import org.quickgui.dsl.quickGUI.CheckBox;
import org.quickgui.dsl.quickGUI.ClassifyEntry;
import org.quickgui.dsl.quickGUI.ColsClause;
import org.quickgui.dsl.quickGUI.ColumnsClause;
import org.quickgui.dsl.quickGUI.ComboBox;
import org.quickgui.dsl.quickGUI.Element;
import org.quickgui.dsl.quickGUI.Label;
import org.quickgui.dsl.quickGUI.OnBlock;
import org.quickgui.dsl.quickGUI.Panel;
import org.quickgui.dsl.quickGUI.Program;
import org.quickgui.dsl.quickGUI.RowsClause;
import org.quickgui.dsl.quickGUI.Separator;
import org.quickgui.dsl.quickGUI.SizeClause;
import org.quickgui.dsl.quickGUI.Slider;
import org.quickgui.dsl.quickGUI.TextArea;
import org.quickgui.dsl.quickGUI.TextField;
import org.quickgui.dsl.quickGUI.WhenRule;
import org.quickgui.dsl.quickGUI.Window;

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
@SuppressWarnings("all")
public class QuickGUIGenerator extends AbstractGenerator {
  private int varCounter = 0;

  @Override
  public void doGenerate(final Resource resource, final IFileSystemAccess2 fsa, final IGeneratorContext context) {
    Iterable<Program> _iterable = IteratorExtensions.<Program>toIterable(Iterators.<Program>filter(resource.getAllContents(), Program.class));
    for (final Program program : _iterable) {
      {
        final Window window = program.getWindow();
        final String className = this.toClassName(window.getTitle());
        fsa.generateFile((className + ".java"), this.generateWindowClass(window, className));
      }
    }
  }

  public String generateWindowClass(final Window window, final String className) {
    String _xblockexpression = null;
    {
      this.varCounter = 0;
      final EList<Element> children = window.getElements();
      final int headerEnd = this.countLeadingLabels(children);
      final int footerStart = this.countTrailingButtons(children, headerEnd);
      final List<Element> header = children.subList(0, headerEnd);
      final List<Element> center = children.subList(headerEnd, footerStart);
      final List<Element> footer = children.subList(footerStart, children.size());
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("import javax.swing.*;");
      _builder.newLine();
      _builder.append("import java.awt.*;");
      _builder.newLine();
      _builder.append("import javax.swing.event.ChangeListener;");
      _builder.newLine();
      _builder.append("import javax.swing.event.ChangeEvent;");
      _builder.newLine();
      _builder.newLine();
      _builder.append("public class ");
      _builder.append(className);
      _builder.append(" {");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("public static void main(String[] args) {");
      _builder.newLine();
      _builder.append("        ");
      _builder.append("SwingUtilities.invokeLater(() -> {");
      _builder.newLine();
      _builder.append("            ");
      _builder.append("JFrame frame = new JFrame(\"");
      String _escapeJava = this.escapeJava(window.getTitle());
      _builder.append(_escapeJava, "            ");
      _builder.append("\");");
      _builder.newLineIfNotEmpty();
      _builder.append("            ");
      _builder.append("frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);");
      _builder.newLine();
      {
        SizeClause _size = window.getSize();
        boolean _tripleNotEquals = (_size != null);
        if (_tripleNotEquals) {
          _builder.append("            ");
          _builder.append("frame.setSize(");
          int _width = window.getSize().getWidth();
          _builder.append(_width, "            ");
          _builder.append(", ");
          int _height = window.getSize().getHeight();
          _builder.append(_height, "            ");
          _builder.append(");");
          _builder.newLineIfNotEmpty();
        } else {
          _builder.append("            ");
          _builder.append("frame.setSize(400, 300);");
          _builder.newLine();
        }
      }
      _builder.append("            ");
      _builder.append("frame.setLayout(new BorderLayout());");
      _builder.newLine();
      _builder.newLine();
      {
        boolean _isEmpty = header.isEmpty();
        boolean _not = (!_isEmpty);
        if (_not) {
          _builder.append("            ");
          _builder.append("// --- NORTH region: header labels ---");
          _builder.newLine();
          _builder.append("            ");
          String _generateHeaderRegion = this.generateHeaderRegion(header);
          _builder.append(_generateHeaderRegion, "            ");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      {
        boolean _isEmpty_1 = center.isEmpty();
        boolean _not_1 = (!_isEmpty_1);
        if (_not_1) {
          _builder.append("            ");
          _builder.append("// --- CENTER region: content ---");
          _builder.newLine();
          _builder.append("            ");
          String _generateCenterRegion = this.generateCenterRegion(center);
          _builder.append(_generateCenterRegion, "            ");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      {
        boolean _isEmpty_2 = footer.isEmpty();
        boolean _not_2 = (!_isEmpty_2);
        if (_not_2) {
          _builder.append("            ");
          _builder.append("// --- SOUTH region: trailing buttons ---");
          _builder.newLine();
          _builder.append("            ");
          String _generateFooterRegion = this.generateFooterRegion(footer);
          _builder.append(_generateFooterRegion, "            ");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      _builder.append("            ");
      _builder.append("frame.setLocationRelativeTo(null);");
      _builder.newLine();
      _builder.append("            ");
      _builder.append("frame.setVisible(true);");
      _builder.newLine();
      _builder.append("        ");
      _builder.append("});");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("}");
      _builder.newLine();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateHeaderRegion(final List<Element> labels) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("JPanel headerPanel = new JPanel(new GridLayout(");
    int _size = labels.size();
    _builder.append(_size);
    _builder.append(", 1));");
    _builder.newLineIfNotEmpty();
    {
      for(final Element label : labels) {
        final Label lbl = ((Label) label);
        _builder.newLineIfNotEmpty();
        _builder.append("JLabel headerLabel");
        _builder.append(this.varCounter);
        _builder.append(" = new JLabel(\"");
        String _escapeJava = this.escapeJava(lbl.getText());
        _builder.append(_escapeJava);
        _builder.append("\");");
        _builder.newLineIfNotEmpty();
        _builder.append("headerLabel");
        _builder.append(this.varCounter);
        _builder.append(".setFont(new Font(headerLabel");
        _builder.append(this.varCounter);
        _builder.append(".getFont().getName(), Font.BOLD, 14));");
        _builder.newLineIfNotEmpty();
        _builder.append("headerPanel.add(headerLabel");
        _builder.append(this.varCounter);
        _builder.append(");");
        _builder.newLineIfNotEmpty();
        String _xblockexpression = null;
        {
          this.varCounter++;
          _xblockexpression = "";
        }
        _builder.append(_xblockexpression);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("frame.add(headerPanel, BorderLayout.NORTH);");
    _builder.newLine();
    return _builder.toString();
  }

  public String generateFooterRegion(final List<Element> buttons) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));");
    _builder.newLine();
    {
      for(final Element btn : buttons) {
        final Button b = ((Button) btn);
        _builder.newLineIfNotEmpty();
        _builder.append("buttonPanel.add(new JButton(\"");
        String _escapeJava = this.escapeJava(b.getText());
        _builder.append(_escapeJava);
        _builder.append("\"));");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("frame.add(buttonPanel, BorderLayout.SOUTH);");
    _builder.newLine();
    return _builder.toString();
  }

  public String generateCenterRegion(final List<Element> center) {
    String _xblockexpression = null;
    {
      final int textAreaIndex = this.findStandaloneTextArea(center);
      String _xifexpression = null;
      if ((textAreaIndex >= 0)) {
        _xifexpression = this.generateTextAreaCentricLayout(center, textAreaIndex);
      } else {
        String _xifexpression_1 = null;
        int _size = center.size();
        boolean _equals = (_size == 1);
        if (_equals) {
          _xifexpression_1 = this.generateSingleCenterElement(center.get(0));
        } else {
          _xifexpression_1 = this.generateStackedCenterPanels(center);
        }
        _xifexpression = _xifexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public String generateTextAreaCentricLayout(final List<Element> center, final int taIndex) {
    String _xblockexpression = null;
    {
      final List<Element> before = center.subList(0, taIndex);
      Element _get = center.get(taIndex);
      final TextArea ta = ((TextArea) _get);
      final List<Element> after = center.subList((taIndex + 1), center.size());
      StringConcatenation _builder = new StringConcatenation();
      {
        boolean _isEmpty = before.isEmpty();
        boolean _not = (!_isEmpty);
        if (_not) {
          {
            for(final Element el : before) {
              String _generateTopLevelElement = this.generateTopLevelElement(el, "BorderLayout.NORTH");
              _builder.append(_generateTopLevelElement);
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _builder.newLine();
      _builder.append("// --- TextArea \"");
      String _name = ta.getName();
      _builder.append(_name);
      _builder.append("\" — gets CENTER (maximum space) ---");
      _builder.newLineIfNotEmpty();
      String _varName = this.toVarName(ta.getName());
      final String taVar = (_varName + "Area");
      _builder.newLineIfNotEmpty();
      _builder.append("JTextArea ");
      _builder.append(taVar);
      _builder.append(" = new JTextArea(");
      {
        RowsClause _rows = ta.getRows();
        boolean _tripleNotEquals = (_rows != null);
        if (_tripleNotEquals) {
          int _value = ta.getRows().getValue();
          _builder.append(_value);
        } else {
          _builder.append("5");
        }
      }
      _builder.append(", ");
      {
        ColsClause _cols = ta.getCols();
        boolean _tripleNotEquals_1 = (_cols != null);
        if (_tripleNotEquals_1) {
          int _value_1 = ta.getCols().getValue();
          _builder.append(_value_1);
        } else {
          _builder.append("30");
        }
      }
      _builder.append(");");
      _builder.newLineIfNotEmpty();
      _builder.append(taVar);
      _builder.append(".setLineWrap(true);");
      _builder.newLineIfNotEmpty();
      _builder.append(taVar);
      _builder.append(".setWrapStyleWord(true);");
      _builder.newLineIfNotEmpty();
      _builder.append("JScrollPane ");
      String _varName_1 = this.toVarName(ta.getName());
      _builder.append(_varName_1);
      _builder.append("Scroll = new JScrollPane(");
      _builder.append(taVar);
      _builder.append(");");
      _builder.newLineIfNotEmpty();
      _builder.append("frame.add(");
      String _varName_2 = this.toVarName(ta.getName());
      _builder.append(_varName_2);
      _builder.append("Scroll, BorderLayout.CENTER);");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      {
        boolean _isEmpty_1 = after.isEmpty();
        boolean _not_1 = (!_isEmpty_1);
        if (_not_1) {
          {
            for(final Element el_1 : after) {
              String _generateTopLevelElement_1 = this.generateTopLevelElement(el_1, "BorderLayout.SOUTH");
              _builder.append(_generateTopLevelElement_1);
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateSingleCenterElement(final Element el) {
    StringConcatenation _builder = new StringConcatenation();
    String _generateTopLevelElement = this.generateTopLevelElement(el, "BorderLayout.CENTER");
    _builder.append(_generateTopLevelElement);
    _builder.newLineIfNotEmpty();
    return _builder.toString();
  }

  public String generateStackedCenterPanels(final List<Element> center) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("JPanel centerPanel = new JPanel(new GridLayout(");
    int _size = center.size();
    _builder.append(_size);
    _builder.append(", 1));");
    _builder.newLineIfNotEmpty();
    {
      for(final Element el : center) {
        {
          if ((el instanceof Panel)) {
            String _generatePanel = this.generatePanel(((Panel) el), "centerPanel");
            _builder.append(_generatePanel);
            _builder.newLineIfNotEmpty();
          } else {
            String _generateWidget = this.generateWidget(el, "centerPanel");
            _builder.append(_generateWidget);
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    _builder.append("frame.add(centerPanel, BorderLayout.CENTER);");
    _builder.newLine();
    return _builder.toString();
  }

  public String generateTopLevelElement(final Element el, final String position) {
    String _xifexpression = null;
    if ((el instanceof Panel)) {
      String _xblockexpression = null;
      {
        final Panel panel = ((Panel) el);
        String _varName = this.toVarName(panel.getTitle());
        final String panelVar = (_varName + "Panel");
        StringConcatenation _builder = new StringConcatenation();
        String _generatePanelContent = this.generatePanelContent(panel, panelVar);
        _builder.append(_generatePanelContent);
        _builder.newLineIfNotEmpty();
        _builder.append("frame.add(");
        _builder.append(panelVar);
        _builder.append(", ");
        _builder.append(position);
        _builder.append(");");
        _builder.newLineIfNotEmpty();
        _xblockexpression = _builder.toString();
      }
      _xifexpression = _xblockexpression;
    } else {
      StringConcatenation _builder = new StringConcatenation();
      String _generateWidget = this.generateWidget(el, "frame");
      _builder.append(_generateWidget);
      _builder.newLineIfNotEmpty();
      _xifexpression = _builder.toString();
    }
    return _xifexpression;
  }

  public String generatePanel(final Panel panel, final String parentVar) {
    String _xblockexpression = null;
    {
      String _varName = this.toVarName(panel.getTitle());
      final String panelVar = (_varName + "Panel");
      StringConcatenation _builder = new StringConcatenation();
      String _generatePanelContent = this.generatePanelContent(panel, panelVar);
      _builder.append(_generatePanelContent);
      _builder.newLineIfNotEmpty();
      _builder.append(parentVar);
      _builder.append(".add(");
      _builder.append(panelVar);
      _builder.append(");");
      _builder.newLineIfNotEmpty();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generatePanelContent(final Panel panel, final String panelVar) {
    String _xblockexpression = null;
    {
      final EList<Element> elements = panel.getElements();
      final Function1<Element, Boolean> _function = (Element it) -> {
        return Boolean.valueOf((!(it instanceof WhenRule)));
      };
      final List<Element> widgetElements = IterableExtensions.<Element>toList(IterableExtensions.<Element>filter(elements, _function));
      final List<WhenRule> whenRules = IterableExtensions.<WhenRule>toList(Iterables.<WhenRule>filter(elements, WhenRule.class));
      String _xifexpression = null;
      boolean _isFormLike = this.isFormLike(widgetElements);
      if (_isFormLike) {
        _xifexpression = this.generateFormPanel(panel, panelVar, widgetElements, whenRules);
      } else {
        String _xifexpression_1 = null;
        boolean _isToolbarLike = this.isToolbarLike(widgetElements);
        if (_isToolbarLike) {
          _xifexpression_1 = this.generateToolbarPanel(panel, panelVar, widgetElements, whenRules);
        } else {
          String _xifexpression_2 = null;
          boolean _isStatusBarLike = this.isStatusBarLike(widgetElements);
          if (_isStatusBarLike) {
            _xifexpression_2 = this.generateStatusBarPanel(panel, panelVar, widgetElements, whenRules);
          } else {
            String _xifexpression_3 = null;
            boolean _hasOnlyCheckBoxes = this.hasOnlyCheckBoxes(widgetElements);
            if (_hasOnlyCheckBoxes) {
              _xifexpression_3 = this.generateCheckBoxPanel(panel, panelVar, widgetElements, whenRules);
            } else {
              _xifexpression_3 = this.generateGenericPanel(panel, panelVar, widgetElements, whenRules);
            }
            _xifexpression_2 = _xifexpression_3;
          }
          _xifexpression_1 = _xifexpression_2;
        }
        _xifexpression = _xifexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public String generateFormPanel(final Panel panel, final String panelVar, final List<Element> elements, final List<WhenRule> whenRules) {
    String _xblockexpression = null;
    {
      final int rows = this.countFormRows(elements);
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("// Panel \"");
      String _title = panel.getTitle();
      _builder.append(_title);
      _builder.append("\" — auto-detected as form-like → GridLayout(");
      _builder.append(rows);
      _builder.append(", 2)");
      _builder.newLineIfNotEmpty();
      {
        boolean _isEmpty = whenRules.isEmpty();
        if (_isEmpty) {
          _builder.append("JPanel ");
          _builder.append(panelVar);
          _builder.append(" = new JPanel(new GridLayout(");
          _builder.append(rows);
          _builder.append(", 2, 5, 5));");
          _builder.newLineIfNotEmpty();
        } else {
          _builder.append("JPanel ");
          _builder.append(panelVar);
          _builder.append("Inner = new JPanel(new GridLayout(");
          _builder.append(rows);
          _builder.append(", 2, 5, 5));");
          _builder.newLineIfNotEmpty();
        }
      }
      String _xifexpression = null;
      boolean _isEmpty_1 = whenRules.isEmpty();
      if (_isEmpty_1) {
        _xifexpression = panelVar;
      } else {
        _xifexpression = (panelVar + "Inner");
      }
      final String targetPanel = _xifexpression;
      _builder.newLineIfNotEmpty();
      _builder.append(panelVar);
      {
        boolean _isEmpty_2 = whenRules.isEmpty();
        boolean _not = (!_isEmpty_2);
        if (_not) {
          _builder.append("Inner");
        }
      }
      _builder.append(".setBorder(BorderFactory.createTitledBorder(");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("BorderFactory.createEtchedBorder(), \"");
      String _escapeJava = this.escapeJava(panel.getTitle());
      _builder.append(_escapeJava, "    ");
      _builder.append("\"));");
      _builder.newLineIfNotEmpty();
      String _generateFormRows = this.generateFormRows(elements, targetPanel);
      _builder.append(_generateFormRows);
      _builder.newLineIfNotEmpty();
      {
        boolean _isEmpty_3 = whenRules.isEmpty();
        boolean _not_1 = (!_isEmpty_3);
        if (_not_1) {
          _builder.append("JPanel ");
          _builder.append(panelVar);
          _builder.append(" = new JPanel();");
          _builder.newLineIfNotEmpty();
          _builder.append(panelVar);
          _builder.append(".setLayout(new BoxLayout(");
          _builder.append(panelVar);
          _builder.append(", BoxLayout.Y_AXIS));");
          _builder.newLineIfNotEmpty();
          _builder.append(panelVar);
          _builder.append("Inner.setAlignmentX(Component.LEFT_ALIGNMENT);");
          _builder.newLineIfNotEmpty();
          _builder.append(panelVar);
          _builder.append(".add(");
          _builder.append(panelVar);
          _builder.append("Inner);");
          _builder.newLineIfNotEmpty();
          {
            for(final WhenRule rule : whenRules) {
              String _generateWhenRule = this.generateWhenRule(rule, panelVar);
              _builder.append(_generateWhenRule);
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateFormRows(final List<Element> elements, final String panelVar) {
    final StringBuilder sb = new StringBuilder();
    int i = 0;
    while ((i < elements.size())) {
      {
        final Element el = elements.get(i);
        if ((((el instanceof Label) && ((i + 1) < elements.size())) && this.isInputWidget(elements.get((i + 1))))) {
          sb.append(this.generateWidget(el, panelVar));
          sb.append(this.generateWidget(elements.get((i + 1)), panelVar));
          i = (i + 2);
        } else {
          if ((el instanceof Label)) {
            sb.append(this.generateWidget(el, panelVar));
            StringBuilder _append = sb.append(panelVar);
            StringConcatenation _builder = new StringConcatenation();
            _builder.append(".add(new JLabel());  // empty cell");
            _builder.newLine();
            _append.append(_builder);
            i = (i + 1);
          } else {
            StringBuilder _append_1 = sb.append(panelVar);
            StringConcatenation _builder_1 = new StringConcatenation();
            _builder_1.append(".add(new JLabel());  // empty cell");
            _builder_1.newLine();
            _append_1.append(_builder_1);
            sb.append(this.generateWidget(el, panelVar));
            i = (i + 1);
          }
        }
      }
    }
    return sb.toString();
  }

  public String generateToolbarPanel(final Panel panel, final String panelVar, final List<Element> elements, final List<WhenRule> whenRules) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("// Panel \"");
    String _title = panel.getTitle();
    _builder.append(_title);
    _builder.append("\" — auto-detected as toolbar-like → FlowLayout");
    _builder.newLineIfNotEmpty();
    _builder.append("JPanel ");
    _builder.append(panelVar);
    _builder.append(" = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));");
    _builder.newLineIfNotEmpty();
    _builder.append(panelVar);
    _builder.append(".setBorder(BorderFactory.createTitledBorder(");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("BorderFactory.createEtchedBorder(), \"");
    String _escapeJava = this.escapeJava(panel.getTitle());
    _builder.append(_escapeJava, "    ");
    _builder.append("\"));");
    _builder.newLineIfNotEmpty();
    {
      for(final Element el : elements) {
        String _generateWidget = this.generateWidget(el, panelVar);
        _builder.append(_generateWidget);
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder.toString();
  }

  public String generateStatusBarPanel(final Panel panel, final String panelVar, final List<Element> elements, final List<WhenRule> whenRules) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("// Panel \"");
    String _title = panel.getTitle();
    _builder.append(_title);
    _builder.append("\" — auto-detected as status-bar-like → FlowLayout");
    _builder.newLineIfNotEmpty();
    _builder.append("JPanel ");
    _builder.append(panelVar);
    _builder.append(" = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 2));");
    _builder.newLineIfNotEmpty();
    _builder.append(panelVar);
    _builder.append(".setBorder(BorderFactory.createTitledBorder(");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("BorderFactory.createEtchedBorder(), \"");
    String _escapeJava = this.escapeJava(panel.getTitle());
    _builder.append(_escapeJava, "    ");
    _builder.append("\"));");
    _builder.newLineIfNotEmpty();
    {
      for(final Element el : elements) {
        String _generateWidget = this.generateWidget(el, panelVar);
        _builder.append(_generateWidget);
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder.toString();
  }

  public String generateCheckBoxPanel(final Panel panel, final String panelVar, final List<Element> elements, final List<WhenRule> whenRules) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("// Panel \"");
    String _title = panel.getTitle();
    _builder.append(_title);
    _builder.append("\" — only checkboxes → vertical stack");
    _builder.newLineIfNotEmpty();
    _builder.append("JPanel ");
    _builder.append(panelVar);
    _builder.append(" = new JPanel(new GridLayout(");
    int _size = elements.size();
    _builder.append(_size);
    _builder.append(", 1));");
    _builder.newLineIfNotEmpty();
    _builder.append(panelVar);
    _builder.append(".setBorder(BorderFactory.createTitledBorder(");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("BorderFactory.createEtchedBorder(), \"");
    String _escapeJava = this.escapeJava(panel.getTitle());
    _builder.append(_escapeJava, "    ");
    _builder.append("\"));");
    _builder.newLineIfNotEmpty();
    {
      for(final Element el : elements) {
        String _generateWidget = this.generateWidget(el, panelVar);
        _builder.append(_generateWidget);
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder.toString();
  }

  public String generateGenericPanel(final Panel panel, final String panelVar, final List<Element> elements, final List<WhenRule> whenRules) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("JPanel ");
    _builder.append(panelVar);
    _builder.append(" = new JPanel(new GridLayout(");
    int _size = elements.size();
    _builder.append(_size);
    _builder.append(", 1, 0, 5));");
    _builder.newLineIfNotEmpty();
    _builder.append(panelVar);
    _builder.append(".setBorder(BorderFactory.createTitledBorder(");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("BorderFactory.createEtchedBorder(), \"");
    String _escapeJava = this.escapeJava(panel.getTitle());
    _builder.append(_escapeJava, "    ");
    _builder.append("\"));");
    _builder.newLineIfNotEmpty();
    {
      for(final Element el : elements) {
        String _generateWidget = this.generateWidget(el, panelVar);
        _builder.append(_generateWidget);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      boolean _isEmpty = whenRules.isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        {
          for(final WhenRule rule : whenRules) {
            String _generateWhenRule = this.generateWhenRule(rule, panelVar);
            _builder.append(_generateWhenRule);
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    return _builder.toString();
  }

  public String generateWidget(final Element el, final String parentVar) {
    String _switchResult = null;
    boolean _matched = false;
    if (el instanceof Label) {
      _matched=true;
      _switchResult = this.generateLabel(((Label)el), parentVar);
    }
    if (!_matched) {
      if (el instanceof Button) {
        _matched=true;
        _switchResult = this.generateButton(((Button)el), parentVar);
      }
    }
    if (!_matched) {
      if (el instanceof TextField) {
        _matched=true;
        _switchResult = this.generateTextField(((TextField)el), parentVar);
      }
    }
    if (!_matched) {
      if (el instanceof TextArea) {
        _matched=true;
        _switchResult = this.generateTextAreaWidget(((TextArea)el), parentVar);
      }
    }
    if (!_matched) {
      if (el instanceof CheckBox) {
        _matched=true;
        _switchResult = this.generateCheckBox(((CheckBox)el), parentVar);
      }
    }
    if (!_matched) {
      if (el instanceof ComboBox) {
        _matched=true;
        _switchResult = this.generateComboBox(((ComboBox)el), parentVar);
      }
    }
    if (!_matched) {
      if (el instanceof Slider) {
        _matched=true;
        _switchResult = this.generateSlider(((Slider)el), parentVar);
      }
    }
    if (!_matched) {
      if (el instanceof Separator) {
        _matched=true;
        _switchResult = this.generateSeparator(((Separator)el), parentVar);
      }
    }
    if (!_matched) {
      _switchResult = "";
    }
    return _switchResult;
  }

  public String generateLabel(final Label label, final String parentVar) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append(parentVar);
    _builder.append(".add(new JLabel(\"");
    String _escapeJava = this.escapeJava(label.getText());
    _builder.append(_escapeJava);
    _builder.append("\"));");
    _builder.newLineIfNotEmpty();
    return _builder.toString();
  }

  public String generateButton(final Button button, final String parentVar) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append(parentVar);
    _builder.append(".add(new JButton(\"");
    String _escapeJava = this.escapeJava(button.getText());
    _builder.append(_escapeJava);
    _builder.append("\"));");
    _builder.newLineIfNotEmpty();
    return _builder.toString();
  }

  public String generateTextField(final TextField tf, final String parentVar) {
    String _xblockexpression = null;
    {
      int _xifexpression = (int) 0;
      ColumnsClause _columns = tf.getColumns();
      boolean _tripleNotEquals = (_columns != null);
      if (_tripleNotEquals) {
        _xifexpression = tf.getColumns().getValue();
      } else {
        _xifexpression = 20;
      }
      final int cols = _xifexpression;
      StringConcatenation _builder = new StringConcatenation();
      _builder.append(parentVar);
      _builder.append(".add(new JTextField(");
      _builder.append(cols);
      _builder.append("));");
      _builder.newLineIfNotEmpty();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateTextAreaWidget(final TextArea ta, final String parentVar) {
    String _xblockexpression = null;
    {
      int _xifexpression = (int) 0;
      RowsClause _rows = ta.getRows();
      boolean _tripleNotEquals = (_rows != null);
      if (_tripleNotEquals) {
        _xifexpression = ta.getRows().getValue();
      } else {
        _xifexpression = 5;
      }
      final int rows = _xifexpression;
      int _xifexpression_1 = (int) 0;
      ColsClause _cols = ta.getCols();
      boolean _tripleNotEquals_1 = (_cols != null);
      if (_tripleNotEquals_1) {
        _xifexpression_1 = ta.getCols().getValue();
      } else {
        _xifexpression_1 = 30;
      }
      final int cols = _xifexpression_1;
      String _varName = this.toVarName(ta.getName());
      final String varName = (_varName + "Area");
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("JTextArea ");
      _builder.append(varName);
      _builder.append(" = new JTextArea(");
      _builder.append(rows);
      _builder.append(", ");
      _builder.append(cols);
      _builder.append(");");
      _builder.newLineIfNotEmpty();
      _builder.append(varName);
      _builder.append(".setLineWrap(true);");
      _builder.newLineIfNotEmpty();
      _builder.append(varName);
      _builder.append(".setWrapStyleWord(true);");
      _builder.newLineIfNotEmpty();
      _builder.append(parentVar);
      _builder.append(".add(new JScrollPane(");
      _builder.append(varName);
      _builder.append("));");
      _builder.newLineIfNotEmpty();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateCheckBox(final CheckBox cb, final String parentVar) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append(parentVar);
    _builder.append(".add(new JCheckBox(\"");
    String _escapeJava = this.escapeJava(cb.getText());
    _builder.append(_escapeJava);
    _builder.append("\"));");
    _builder.newLineIfNotEmpty();
    return _builder.toString();
  }

  public String generateComboBox(final ComboBox cb, final String parentVar) {
    String _xblockexpression = null;
    {
      final Function1<String, String> _function = (String it) -> {
        StringConcatenation _builder = new StringConcatenation();
        _builder.append("\"");
        String _escapeJava = this.escapeJava(it);
        _builder.append(_escapeJava);
        _builder.append("\"");
        return _builder.toString();
      };
      final String items = IterableExtensions.join(ListExtensions.<String, String>map(cb.getItems().getItems(), _function), ", ");
      StringConcatenation _builder = new StringConcatenation();
      _builder.append(parentVar);
      _builder.append(".add(new JComboBox<>(new String[]{");
      _builder.append(items);
      _builder.append("}));");
      _builder.newLineIfNotEmpty();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateSlider(final Slider slider, final String parentVar) {
    String _xblockexpression = null;
    {
      String _varName = this.toVarName(slider.getName());
      final String varName = (_varName + "Slider");
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("JSlider ");
      _builder.append(varName);
      _builder.append(" = new JSlider(");
      int _min = slider.getRange().getMin();
      _builder.append(_min);
      _builder.append(", ");
      int _max = slider.getRange().getMax();
      _builder.append(_max);
      _builder.append(", ");
      int _value = slider.getValue().getValue();
      _builder.append(_value);
      _builder.append(");");
      _builder.newLineIfNotEmpty();
      _builder.append(parentVar);
      _builder.append(".add(");
      _builder.append(varName);
      _builder.append(");");
      _builder.newLineIfNotEmpty();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateSeparator(final Separator sep, final String parentVar) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append(parentVar);
    _builder.append(".add(new JSeparator(SwingConstants.VERTICAL));");
    _builder.newLineIfNotEmpty();
    return _builder.toString();
  }

  public String generateWhenRule(final WhenRule rule, final String panelVar) {
    String _xblockexpression = null;
    {
      String _varName = this.toVarName(rule.getTarget());
      final String sliderVar = (_varName + "Slider");
      final EList<ClassifyEntry> entries = rule.getClassify().getEntries();
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("// --- Behavior: when \"");
      String _target = rule.getTarget();
      _builder.append(_target);
      _builder.append("\" changes ---");
      _builder.newLineIfNotEmpty();
      {
        EList<OnBlock> _onBlocks = rule.getOnBlocks();
        for(final OnBlock onBlock : _onBlocks) {
          String _varName_1 = this.toVarName(onBlock.getCategory());
          final String groupVar = (_varName_1 + "Group");
          _builder.newLineIfNotEmpty();
          _builder.append("JPanel ");
          _builder.append(groupVar);
          _builder.append(" = new JPanel();");
          _builder.newLineIfNotEmpty();
          _builder.append(groupVar);
          _builder.append(".setLayout(new BoxLayout(");
          _builder.append(groupVar);
          _builder.append(", BoxLayout.Y_AXIS));");
          _builder.newLineIfNotEmpty();
          _builder.append(groupVar);
          _builder.append(".setAlignmentX(Component.LEFT_ALIGNMENT);");
          _builder.newLineIfNotEmpty();
          {
            EList<Element> _elements = onBlock.getElements();
            for(final Element el : _elements) {
              String _generateWidget = this.generateWidget(el, groupVar);
              _builder.append(_generateWidget);
              _builder.newLineIfNotEmpty();
            }
          }
          _builder.append(groupVar);
          _builder.append(".setVisible(");
          String _isInitiallyVisible = this.isInitiallyVisible(rule, onBlock);
          _builder.append(_isInitiallyVisible);
          _builder.append(");");
          _builder.newLineIfNotEmpty();
          _builder.append(panelVar);
          _builder.append(".add(");
          _builder.append(groupVar);
          _builder.append(");");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      _builder.append(sliderVar);
      _builder.append(".addChangeListener(new ChangeListener() {");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("@Override");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("public void stateChanged(ChangeEvent e) {");
      _builder.newLine();
      _builder.append("        ");
      _builder.append("int val = ");
      _builder.append(sliderVar, "        ");
      _builder.append(".getValue();");
      _builder.newLineIfNotEmpty();
      {
        EList<OnBlock> _onBlocks_1 = rule.getOnBlocks();
        for(final OnBlock onBlock_1 : _onBlocks_1) {
          _builder.append("        ");
          String _varName_2 = this.toVarName(onBlock_1.getCategory());
          final String groupVar_1 = (_varName_2 + "Group");
          _builder.newLineIfNotEmpty();
          _builder.append("        ");
          _builder.append(groupVar_1, "        ");
          _builder.append(".setVisible(");
          String _generateCategoryCondition = this.generateCategoryCondition(onBlock_1.getCategory(), entries);
          _builder.append(_generateCategoryCondition, "        ");
          _builder.append(");");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("        ");
      _builder.append(panelVar, "        ");
      _builder.append(".revalidate();");
      _builder.newLineIfNotEmpty();
      _builder.append("        ");
      _builder.append(panelVar, "        ");
      _builder.append(".repaint();");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("});");
      _builder.newLine();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateCategoryCondition(final String category, final List<ClassifyEntry> entries) {
    String _xblockexpression = null;
    {
      final Function1<ClassifyEntry, Boolean> _function = (ClassifyEntry it) -> {
        String _category = it.getCategory();
        return Boolean.valueOf(Objects.equals(_category, category));
      };
      final Iterable<ClassifyEntry> matching = IterableExtensions.<ClassifyEntry>filter(entries, _function);
      boolean _isEmpty = IterableExtensions.isEmpty(matching);
      if (_isEmpty) {
        return "false";
      }
      final Function1<ClassifyEntry, String> _function_1 = (ClassifyEntry it) -> {
        StringConcatenation _builder = new StringConcatenation();
        _builder.append("(val >= ");
        int _min = it.getRange().getMin();
        _builder.append(_min);
        _builder.append(" && val <= ");
        int _max = it.getRange().getMax();
        _builder.append(_max);
        _builder.append(")");
        return _builder.toString();
      };
      _xblockexpression = IterableExtensions.join(IterableExtensions.<ClassifyEntry, String>map(matching, _function_1), " || ");
    }
    return _xblockexpression;
  }

  public String isInitiallyVisible(final WhenRule rule, final OnBlock onBlock) {
    final Function1<Slider, Boolean> _function = (Slider it) -> {
      String _name = it.getName();
      String _target = rule.getTarget();
      return Boolean.valueOf(Objects.equals(_name, _target));
    };
    final Slider initialValue = IterableExtensions.<Slider>head(IterableExtensions.<Slider>filter(Iterables.<Slider>filter(rule.eContainer().eContents(), Slider.class), _function));
    if ((initialValue != null)) {
      final int v = initialValue.getValue().getValue();
      EList<ClassifyEntry> _entries = rule.getClassify().getEntries();
      for (final ClassifyEntry entry : _entries) {
        if (((v >= entry.getRange().getMin()) && (v <= entry.getRange().getMax()))) {
          String _category = entry.getCategory();
          String _category_1 = onBlock.getCategory();
          boolean _equals = Objects.equals(_category, _category_1);
          if (_equals) {
            return "true";
          }
        }
      }
    }
    return "false";
  }

  public boolean isFormLike(final List<Element> elements) {
    for (int i = 0; (i < (elements.size() - 1)); i++) {
      if (((elements.get(i) instanceof Label) && this.isInputWidget(elements.get((i + 1))))) {
        return true;
      }
    }
    return false;
  }

  public boolean isInputWidget(final Element el) {
    return (((((el instanceof TextField) || (el instanceof TextArea)) || 
      (el instanceof ComboBox)) || (el instanceof Slider)) || (el instanceof CheckBox));
  }

  public boolean isToolbarLike(final List<Element> elements) {
    boolean _xblockexpression = false;
    {
      boolean _isEmpty = elements.isEmpty();
      if (_isEmpty) {
        return false;
      }
      final Function1<Element, Boolean> _function = (Element it) -> {
        return Boolean.valueOf((((it instanceof Button) || (it instanceof Separator)) || (it instanceof ComboBox)));
      };
      _xblockexpression = IterableExtensions.<Element>forall(elements, _function);
    }
    return _xblockexpression;
  }

  public boolean isStatusBarLike(final List<Element> elements) {
    boolean _xblockexpression = false;
    {
      boolean _isEmpty = elements.isEmpty();
      if (_isEmpty) {
        return false;
      }
      final Function1<Element, Boolean> _function = (Element it) -> {
        return Boolean.valueOf((it instanceof Label));
      };
      _xblockexpression = IterableExtensions.<Element>forall(elements, _function);
    }
    return _xblockexpression;
  }

  public boolean hasOnlyCheckBoxes(final List<Element> elements) {
    boolean _xblockexpression = false;
    {
      boolean _isEmpty = elements.isEmpty();
      if (_isEmpty) {
        return false;
      }
      final Function1<Element, Boolean> _function = (Element it) -> {
        return Boolean.valueOf((it instanceof CheckBox));
      };
      _xblockexpression = IterableExtensions.<Element>forall(elements, _function);
    }
    return _xblockexpression;
  }

  public int countLeadingLabels(final List<Element> elements) {
    int count = 0;
    for (final Element el : elements) {
      if ((el instanceof Label)) {
        count++;
      } else {
        return count;
      }
    }
    return count;
  }

  public int countTrailingButtons(final List<Element> elements, final int headerEnd) {
    int footerStart = elements.size();
    while (((footerStart > headerEnd) && (elements.get((footerStart - 1)) instanceof Button))) {
      footerStart--;
    }
    return footerStart;
  }

  public int countFormRows(final List<Element> elements) {
    int rows = 0;
    int i = 0;
    while ((i < elements.size())) {
      if ((((elements.get(i) instanceof Label) && ((i + 1) < elements.size())) && this.isInputWidget(elements.get((i + 1))))) {
        rows++;
        i = (i + 2);
      } else {
        rows++;
        i++;
      }
    }
    return rows;
  }

  public int findStandaloneTextArea(final List<Element> elements) {
    for (int i = 0; (i < elements.size()); i++) {
      Element _get = elements.get(i);
      if ((_get instanceof TextArea)) {
        return i;
      }
    }
    return (-1);
  }

  public String toClassName(final String title) {
    final Function1<String, String> _function = (String it) -> {
      return StringExtensions.toFirstUpper(it);
    };
    return IterableExtensions.join(ListExtensions.<String, String>map(((List<String>)Conversions.doWrapArray(title.split("\\s+"))), _function)).replaceAll("[^a-zA-Z0-9]", "");
  }

  public String toVarName(final String name) {
    final String[] parts = name.split("\\s+");
    int _size = ((List<String>)Conversions.doWrapArray(parts)).size();
    boolean _equals = (_size == 1);
    if (_equals) {
      return StringExtensions.toFirstLower(parts[0]);
    }
    final String first = StringExtensions.toFirstLower(parts[0]);
    final Function1<String, String> _function = (String it) -> {
      return StringExtensions.toFirstUpper(it);
    };
    final String rest = IterableExtensions.join(IterableExtensions.<String, String>map(IterableExtensions.<String>drop(((Iterable<String>)Conversions.doWrapArray(parts)), 1), _function));
    return (first + rest);
  }

  public String escapeJava(final String s) {
    return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
  }
}
