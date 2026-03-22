package org.quickgui.dsl.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.quickgui.dsl.services.QuickGUIGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalQuickGUIParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_INT", "RULE_ID", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'window'", "'{'", "'}'", "'size'", "'('", "','", "')'", "'label'", "'button'", "'textField'", "'textArea'", "'checkBox'", "'comboBox'", "'slider'", "'separator'", "'panel'", "'when'", "'changes'", "'classify'", "'->'", "'on'", "'show'", "'columns'", "'rows'", "'cols'", "'items'", "'range'", "'value'"
    };
    public static final int RULE_STRING=4;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__37=37;
    public static final int T__16=16;
    public static final int T__38=38;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__34=34;
    public static final int T__13=13;
    public static final int T__35=35;
    public static final int T__14=14;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=6;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalQuickGUIParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalQuickGUIParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalQuickGUIParser.tokenNames; }
    public String getGrammarFileName() { return "InternalQuickGUI.g"; }


    	private QuickGUIGrammarAccess grammarAccess;

    	public void setGrammarAccess(QuickGUIGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleProgram"
    // InternalQuickGUI.g:53:1: entryRuleProgram : ruleProgram EOF ;
    public final void entryRuleProgram() throws RecognitionException {
        try {
            // InternalQuickGUI.g:54:1: ( ruleProgram EOF )
            // InternalQuickGUI.g:55:1: ruleProgram EOF
            {
             before(grammarAccess.getProgramRule()); 
            pushFollow(FOLLOW_1);
            ruleProgram();

            state._fsp--;

             after(grammarAccess.getProgramRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleProgram"


    // $ANTLR start "ruleProgram"
    // InternalQuickGUI.g:62:1: ruleProgram : ( ( rule__Program__WindowAssignment ) ) ;
    public final void ruleProgram() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:66:2: ( ( ( rule__Program__WindowAssignment ) ) )
            // InternalQuickGUI.g:67:2: ( ( rule__Program__WindowAssignment ) )
            {
            // InternalQuickGUI.g:67:2: ( ( rule__Program__WindowAssignment ) )
            // InternalQuickGUI.g:68:3: ( rule__Program__WindowAssignment )
            {
             before(grammarAccess.getProgramAccess().getWindowAssignment()); 
            // InternalQuickGUI.g:69:3: ( rule__Program__WindowAssignment )
            // InternalQuickGUI.g:69:4: rule__Program__WindowAssignment
            {
            pushFollow(FOLLOW_2);
            rule__Program__WindowAssignment();

            state._fsp--;


            }

             after(grammarAccess.getProgramAccess().getWindowAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleProgram"


    // $ANTLR start "entryRuleWindow"
    // InternalQuickGUI.g:78:1: entryRuleWindow : ruleWindow EOF ;
    public final void entryRuleWindow() throws RecognitionException {
        try {
            // InternalQuickGUI.g:79:1: ( ruleWindow EOF )
            // InternalQuickGUI.g:80:1: ruleWindow EOF
            {
             before(grammarAccess.getWindowRule()); 
            pushFollow(FOLLOW_1);
            ruleWindow();

            state._fsp--;

             after(grammarAccess.getWindowRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleWindow"


    // $ANTLR start "ruleWindow"
    // InternalQuickGUI.g:87:1: ruleWindow : ( ( rule__Window__Group__0 ) ) ;
    public final void ruleWindow() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:91:2: ( ( ( rule__Window__Group__0 ) ) )
            // InternalQuickGUI.g:92:2: ( ( rule__Window__Group__0 ) )
            {
            // InternalQuickGUI.g:92:2: ( ( rule__Window__Group__0 ) )
            // InternalQuickGUI.g:93:3: ( rule__Window__Group__0 )
            {
             before(grammarAccess.getWindowAccess().getGroup()); 
            // InternalQuickGUI.g:94:3: ( rule__Window__Group__0 )
            // InternalQuickGUI.g:94:4: rule__Window__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Window__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getWindowAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWindow"


    // $ANTLR start "entryRuleSizeClause"
    // InternalQuickGUI.g:103:1: entryRuleSizeClause : ruleSizeClause EOF ;
    public final void entryRuleSizeClause() throws RecognitionException {
        try {
            // InternalQuickGUI.g:104:1: ( ruleSizeClause EOF )
            // InternalQuickGUI.g:105:1: ruleSizeClause EOF
            {
             before(grammarAccess.getSizeClauseRule()); 
            pushFollow(FOLLOW_1);
            ruleSizeClause();

            state._fsp--;

             after(grammarAccess.getSizeClauseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSizeClause"


    // $ANTLR start "ruleSizeClause"
    // InternalQuickGUI.g:112:1: ruleSizeClause : ( ( rule__SizeClause__Group__0 ) ) ;
    public final void ruleSizeClause() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:116:2: ( ( ( rule__SizeClause__Group__0 ) ) )
            // InternalQuickGUI.g:117:2: ( ( rule__SizeClause__Group__0 ) )
            {
            // InternalQuickGUI.g:117:2: ( ( rule__SizeClause__Group__0 ) )
            // InternalQuickGUI.g:118:3: ( rule__SizeClause__Group__0 )
            {
             before(grammarAccess.getSizeClauseAccess().getGroup()); 
            // InternalQuickGUI.g:119:3: ( rule__SizeClause__Group__0 )
            // InternalQuickGUI.g:119:4: rule__SizeClause__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__SizeClause__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSizeClauseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSizeClause"


    // $ANTLR start "entryRuleElement"
    // InternalQuickGUI.g:128:1: entryRuleElement : ruleElement EOF ;
    public final void entryRuleElement() throws RecognitionException {
        try {
            // InternalQuickGUI.g:129:1: ( ruleElement EOF )
            // InternalQuickGUI.g:130:1: ruleElement EOF
            {
             before(grammarAccess.getElementRule()); 
            pushFollow(FOLLOW_1);
            ruleElement();

            state._fsp--;

             after(grammarAccess.getElementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleElement"


    // $ANTLR start "ruleElement"
    // InternalQuickGUI.g:137:1: ruleElement : ( ( rule__Element__Alternatives ) ) ;
    public final void ruleElement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:141:2: ( ( ( rule__Element__Alternatives ) ) )
            // InternalQuickGUI.g:142:2: ( ( rule__Element__Alternatives ) )
            {
            // InternalQuickGUI.g:142:2: ( ( rule__Element__Alternatives ) )
            // InternalQuickGUI.g:143:3: ( rule__Element__Alternatives )
            {
             before(grammarAccess.getElementAccess().getAlternatives()); 
            // InternalQuickGUI.g:144:3: ( rule__Element__Alternatives )
            // InternalQuickGUI.g:144:4: rule__Element__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Element__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getElementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleElement"


    // $ANTLR start "entryRuleLabel"
    // InternalQuickGUI.g:153:1: entryRuleLabel : ruleLabel EOF ;
    public final void entryRuleLabel() throws RecognitionException {
        try {
            // InternalQuickGUI.g:154:1: ( ruleLabel EOF )
            // InternalQuickGUI.g:155:1: ruleLabel EOF
            {
             before(grammarAccess.getLabelRule()); 
            pushFollow(FOLLOW_1);
            ruleLabel();

            state._fsp--;

             after(grammarAccess.getLabelRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleLabel"


    // $ANTLR start "ruleLabel"
    // InternalQuickGUI.g:162:1: ruleLabel : ( ( rule__Label__Group__0 ) ) ;
    public final void ruleLabel() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:166:2: ( ( ( rule__Label__Group__0 ) ) )
            // InternalQuickGUI.g:167:2: ( ( rule__Label__Group__0 ) )
            {
            // InternalQuickGUI.g:167:2: ( ( rule__Label__Group__0 ) )
            // InternalQuickGUI.g:168:3: ( rule__Label__Group__0 )
            {
             before(grammarAccess.getLabelAccess().getGroup()); 
            // InternalQuickGUI.g:169:3: ( rule__Label__Group__0 )
            // InternalQuickGUI.g:169:4: rule__Label__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Label__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getLabelAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleLabel"


    // $ANTLR start "entryRuleButton"
    // InternalQuickGUI.g:178:1: entryRuleButton : ruleButton EOF ;
    public final void entryRuleButton() throws RecognitionException {
        try {
            // InternalQuickGUI.g:179:1: ( ruleButton EOF )
            // InternalQuickGUI.g:180:1: ruleButton EOF
            {
             before(grammarAccess.getButtonRule()); 
            pushFollow(FOLLOW_1);
            ruleButton();

            state._fsp--;

             after(grammarAccess.getButtonRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleButton"


    // $ANTLR start "ruleButton"
    // InternalQuickGUI.g:187:1: ruleButton : ( ( rule__Button__Group__0 ) ) ;
    public final void ruleButton() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:191:2: ( ( ( rule__Button__Group__0 ) ) )
            // InternalQuickGUI.g:192:2: ( ( rule__Button__Group__0 ) )
            {
            // InternalQuickGUI.g:192:2: ( ( rule__Button__Group__0 ) )
            // InternalQuickGUI.g:193:3: ( rule__Button__Group__0 )
            {
             before(grammarAccess.getButtonAccess().getGroup()); 
            // InternalQuickGUI.g:194:3: ( rule__Button__Group__0 )
            // InternalQuickGUI.g:194:4: rule__Button__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Button__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getButtonAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleButton"


    // $ANTLR start "entryRuleTextField"
    // InternalQuickGUI.g:203:1: entryRuleTextField : ruleTextField EOF ;
    public final void entryRuleTextField() throws RecognitionException {
        try {
            // InternalQuickGUI.g:204:1: ( ruleTextField EOF )
            // InternalQuickGUI.g:205:1: ruleTextField EOF
            {
             before(grammarAccess.getTextFieldRule()); 
            pushFollow(FOLLOW_1);
            ruleTextField();

            state._fsp--;

             after(grammarAccess.getTextFieldRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTextField"


    // $ANTLR start "ruleTextField"
    // InternalQuickGUI.g:212:1: ruleTextField : ( ( rule__TextField__Group__0 ) ) ;
    public final void ruleTextField() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:216:2: ( ( ( rule__TextField__Group__0 ) ) )
            // InternalQuickGUI.g:217:2: ( ( rule__TextField__Group__0 ) )
            {
            // InternalQuickGUI.g:217:2: ( ( rule__TextField__Group__0 ) )
            // InternalQuickGUI.g:218:3: ( rule__TextField__Group__0 )
            {
             before(grammarAccess.getTextFieldAccess().getGroup()); 
            // InternalQuickGUI.g:219:3: ( rule__TextField__Group__0 )
            // InternalQuickGUI.g:219:4: rule__TextField__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TextField__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTextFieldAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTextField"


    // $ANTLR start "entryRuleTextArea"
    // InternalQuickGUI.g:228:1: entryRuleTextArea : ruleTextArea EOF ;
    public final void entryRuleTextArea() throws RecognitionException {
        try {
            // InternalQuickGUI.g:229:1: ( ruleTextArea EOF )
            // InternalQuickGUI.g:230:1: ruleTextArea EOF
            {
             before(grammarAccess.getTextAreaRule()); 
            pushFollow(FOLLOW_1);
            ruleTextArea();

            state._fsp--;

             after(grammarAccess.getTextAreaRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTextArea"


    // $ANTLR start "ruleTextArea"
    // InternalQuickGUI.g:237:1: ruleTextArea : ( ( rule__TextArea__Group__0 ) ) ;
    public final void ruleTextArea() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:241:2: ( ( ( rule__TextArea__Group__0 ) ) )
            // InternalQuickGUI.g:242:2: ( ( rule__TextArea__Group__0 ) )
            {
            // InternalQuickGUI.g:242:2: ( ( rule__TextArea__Group__0 ) )
            // InternalQuickGUI.g:243:3: ( rule__TextArea__Group__0 )
            {
             before(grammarAccess.getTextAreaAccess().getGroup()); 
            // InternalQuickGUI.g:244:3: ( rule__TextArea__Group__0 )
            // InternalQuickGUI.g:244:4: rule__TextArea__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TextArea__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTextAreaAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTextArea"


    // $ANTLR start "entryRuleCheckBox"
    // InternalQuickGUI.g:253:1: entryRuleCheckBox : ruleCheckBox EOF ;
    public final void entryRuleCheckBox() throws RecognitionException {
        try {
            // InternalQuickGUI.g:254:1: ( ruleCheckBox EOF )
            // InternalQuickGUI.g:255:1: ruleCheckBox EOF
            {
             before(grammarAccess.getCheckBoxRule()); 
            pushFollow(FOLLOW_1);
            ruleCheckBox();

            state._fsp--;

             after(grammarAccess.getCheckBoxRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCheckBox"


    // $ANTLR start "ruleCheckBox"
    // InternalQuickGUI.g:262:1: ruleCheckBox : ( ( rule__CheckBox__Group__0 ) ) ;
    public final void ruleCheckBox() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:266:2: ( ( ( rule__CheckBox__Group__0 ) ) )
            // InternalQuickGUI.g:267:2: ( ( rule__CheckBox__Group__0 ) )
            {
            // InternalQuickGUI.g:267:2: ( ( rule__CheckBox__Group__0 ) )
            // InternalQuickGUI.g:268:3: ( rule__CheckBox__Group__0 )
            {
             before(grammarAccess.getCheckBoxAccess().getGroup()); 
            // InternalQuickGUI.g:269:3: ( rule__CheckBox__Group__0 )
            // InternalQuickGUI.g:269:4: rule__CheckBox__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CheckBox__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCheckBoxAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCheckBox"


    // $ANTLR start "entryRuleComboBox"
    // InternalQuickGUI.g:278:1: entryRuleComboBox : ruleComboBox EOF ;
    public final void entryRuleComboBox() throws RecognitionException {
        try {
            // InternalQuickGUI.g:279:1: ( ruleComboBox EOF )
            // InternalQuickGUI.g:280:1: ruleComboBox EOF
            {
             before(grammarAccess.getComboBoxRule()); 
            pushFollow(FOLLOW_1);
            ruleComboBox();

            state._fsp--;

             after(grammarAccess.getComboBoxRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleComboBox"


    // $ANTLR start "ruleComboBox"
    // InternalQuickGUI.g:287:1: ruleComboBox : ( ( rule__ComboBox__Group__0 ) ) ;
    public final void ruleComboBox() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:291:2: ( ( ( rule__ComboBox__Group__0 ) ) )
            // InternalQuickGUI.g:292:2: ( ( rule__ComboBox__Group__0 ) )
            {
            // InternalQuickGUI.g:292:2: ( ( rule__ComboBox__Group__0 ) )
            // InternalQuickGUI.g:293:3: ( rule__ComboBox__Group__0 )
            {
             before(grammarAccess.getComboBoxAccess().getGroup()); 
            // InternalQuickGUI.g:294:3: ( rule__ComboBox__Group__0 )
            // InternalQuickGUI.g:294:4: rule__ComboBox__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ComboBox__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getComboBoxAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleComboBox"


    // $ANTLR start "entryRuleSlider"
    // InternalQuickGUI.g:303:1: entryRuleSlider : ruleSlider EOF ;
    public final void entryRuleSlider() throws RecognitionException {
        try {
            // InternalQuickGUI.g:304:1: ( ruleSlider EOF )
            // InternalQuickGUI.g:305:1: ruleSlider EOF
            {
             before(grammarAccess.getSliderRule()); 
            pushFollow(FOLLOW_1);
            ruleSlider();

            state._fsp--;

             after(grammarAccess.getSliderRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSlider"


    // $ANTLR start "ruleSlider"
    // InternalQuickGUI.g:312:1: ruleSlider : ( ( rule__Slider__Group__0 ) ) ;
    public final void ruleSlider() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:316:2: ( ( ( rule__Slider__Group__0 ) ) )
            // InternalQuickGUI.g:317:2: ( ( rule__Slider__Group__0 ) )
            {
            // InternalQuickGUI.g:317:2: ( ( rule__Slider__Group__0 ) )
            // InternalQuickGUI.g:318:3: ( rule__Slider__Group__0 )
            {
             before(grammarAccess.getSliderAccess().getGroup()); 
            // InternalQuickGUI.g:319:3: ( rule__Slider__Group__0 )
            // InternalQuickGUI.g:319:4: rule__Slider__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Slider__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSliderAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSlider"


    // $ANTLR start "entryRuleSeparator"
    // InternalQuickGUI.g:328:1: entryRuleSeparator : ruleSeparator EOF ;
    public final void entryRuleSeparator() throws RecognitionException {
        try {
            // InternalQuickGUI.g:329:1: ( ruleSeparator EOF )
            // InternalQuickGUI.g:330:1: ruleSeparator EOF
            {
             before(grammarAccess.getSeparatorRule()); 
            pushFollow(FOLLOW_1);
            ruleSeparator();

            state._fsp--;

             after(grammarAccess.getSeparatorRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSeparator"


    // $ANTLR start "ruleSeparator"
    // InternalQuickGUI.g:337:1: ruleSeparator : ( ( rule__Separator__Group__0 ) ) ;
    public final void ruleSeparator() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:341:2: ( ( ( rule__Separator__Group__0 ) ) )
            // InternalQuickGUI.g:342:2: ( ( rule__Separator__Group__0 ) )
            {
            // InternalQuickGUI.g:342:2: ( ( rule__Separator__Group__0 ) )
            // InternalQuickGUI.g:343:3: ( rule__Separator__Group__0 )
            {
             before(grammarAccess.getSeparatorAccess().getGroup()); 
            // InternalQuickGUI.g:344:3: ( rule__Separator__Group__0 )
            // InternalQuickGUI.g:344:4: rule__Separator__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Separator__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSeparatorAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSeparator"


    // $ANTLR start "entryRulePanel"
    // InternalQuickGUI.g:353:1: entryRulePanel : rulePanel EOF ;
    public final void entryRulePanel() throws RecognitionException {
        try {
            // InternalQuickGUI.g:354:1: ( rulePanel EOF )
            // InternalQuickGUI.g:355:1: rulePanel EOF
            {
             before(grammarAccess.getPanelRule()); 
            pushFollow(FOLLOW_1);
            rulePanel();

            state._fsp--;

             after(grammarAccess.getPanelRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRulePanel"


    // $ANTLR start "rulePanel"
    // InternalQuickGUI.g:362:1: rulePanel : ( ( rule__Panel__Group__0 ) ) ;
    public final void rulePanel() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:366:2: ( ( ( rule__Panel__Group__0 ) ) )
            // InternalQuickGUI.g:367:2: ( ( rule__Panel__Group__0 ) )
            {
            // InternalQuickGUI.g:367:2: ( ( rule__Panel__Group__0 ) )
            // InternalQuickGUI.g:368:3: ( rule__Panel__Group__0 )
            {
             before(grammarAccess.getPanelAccess().getGroup()); 
            // InternalQuickGUI.g:369:3: ( rule__Panel__Group__0 )
            // InternalQuickGUI.g:369:4: rule__Panel__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Panel__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getPanelAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePanel"


    // $ANTLR start "entryRuleWhenRule"
    // InternalQuickGUI.g:378:1: entryRuleWhenRule : ruleWhenRule EOF ;
    public final void entryRuleWhenRule() throws RecognitionException {
        try {
            // InternalQuickGUI.g:379:1: ( ruleWhenRule EOF )
            // InternalQuickGUI.g:380:1: ruleWhenRule EOF
            {
             before(grammarAccess.getWhenRuleRule()); 
            pushFollow(FOLLOW_1);
            ruleWhenRule();

            state._fsp--;

             after(grammarAccess.getWhenRuleRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleWhenRule"


    // $ANTLR start "ruleWhenRule"
    // InternalQuickGUI.g:387:1: ruleWhenRule : ( ( rule__WhenRule__Group__0 ) ) ;
    public final void ruleWhenRule() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:391:2: ( ( ( rule__WhenRule__Group__0 ) ) )
            // InternalQuickGUI.g:392:2: ( ( rule__WhenRule__Group__0 ) )
            {
            // InternalQuickGUI.g:392:2: ( ( rule__WhenRule__Group__0 ) )
            // InternalQuickGUI.g:393:3: ( rule__WhenRule__Group__0 )
            {
             before(grammarAccess.getWhenRuleAccess().getGroup()); 
            // InternalQuickGUI.g:394:3: ( rule__WhenRule__Group__0 )
            // InternalQuickGUI.g:394:4: rule__WhenRule__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getWhenRuleAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWhenRule"


    // $ANTLR start "entryRuleClassifyBlock"
    // InternalQuickGUI.g:403:1: entryRuleClassifyBlock : ruleClassifyBlock EOF ;
    public final void entryRuleClassifyBlock() throws RecognitionException {
        try {
            // InternalQuickGUI.g:404:1: ( ruleClassifyBlock EOF )
            // InternalQuickGUI.g:405:1: ruleClassifyBlock EOF
            {
             before(grammarAccess.getClassifyBlockRule()); 
            pushFollow(FOLLOW_1);
            ruleClassifyBlock();

            state._fsp--;

             after(grammarAccess.getClassifyBlockRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleClassifyBlock"


    // $ANTLR start "ruleClassifyBlock"
    // InternalQuickGUI.g:412:1: ruleClassifyBlock : ( ( rule__ClassifyBlock__Group__0 ) ) ;
    public final void ruleClassifyBlock() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:416:2: ( ( ( rule__ClassifyBlock__Group__0 ) ) )
            // InternalQuickGUI.g:417:2: ( ( rule__ClassifyBlock__Group__0 ) )
            {
            // InternalQuickGUI.g:417:2: ( ( rule__ClassifyBlock__Group__0 ) )
            // InternalQuickGUI.g:418:3: ( rule__ClassifyBlock__Group__0 )
            {
             before(grammarAccess.getClassifyBlockAccess().getGroup()); 
            // InternalQuickGUI.g:419:3: ( rule__ClassifyBlock__Group__0 )
            // InternalQuickGUI.g:419:4: rule__ClassifyBlock__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ClassifyBlock__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getClassifyBlockAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleClassifyBlock"


    // $ANTLR start "entryRuleClassifyEntry"
    // InternalQuickGUI.g:428:1: entryRuleClassifyEntry : ruleClassifyEntry EOF ;
    public final void entryRuleClassifyEntry() throws RecognitionException {
        try {
            // InternalQuickGUI.g:429:1: ( ruleClassifyEntry EOF )
            // InternalQuickGUI.g:430:1: ruleClassifyEntry EOF
            {
             before(grammarAccess.getClassifyEntryRule()); 
            pushFollow(FOLLOW_1);
            ruleClassifyEntry();

            state._fsp--;

             after(grammarAccess.getClassifyEntryRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleClassifyEntry"


    // $ANTLR start "ruleClassifyEntry"
    // InternalQuickGUI.g:437:1: ruleClassifyEntry : ( ( rule__ClassifyEntry__Group__0 ) ) ;
    public final void ruleClassifyEntry() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:441:2: ( ( ( rule__ClassifyEntry__Group__0 ) ) )
            // InternalQuickGUI.g:442:2: ( ( rule__ClassifyEntry__Group__0 ) )
            {
            // InternalQuickGUI.g:442:2: ( ( rule__ClassifyEntry__Group__0 ) )
            // InternalQuickGUI.g:443:3: ( rule__ClassifyEntry__Group__0 )
            {
             before(grammarAccess.getClassifyEntryAccess().getGroup()); 
            // InternalQuickGUI.g:444:3: ( rule__ClassifyEntry__Group__0 )
            // InternalQuickGUI.g:444:4: rule__ClassifyEntry__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ClassifyEntry__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getClassifyEntryAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleClassifyEntry"


    // $ANTLR start "entryRuleOnBlock"
    // InternalQuickGUI.g:453:1: entryRuleOnBlock : ruleOnBlock EOF ;
    public final void entryRuleOnBlock() throws RecognitionException {
        try {
            // InternalQuickGUI.g:454:1: ( ruleOnBlock EOF )
            // InternalQuickGUI.g:455:1: ruleOnBlock EOF
            {
             before(grammarAccess.getOnBlockRule()); 
            pushFollow(FOLLOW_1);
            ruleOnBlock();

            state._fsp--;

             after(grammarAccess.getOnBlockRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleOnBlock"


    // $ANTLR start "ruleOnBlock"
    // InternalQuickGUI.g:462:1: ruleOnBlock : ( ( rule__OnBlock__Group__0 ) ) ;
    public final void ruleOnBlock() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:466:2: ( ( ( rule__OnBlock__Group__0 ) ) )
            // InternalQuickGUI.g:467:2: ( ( rule__OnBlock__Group__0 ) )
            {
            // InternalQuickGUI.g:467:2: ( ( rule__OnBlock__Group__0 ) )
            // InternalQuickGUI.g:468:3: ( rule__OnBlock__Group__0 )
            {
             before(grammarAccess.getOnBlockAccess().getGroup()); 
            // InternalQuickGUI.g:469:3: ( rule__OnBlock__Group__0 )
            // InternalQuickGUI.g:469:4: rule__OnBlock__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__OnBlock__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getOnBlockAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleOnBlock"


    // $ANTLR start "entryRuleColumnsClause"
    // InternalQuickGUI.g:478:1: entryRuleColumnsClause : ruleColumnsClause EOF ;
    public final void entryRuleColumnsClause() throws RecognitionException {
        try {
            // InternalQuickGUI.g:479:1: ( ruleColumnsClause EOF )
            // InternalQuickGUI.g:480:1: ruleColumnsClause EOF
            {
             before(grammarAccess.getColumnsClauseRule()); 
            pushFollow(FOLLOW_1);
            ruleColumnsClause();

            state._fsp--;

             after(grammarAccess.getColumnsClauseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleColumnsClause"


    // $ANTLR start "ruleColumnsClause"
    // InternalQuickGUI.g:487:1: ruleColumnsClause : ( ( rule__ColumnsClause__Group__0 ) ) ;
    public final void ruleColumnsClause() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:491:2: ( ( ( rule__ColumnsClause__Group__0 ) ) )
            // InternalQuickGUI.g:492:2: ( ( rule__ColumnsClause__Group__0 ) )
            {
            // InternalQuickGUI.g:492:2: ( ( rule__ColumnsClause__Group__0 ) )
            // InternalQuickGUI.g:493:3: ( rule__ColumnsClause__Group__0 )
            {
             before(grammarAccess.getColumnsClauseAccess().getGroup()); 
            // InternalQuickGUI.g:494:3: ( rule__ColumnsClause__Group__0 )
            // InternalQuickGUI.g:494:4: rule__ColumnsClause__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ColumnsClause__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getColumnsClauseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleColumnsClause"


    // $ANTLR start "entryRuleRowsClause"
    // InternalQuickGUI.g:503:1: entryRuleRowsClause : ruleRowsClause EOF ;
    public final void entryRuleRowsClause() throws RecognitionException {
        try {
            // InternalQuickGUI.g:504:1: ( ruleRowsClause EOF )
            // InternalQuickGUI.g:505:1: ruleRowsClause EOF
            {
             before(grammarAccess.getRowsClauseRule()); 
            pushFollow(FOLLOW_1);
            ruleRowsClause();

            state._fsp--;

             after(grammarAccess.getRowsClauseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRowsClause"


    // $ANTLR start "ruleRowsClause"
    // InternalQuickGUI.g:512:1: ruleRowsClause : ( ( rule__RowsClause__Group__0 ) ) ;
    public final void ruleRowsClause() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:516:2: ( ( ( rule__RowsClause__Group__0 ) ) )
            // InternalQuickGUI.g:517:2: ( ( rule__RowsClause__Group__0 ) )
            {
            // InternalQuickGUI.g:517:2: ( ( rule__RowsClause__Group__0 ) )
            // InternalQuickGUI.g:518:3: ( rule__RowsClause__Group__0 )
            {
             before(grammarAccess.getRowsClauseAccess().getGroup()); 
            // InternalQuickGUI.g:519:3: ( rule__RowsClause__Group__0 )
            // InternalQuickGUI.g:519:4: rule__RowsClause__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RowsClause__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRowsClauseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRowsClause"


    // $ANTLR start "entryRuleColsClause"
    // InternalQuickGUI.g:528:1: entryRuleColsClause : ruleColsClause EOF ;
    public final void entryRuleColsClause() throws RecognitionException {
        try {
            // InternalQuickGUI.g:529:1: ( ruleColsClause EOF )
            // InternalQuickGUI.g:530:1: ruleColsClause EOF
            {
             before(grammarAccess.getColsClauseRule()); 
            pushFollow(FOLLOW_1);
            ruleColsClause();

            state._fsp--;

             after(grammarAccess.getColsClauseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleColsClause"


    // $ANTLR start "ruleColsClause"
    // InternalQuickGUI.g:537:1: ruleColsClause : ( ( rule__ColsClause__Group__0 ) ) ;
    public final void ruleColsClause() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:541:2: ( ( ( rule__ColsClause__Group__0 ) ) )
            // InternalQuickGUI.g:542:2: ( ( rule__ColsClause__Group__0 ) )
            {
            // InternalQuickGUI.g:542:2: ( ( rule__ColsClause__Group__0 ) )
            // InternalQuickGUI.g:543:3: ( rule__ColsClause__Group__0 )
            {
             before(grammarAccess.getColsClauseAccess().getGroup()); 
            // InternalQuickGUI.g:544:3: ( rule__ColsClause__Group__0 )
            // InternalQuickGUI.g:544:4: rule__ColsClause__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ColsClause__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getColsClauseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleColsClause"


    // $ANTLR start "entryRuleItemsClause"
    // InternalQuickGUI.g:553:1: entryRuleItemsClause : ruleItemsClause EOF ;
    public final void entryRuleItemsClause() throws RecognitionException {
        try {
            // InternalQuickGUI.g:554:1: ( ruleItemsClause EOF )
            // InternalQuickGUI.g:555:1: ruleItemsClause EOF
            {
             before(grammarAccess.getItemsClauseRule()); 
            pushFollow(FOLLOW_1);
            ruleItemsClause();

            state._fsp--;

             after(grammarAccess.getItemsClauseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleItemsClause"


    // $ANTLR start "ruleItemsClause"
    // InternalQuickGUI.g:562:1: ruleItemsClause : ( ( rule__ItemsClause__Group__0 ) ) ;
    public final void ruleItemsClause() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:566:2: ( ( ( rule__ItemsClause__Group__0 ) ) )
            // InternalQuickGUI.g:567:2: ( ( rule__ItemsClause__Group__0 ) )
            {
            // InternalQuickGUI.g:567:2: ( ( rule__ItemsClause__Group__0 ) )
            // InternalQuickGUI.g:568:3: ( rule__ItemsClause__Group__0 )
            {
             before(grammarAccess.getItemsClauseAccess().getGroup()); 
            // InternalQuickGUI.g:569:3: ( rule__ItemsClause__Group__0 )
            // InternalQuickGUI.g:569:4: rule__ItemsClause__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getItemsClauseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleItemsClause"


    // $ANTLR start "entryRuleRangeClause"
    // InternalQuickGUI.g:578:1: entryRuleRangeClause : ruleRangeClause EOF ;
    public final void entryRuleRangeClause() throws RecognitionException {
        try {
            // InternalQuickGUI.g:579:1: ( ruleRangeClause EOF )
            // InternalQuickGUI.g:580:1: ruleRangeClause EOF
            {
             before(grammarAccess.getRangeClauseRule()); 
            pushFollow(FOLLOW_1);
            ruleRangeClause();

            state._fsp--;

             after(grammarAccess.getRangeClauseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRangeClause"


    // $ANTLR start "ruleRangeClause"
    // InternalQuickGUI.g:587:1: ruleRangeClause : ( ( rule__RangeClause__Group__0 ) ) ;
    public final void ruleRangeClause() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:591:2: ( ( ( rule__RangeClause__Group__0 ) ) )
            // InternalQuickGUI.g:592:2: ( ( rule__RangeClause__Group__0 ) )
            {
            // InternalQuickGUI.g:592:2: ( ( rule__RangeClause__Group__0 ) )
            // InternalQuickGUI.g:593:3: ( rule__RangeClause__Group__0 )
            {
             before(grammarAccess.getRangeClauseAccess().getGroup()); 
            // InternalQuickGUI.g:594:3: ( rule__RangeClause__Group__0 )
            // InternalQuickGUI.g:594:4: rule__RangeClause__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RangeClause__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRangeClauseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRangeClause"


    // $ANTLR start "entryRuleValueClause"
    // InternalQuickGUI.g:603:1: entryRuleValueClause : ruleValueClause EOF ;
    public final void entryRuleValueClause() throws RecognitionException {
        try {
            // InternalQuickGUI.g:604:1: ( ruleValueClause EOF )
            // InternalQuickGUI.g:605:1: ruleValueClause EOF
            {
             before(grammarAccess.getValueClauseRule()); 
            pushFollow(FOLLOW_1);
            ruleValueClause();

            state._fsp--;

             after(grammarAccess.getValueClauseRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleValueClause"


    // $ANTLR start "ruleValueClause"
    // InternalQuickGUI.g:612:1: ruleValueClause : ( ( rule__ValueClause__Group__0 ) ) ;
    public final void ruleValueClause() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:616:2: ( ( ( rule__ValueClause__Group__0 ) ) )
            // InternalQuickGUI.g:617:2: ( ( rule__ValueClause__Group__0 ) )
            {
            // InternalQuickGUI.g:617:2: ( ( rule__ValueClause__Group__0 ) )
            // InternalQuickGUI.g:618:3: ( rule__ValueClause__Group__0 )
            {
             before(grammarAccess.getValueClauseAccess().getGroup()); 
            // InternalQuickGUI.g:619:3: ( rule__ValueClause__Group__0 )
            // InternalQuickGUI.g:619:4: rule__ValueClause__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ValueClause__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getValueClauseAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleValueClause"


    // $ANTLR start "rule__Element__Alternatives"
    // InternalQuickGUI.g:627:1: rule__Element__Alternatives : ( ( ruleLabel ) | ( ruleButton ) | ( ruleTextField ) | ( ruleTextArea ) | ( ruleCheckBox ) | ( ruleComboBox ) | ( ruleSlider ) | ( ruleSeparator ) | ( rulePanel ) | ( ruleWhenRule ) );
    public final void rule__Element__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:631:1: ( ( ruleLabel ) | ( ruleButton ) | ( ruleTextField ) | ( ruleTextArea ) | ( ruleCheckBox ) | ( ruleComboBox ) | ( ruleSlider ) | ( ruleSeparator ) | ( rulePanel ) | ( ruleWhenRule ) )
            int alt1=10;
            switch ( input.LA(1) ) {
            case 18:
                {
                alt1=1;
                }
                break;
            case 19:
                {
                alt1=2;
                }
                break;
            case 20:
                {
                alt1=3;
                }
                break;
            case 21:
                {
                alt1=4;
                }
                break;
            case 22:
                {
                alt1=5;
                }
                break;
            case 23:
                {
                alt1=6;
                }
                break;
            case 24:
                {
                alt1=7;
                }
                break;
            case 25:
                {
                alt1=8;
                }
                break;
            case 26:
                {
                alt1=9;
                }
                break;
            case 27:
                {
                alt1=10;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalQuickGUI.g:632:2: ( ruleLabel )
                    {
                    // InternalQuickGUI.g:632:2: ( ruleLabel )
                    // InternalQuickGUI.g:633:3: ruleLabel
                    {
                     before(grammarAccess.getElementAccess().getLabelParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleLabel();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getLabelParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalQuickGUI.g:638:2: ( ruleButton )
                    {
                    // InternalQuickGUI.g:638:2: ( ruleButton )
                    // InternalQuickGUI.g:639:3: ruleButton
                    {
                     before(grammarAccess.getElementAccess().getButtonParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleButton();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getButtonParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalQuickGUI.g:644:2: ( ruleTextField )
                    {
                    // InternalQuickGUI.g:644:2: ( ruleTextField )
                    // InternalQuickGUI.g:645:3: ruleTextField
                    {
                     before(grammarAccess.getElementAccess().getTextFieldParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleTextField();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getTextFieldParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalQuickGUI.g:650:2: ( ruleTextArea )
                    {
                    // InternalQuickGUI.g:650:2: ( ruleTextArea )
                    // InternalQuickGUI.g:651:3: ruleTextArea
                    {
                     before(grammarAccess.getElementAccess().getTextAreaParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleTextArea();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getTextAreaParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalQuickGUI.g:656:2: ( ruleCheckBox )
                    {
                    // InternalQuickGUI.g:656:2: ( ruleCheckBox )
                    // InternalQuickGUI.g:657:3: ruleCheckBox
                    {
                     before(grammarAccess.getElementAccess().getCheckBoxParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleCheckBox();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getCheckBoxParserRuleCall_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalQuickGUI.g:662:2: ( ruleComboBox )
                    {
                    // InternalQuickGUI.g:662:2: ( ruleComboBox )
                    // InternalQuickGUI.g:663:3: ruleComboBox
                    {
                     before(grammarAccess.getElementAccess().getComboBoxParserRuleCall_5()); 
                    pushFollow(FOLLOW_2);
                    ruleComboBox();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getComboBoxParserRuleCall_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalQuickGUI.g:668:2: ( ruleSlider )
                    {
                    // InternalQuickGUI.g:668:2: ( ruleSlider )
                    // InternalQuickGUI.g:669:3: ruleSlider
                    {
                     before(grammarAccess.getElementAccess().getSliderParserRuleCall_6()); 
                    pushFollow(FOLLOW_2);
                    ruleSlider();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getSliderParserRuleCall_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalQuickGUI.g:674:2: ( ruleSeparator )
                    {
                    // InternalQuickGUI.g:674:2: ( ruleSeparator )
                    // InternalQuickGUI.g:675:3: ruleSeparator
                    {
                     before(grammarAccess.getElementAccess().getSeparatorParserRuleCall_7()); 
                    pushFollow(FOLLOW_2);
                    ruleSeparator();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getSeparatorParserRuleCall_7()); 

                    }


                    }
                    break;
                case 9 :
                    // InternalQuickGUI.g:680:2: ( rulePanel )
                    {
                    // InternalQuickGUI.g:680:2: ( rulePanel )
                    // InternalQuickGUI.g:681:3: rulePanel
                    {
                     before(grammarAccess.getElementAccess().getPanelParserRuleCall_8()); 
                    pushFollow(FOLLOW_2);
                    rulePanel();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getPanelParserRuleCall_8()); 

                    }


                    }
                    break;
                case 10 :
                    // InternalQuickGUI.g:686:2: ( ruleWhenRule )
                    {
                    // InternalQuickGUI.g:686:2: ( ruleWhenRule )
                    // InternalQuickGUI.g:687:3: ruleWhenRule
                    {
                     before(grammarAccess.getElementAccess().getWhenRuleParserRuleCall_9()); 
                    pushFollow(FOLLOW_2);
                    ruleWhenRule();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getWhenRuleParserRuleCall_9()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Element__Alternatives"


    // $ANTLR start "rule__Window__Group__0"
    // InternalQuickGUI.g:696:1: rule__Window__Group__0 : rule__Window__Group__0__Impl rule__Window__Group__1 ;
    public final void rule__Window__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:700:1: ( rule__Window__Group__0__Impl rule__Window__Group__1 )
            // InternalQuickGUI.g:701:2: rule__Window__Group__0__Impl rule__Window__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Window__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Window__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__0"


    // $ANTLR start "rule__Window__Group__0__Impl"
    // InternalQuickGUI.g:708:1: rule__Window__Group__0__Impl : ( 'window' ) ;
    public final void rule__Window__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:712:1: ( ( 'window' ) )
            // InternalQuickGUI.g:713:1: ( 'window' )
            {
            // InternalQuickGUI.g:713:1: ( 'window' )
            // InternalQuickGUI.g:714:2: 'window'
            {
             before(grammarAccess.getWindowAccess().getWindowKeyword_0()); 
            match(input,11,FOLLOW_2); 
             after(grammarAccess.getWindowAccess().getWindowKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__0__Impl"


    // $ANTLR start "rule__Window__Group__1"
    // InternalQuickGUI.g:723:1: rule__Window__Group__1 : rule__Window__Group__1__Impl rule__Window__Group__2 ;
    public final void rule__Window__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:727:1: ( rule__Window__Group__1__Impl rule__Window__Group__2 )
            // InternalQuickGUI.g:728:2: rule__Window__Group__1__Impl rule__Window__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Window__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Window__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__1"


    // $ANTLR start "rule__Window__Group__1__Impl"
    // InternalQuickGUI.g:735:1: rule__Window__Group__1__Impl : ( ( rule__Window__TitleAssignment_1 ) ) ;
    public final void rule__Window__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:739:1: ( ( ( rule__Window__TitleAssignment_1 ) ) )
            // InternalQuickGUI.g:740:1: ( ( rule__Window__TitleAssignment_1 ) )
            {
            // InternalQuickGUI.g:740:1: ( ( rule__Window__TitleAssignment_1 ) )
            // InternalQuickGUI.g:741:2: ( rule__Window__TitleAssignment_1 )
            {
             before(grammarAccess.getWindowAccess().getTitleAssignment_1()); 
            // InternalQuickGUI.g:742:2: ( rule__Window__TitleAssignment_1 )
            // InternalQuickGUI.g:742:3: rule__Window__TitleAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Window__TitleAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getWindowAccess().getTitleAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__1__Impl"


    // $ANTLR start "rule__Window__Group__2"
    // InternalQuickGUI.g:750:1: rule__Window__Group__2 : rule__Window__Group__2__Impl rule__Window__Group__3 ;
    public final void rule__Window__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:754:1: ( rule__Window__Group__2__Impl rule__Window__Group__3 )
            // InternalQuickGUI.g:755:2: rule__Window__Group__2__Impl rule__Window__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__Window__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Window__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__2"


    // $ANTLR start "rule__Window__Group__2__Impl"
    // InternalQuickGUI.g:762:1: rule__Window__Group__2__Impl : ( ( rule__Window__SizeAssignment_2 )? ) ;
    public final void rule__Window__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:766:1: ( ( ( rule__Window__SizeAssignment_2 )? ) )
            // InternalQuickGUI.g:767:1: ( ( rule__Window__SizeAssignment_2 )? )
            {
            // InternalQuickGUI.g:767:1: ( ( rule__Window__SizeAssignment_2 )? )
            // InternalQuickGUI.g:768:2: ( rule__Window__SizeAssignment_2 )?
            {
             before(grammarAccess.getWindowAccess().getSizeAssignment_2()); 
            // InternalQuickGUI.g:769:2: ( rule__Window__SizeAssignment_2 )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==14) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalQuickGUI.g:769:3: rule__Window__SizeAssignment_2
                    {
                    pushFollow(FOLLOW_2);
                    rule__Window__SizeAssignment_2();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getWindowAccess().getSizeAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__2__Impl"


    // $ANTLR start "rule__Window__Group__3"
    // InternalQuickGUI.g:777:1: rule__Window__Group__3 : rule__Window__Group__3__Impl rule__Window__Group__4 ;
    public final void rule__Window__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:781:1: ( rule__Window__Group__3__Impl rule__Window__Group__4 )
            // InternalQuickGUI.g:782:2: rule__Window__Group__3__Impl rule__Window__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__Window__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Window__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__3"


    // $ANTLR start "rule__Window__Group__3__Impl"
    // InternalQuickGUI.g:789:1: rule__Window__Group__3__Impl : ( '{' ) ;
    public final void rule__Window__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:793:1: ( ( '{' ) )
            // InternalQuickGUI.g:794:1: ( '{' )
            {
            // InternalQuickGUI.g:794:1: ( '{' )
            // InternalQuickGUI.g:795:2: '{'
            {
             before(grammarAccess.getWindowAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getWindowAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__3__Impl"


    // $ANTLR start "rule__Window__Group__4"
    // InternalQuickGUI.g:804:1: rule__Window__Group__4 : rule__Window__Group__4__Impl rule__Window__Group__5 ;
    public final void rule__Window__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:808:1: ( rule__Window__Group__4__Impl rule__Window__Group__5 )
            // InternalQuickGUI.g:809:2: rule__Window__Group__4__Impl rule__Window__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__Window__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Window__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__4"


    // $ANTLR start "rule__Window__Group__4__Impl"
    // InternalQuickGUI.g:816:1: rule__Window__Group__4__Impl : ( ( rule__Window__ElementsAssignment_4 )* ) ;
    public final void rule__Window__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:820:1: ( ( ( rule__Window__ElementsAssignment_4 )* ) )
            // InternalQuickGUI.g:821:1: ( ( rule__Window__ElementsAssignment_4 )* )
            {
            // InternalQuickGUI.g:821:1: ( ( rule__Window__ElementsAssignment_4 )* )
            // InternalQuickGUI.g:822:2: ( rule__Window__ElementsAssignment_4 )*
            {
             before(grammarAccess.getWindowAccess().getElementsAssignment_4()); 
            // InternalQuickGUI.g:823:2: ( rule__Window__ElementsAssignment_4 )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( ((LA3_0>=18 && LA3_0<=27)) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalQuickGUI.g:823:3: rule__Window__ElementsAssignment_4
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__Window__ElementsAssignment_4();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

             after(grammarAccess.getWindowAccess().getElementsAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__4__Impl"


    // $ANTLR start "rule__Window__Group__5"
    // InternalQuickGUI.g:831:1: rule__Window__Group__5 : rule__Window__Group__5__Impl ;
    public final void rule__Window__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:835:1: ( rule__Window__Group__5__Impl )
            // InternalQuickGUI.g:836:2: rule__Window__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Window__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__5"


    // $ANTLR start "rule__Window__Group__5__Impl"
    // InternalQuickGUI.g:842:1: rule__Window__Group__5__Impl : ( '}' ) ;
    public final void rule__Window__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:846:1: ( ( '}' ) )
            // InternalQuickGUI.g:847:1: ( '}' )
            {
            // InternalQuickGUI.g:847:1: ( '}' )
            // InternalQuickGUI.g:848:2: '}'
            {
             before(grammarAccess.getWindowAccess().getRightCurlyBracketKeyword_5()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getWindowAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__Group__5__Impl"


    // $ANTLR start "rule__SizeClause__Group__0"
    // InternalQuickGUI.g:858:1: rule__SizeClause__Group__0 : rule__SizeClause__Group__0__Impl rule__SizeClause__Group__1 ;
    public final void rule__SizeClause__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:862:1: ( rule__SizeClause__Group__0__Impl rule__SizeClause__Group__1 )
            // InternalQuickGUI.g:863:2: rule__SizeClause__Group__0__Impl rule__SizeClause__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__SizeClause__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizeClause__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__0"


    // $ANTLR start "rule__SizeClause__Group__0__Impl"
    // InternalQuickGUI.g:870:1: rule__SizeClause__Group__0__Impl : ( 'size' ) ;
    public final void rule__SizeClause__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:874:1: ( ( 'size' ) )
            // InternalQuickGUI.g:875:1: ( 'size' )
            {
            // InternalQuickGUI.g:875:1: ( 'size' )
            // InternalQuickGUI.g:876:2: 'size'
            {
             before(grammarAccess.getSizeClauseAccess().getSizeKeyword_0()); 
            match(input,14,FOLLOW_2); 
             after(grammarAccess.getSizeClauseAccess().getSizeKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__0__Impl"


    // $ANTLR start "rule__SizeClause__Group__1"
    // InternalQuickGUI.g:885:1: rule__SizeClause__Group__1 : rule__SizeClause__Group__1__Impl rule__SizeClause__Group__2 ;
    public final void rule__SizeClause__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:889:1: ( rule__SizeClause__Group__1__Impl rule__SizeClause__Group__2 )
            // InternalQuickGUI.g:890:2: rule__SizeClause__Group__1__Impl rule__SizeClause__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__SizeClause__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizeClause__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__1"


    // $ANTLR start "rule__SizeClause__Group__1__Impl"
    // InternalQuickGUI.g:897:1: rule__SizeClause__Group__1__Impl : ( '(' ) ;
    public final void rule__SizeClause__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:901:1: ( ( '(' ) )
            // InternalQuickGUI.g:902:1: ( '(' )
            {
            // InternalQuickGUI.g:902:1: ( '(' )
            // InternalQuickGUI.g:903:2: '('
            {
             before(grammarAccess.getSizeClauseAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getSizeClauseAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__1__Impl"


    // $ANTLR start "rule__SizeClause__Group__2"
    // InternalQuickGUI.g:912:1: rule__SizeClause__Group__2 : rule__SizeClause__Group__2__Impl rule__SizeClause__Group__3 ;
    public final void rule__SizeClause__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:916:1: ( rule__SizeClause__Group__2__Impl rule__SizeClause__Group__3 )
            // InternalQuickGUI.g:917:2: rule__SizeClause__Group__2__Impl rule__SizeClause__Group__3
            {
            pushFollow(FOLLOW_9);
            rule__SizeClause__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizeClause__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__2"


    // $ANTLR start "rule__SizeClause__Group__2__Impl"
    // InternalQuickGUI.g:924:1: rule__SizeClause__Group__2__Impl : ( ( rule__SizeClause__WidthAssignment_2 ) ) ;
    public final void rule__SizeClause__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:928:1: ( ( ( rule__SizeClause__WidthAssignment_2 ) ) )
            // InternalQuickGUI.g:929:1: ( ( rule__SizeClause__WidthAssignment_2 ) )
            {
            // InternalQuickGUI.g:929:1: ( ( rule__SizeClause__WidthAssignment_2 ) )
            // InternalQuickGUI.g:930:2: ( rule__SizeClause__WidthAssignment_2 )
            {
             before(grammarAccess.getSizeClauseAccess().getWidthAssignment_2()); 
            // InternalQuickGUI.g:931:2: ( rule__SizeClause__WidthAssignment_2 )
            // InternalQuickGUI.g:931:3: rule__SizeClause__WidthAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__SizeClause__WidthAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getSizeClauseAccess().getWidthAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__2__Impl"


    // $ANTLR start "rule__SizeClause__Group__3"
    // InternalQuickGUI.g:939:1: rule__SizeClause__Group__3 : rule__SizeClause__Group__3__Impl rule__SizeClause__Group__4 ;
    public final void rule__SizeClause__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:943:1: ( rule__SizeClause__Group__3__Impl rule__SizeClause__Group__4 )
            // InternalQuickGUI.g:944:2: rule__SizeClause__Group__3__Impl rule__SizeClause__Group__4
            {
            pushFollow(FOLLOW_8);
            rule__SizeClause__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizeClause__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__3"


    // $ANTLR start "rule__SizeClause__Group__3__Impl"
    // InternalQuickGUI.g:951:1: rule__SizeClause__Group__3__Impl : ( ',' ) ;
    public final void rule__SizeClause__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:955:1: ( ( ',' ) )
            // InternalQuickGUI.g:956:1: ( ',' )
            {
            // InternalQuickGUI.g:956:1: ( ',' )
            // InternalQuickGUI.g:957:2: ','
            {
             before(grammarAccess.getSizeClauseAccess().getCommaKeyword_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getSizeClauseAccess().getCommaKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__3__Impl"


    // $ANTLR start "rule__SizeClause__Group__4"
    // InternalQuickGUI.g:966:1: rule__SizeClause__Group__4 : rule__SizeClause__Group__4__Impl rule__SizeClause__Group__5 ;
    public final void rule__SizeClause__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:970:1: ( rule__SizeClause__Group__4__Impl rule__SizeClause__Group__5 )
            // InternalQuickGUI.g:971:2: rule__SizeClause__Group__4__Impl rule__SizeClause__Group__5
            {
            pushFollow(FOLLOW_10);
            rule__SizeClause__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizeClause__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__4"


    // $ANTLR start "rule__SizeClause__Group__4__Impl"
    // InternalQuickGUI.g:978:1: rule__SizeClause__Group__4__Impl : ( ( rule__SizeClause__HeightAssignment_4 ) ) ;
    public final void rule__SizeClause__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:982:1: ( ( ( rule__SizeClause__HeightAssignment_4 ) ) )
            // InternalQuickGUI.g:983:1: ( ( rule__SizeClause__HeightAssignment_4 ) )
            {
            // InternalQuickGUI.g:983:1: ( ( rule__SizeClause__HeightAssignment_4 ) )
            // InternalQuickGUI.g:984:2: ( rule__SizeClause__HeightAssignment_4 )
            {
             before(grammarAccess.getSizeClauseAccess().getHeightAssignment_4()); 
            // InternalQuickGUI.g:985:2: ( rule__SizeClause__HeightAssignment_4 )
            // InternalQuickGUI.g:985:3: rule__SizeClause__HeightAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__SizeClause__HeightAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getSizeClauseAccess().getHeightAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__4__Impl"


    // $ANTLR start "rule__SizeClause__Group__5"
    // InternalQuickGUI.g:993:1: rule__SizeClause__Group__5 : rule__SizeClause__Group__5__Impl ;
    public final void rule__SizeClause__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:997:1: ( rule__SizeClause__Group__5__Impl )
            // InternalQuickGUI.g:998:2: rule__SizeClause__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SizeClause__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__5"


    // $ANTLR start "rule__SizeClause__Group__5__Impl"
    // InternalQuickGUI.g:1004:1: rule__SizeClause__Group__5__Impl : ( ')' ) ;
    public final void rule__SizeClause__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1008:1: ( ( ')' ) )
            // InternalQuickGUI.g:1009:1: ( ')' )
            {
            // InternalQuickGUI.g:1009:1: ( ')' )
            // InternalQuickGUI.g:1010:2: ')'
            {
             before(grammarAccess.getSizeClauseAccess().getRightParenthesisKeyword_5()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getSizeClauseAccess().getRightParenthesisKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__Group__5__Impl"


    // $ANTLR start "rule__Label__Group__0"
    // InternalQuickGUI.g:1020:1: rule__Label__Group__0 : rule__Label__Group__0__Impl rule__Label__Group__1 ;
    public final void rule__Label__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1024:1: ( rule__Label__Group__0__Impl rule__Label__Group__1 )
            // InternalQuickGUI.g:1025:2: rule__Label__Group__0__Impl rule__Label__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Label__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Label__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__0"


    // $ANTLR start "rule__Label__Group__0__Impl"
    // InternalQuickGUI.g:1032:1: rule__Label__Group__0__Impl : ( 'label' ) ;
    public final void rule__Label__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1036:1: ( ( 'label' ) )
            // InternalQuickGUI.g:1037:1: ( 'label' )
            {
            // InternalQuickGUI.g:1037:1: ( 'label' )
            // InternalQuickGUI.g:1038:2: 'label'
            {
             before(grammarAccess.getLabelAccess().getLabelKeyword_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getLabelAccess().getLabelKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__0__Impl"


    // $ANTLR start "rule__Label__Group__1"
    // InternalQuickGUI.g:1047:1: rule__Label__Group__1 : rule__Label__Group__1__Impl ;
    public final void rule__Label__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1051:1: ( rule__Label__Group__1__Impl )
            // InternalQuickGUI.g:1052:2: rule__Label__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Label__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__1"


    // $ANTLR start "rule__Label__Group__1__Impl"
    // InternalQuickGUI.g:1058:1: rule__Label__Group__1__Impl : ( ( rule__Label__TextAssignment_1 ) ) ;
    public final void rule__Label__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1062:1: ( ( ( rule__Label__TextAssignment_1 ) ) )
            // InternalQuickGUI.g:1063:1: ( ( rule__Label__TextAssignment_1 ) )
            {
            // InternalQuickGUI.g:1063:1: ( ( rule__Label__TextAssignment_1 ) )
            // InternalQuickGUI.g:1064:2: ( rule__Label__TextAssignment_1 )
            {
             before(grammarAccess.getLabelAccess().getTextAssignment_1()); 
            // InternalQuickGUI.g:1065:2: ( rule__Label__TextAssignment_1 )
            // InternalQuickGUI.g:1065:3: rule__Label__TextAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Label__TextAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getLabelAccess().getTextAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__Group__1__Impl"


    // $ANTLR start "rule__Button__Group__0"
    // InternalQuickGUI.g:1074:1: rule__Button__Group__0 : rule__Button__Group__0__Impl rule__Button__Group__1 ;
    public final void rule__Button__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1078:1: ( rule__Button__Group__0__Impl rule__Button__Group__1 )
            // InternalQuickGUI.g:1079:2: rule__Button__Group__0__Impl rule__Button__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Button__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Button__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Button__Group__0"


    // $ANTLR start "rule__Button__Group__0__Impl"
    // InternalQuickGUI.g:1086:1: rule__Button__Group__0__Impl : ( 'button' ) ;
    public final void rule__Button__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1090:1: ( ( 'button' ) )
            // InternalQuickGUI.g:1091:1: ( 'button' )
            {
            // InternalQuickGUI.g:1091:1: ( 'button' )
            // InternalQuickGUI.g:1092:2: 'button'
            {
             before(grammarAccess.getButtonAccess().getButtonKeyword_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getButtonAccess().getButtonKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Button__Group__0__Impl"


    // $ANTLR start "rule__Button__Group__1"
    // InternalQuickGUI.g:1101:1: rule__Button__Group__1 : rule__Button__Group__1__Impl ;
    public final void rule__Button__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1105:1: ( rule__Button__Group__1__Impl )
            // InternalQuickGUI.g:1106:2: rule__Button__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Button__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Button__Group__1"


    // $ANTLR start "rule__Button__Group__1__Impl"
    // InternalQuickGUI.g:1112:1: rule__Button__Group__1__Impl : ( ( rule__Button__TextAssignment_1 ) ) ;
    public final void rule__Button__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1116:1: ( ( ( rule__Button__TextAssignment_1 ) ) )
            // InternalQuickGUI.g:1117:1: ( ( rule__Button__TextAssignment_1 ) )
            {
            // InternalQuickGUI.g:1117:1: ( ( rule__Button__TextAssignment_1 ) )
            // InternalQuickGUI.g:1118:2: ( rule__Button__TextAssignment_1 )
            {
             before(grammarAccess.getButtonAccess().getTextAssignment_1()); 
            // InternalQuickGUI.g:1119:2: ( rule__Button__TextAssignment_1 )
            // InternalQuickGUI.g:1119:3: rule__Button__TextAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Button__TextAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getButtonAccess().getTextAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Button__Group__1__Impl"


    // $ANTLR start "rule__TextField__Group__0"
    // InternalQuickGUI.g:1128:1: rule__TextField__Group__0 : rule__TextField__Group__0__Impl rule__TextField__Group__1 ;
    public final void rule__TextField__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1132:1: ( rule__TextField__Group__0__Impl rule__TextField__Group__1 )
            // InternalQuickGUI.g:1133:2: rule__TextField__Group__0__Impl rule__TextField__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__TextField__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TextField__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__Group__0"


    // $ANTLR start "rule__TextField__Group__0__Impl"
    // InternalQuickGUI.g:1140:1: rule__TextField__Group__0__Impl : ( 'textField' ) ;
    public final void rule__TextField__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1144:1: ( ( 'textField' ) )
            // InternalQuickGUI.g:1145:1: ( 'textField' )
            {
            // InternalQuickGUI.g:1145:1: ( 'textField' )
            // InternalQuickGUI.g:1146:2: 'textField'
            {
             before(grammarAccess.getTextFieldAccess().getTextFieldKeyword_0()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getTextFieldAccess().getTextFieldKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__Group__0__Impl"


    // $ANTLR start "rule__TextField__Group__1"
    // InternalQuickGUI.g:1155:1: rule__TextField__Group__1 : rule__TextField__Group__1__Impl rule__TextField__Group__2 ;
    public final void rule__TextField__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1159:1: ( rule__TextField__Group__1__Impl rule__TextField__Group__2 )
            // InternalQuickGUI.g:1160:2: rule__TextField__Group__1__Impl rule__TextField__Group__2
            {
            pushFollow(FOLLOW_11);
            rule__TextField__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TextField__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__Group__1"


    // $ANTLR start "rule__TextField__Group__1__Impl"
    // InternalQuickGUI.g:1167:1: rule__TextField__Group__1__Impl : ( ( rule__TextField__NameAssignment_1 ) ) ;
    public final void rule__TextField__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1171:1: ( ( ( rule__TextField__NameAssignment_1 ) ) )
            // InternalQuickGUI.g:1172:1: ( ( rule__TextField__NameAssignment_1 ) )
            {
            // InternalQuickGUI.g:1172:1: ( ( rule__TextField__NameAssignment_1 ) )
            // InternalQuickGUI.g:1173:2: ( rule__TextField__NameAssignment_1 )
            {
             before(grammarAccess.getTextFieldAccess().getNameAssignment_1()); 
            // InternalQuickGUI.g:1174:2: ( rule__TextField__NameAssignment_1 )
            // InternalQuickGUI.g:1174:3: rule__TextField__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__TextField__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTextFieldAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__Group__1__Impl"


    // $ANTLR start "rule__TextField__Group__2"
    // InternalQuickGUI.g:1182:1: rule__TextField__Group__2 : rule__TextField__Group__2__Impl ;
    public final void rule__TextField__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1186:1: ( rule__TextField__Group__2__Impl )
            // InternalQuickGUI.g:1187:2: rule__TextField__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TextField__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__Group__2"


    // $ANTLR start "rule__TextField__Group__2__Impl"
    // InternalQuickGUI.g:1193:1: rule__TextField__Group__2__Impl : ( ( rule__TextField__ColumnsAssignment_2 )? ) ;
    public final void rule__TextField__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1197:1: ( ( ( rule__TextField__ColumnsAssignment_2 )? ) )
            // InternalQuickGUI.g:1198:1: ( ( rule__TextField__ColumnsAssignment_2 )? )
            {
            // InternalQuickGUI.g:1198:1: ( ( rule__TextField__ColumnsAssignment_2 )? )
            // InternalQuickGUI.g:1199:2: ( rule__TextField__ColumnsAssignment_2 )?
            {
             before(grammarAccess.getTextFieldAccess().getColumnsAssignment_2()); 
            // InternalQuickGUI.g:1200:2: ( rule__TextField__ColumnsAssignment_2 )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==33) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalQuickGUI.g:1200:3: rule__TextField__ColumnsAssignment_2
                    {
                    pushFollow(FOLLOW_2);
                    rule__TextField__ColumnsAssignment_2();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTextFieldAccess().getColumnsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__Group__2__Impl"


    // $ANTLR start "rule__TextArea__Group__0"
    // InternalQuickGUI.g:1209:1: rule__TextArea__Group__0 : rule__TextArea__Group__0__Impl rule__TextArea__Group__1 ;
    public final void rule__TextArea__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1213:1: ( rule__TextArea__Group__0__Impl rule__TextArea__Group__1 )
            // InternalQuickGUI.g:1214:2: rule__TextArea__Group__0__Impl rule__TextArea__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__TextArea__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TextArea__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__0"


    // $ANTLR start "rule__TextArea__Group__0__Impl"
    // InternalQuickGUI.g:1221:1: rule__TextArea__Group__0__Impl : ( 'textArea' ) ;
    public final void rule__TextArea__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1225:1: ( ( 'textArea' ) )
            // InternalQuickGUI.g:1226:1: ( 'textArea' )
            {
            // InternalQuickGUI.g:1226:1: ( 'textArea' )
            // InternalQuickGUI.g:1227:2: 'textArea'
            {
             before(grammarAccess.getTextAreaAccess().getTextAreaKeyword_0()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getTextAreaAccess().getTextAreaKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__0__Impl"


    // $ANTLR start "rule__TextArea__Group__1"
    // InternalQuickGUI.g:1236:1: rule__TextArea__Group__1 : rule__TextArea__Group__1__Impl rule__TextArea__Group__2 ;
    public final void rule__TextArea__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1240:1: ( rule__TextArea__Group__1__Impl rule__TextArea__Group__2 )
            // InternalQuickGUI.g:1241:2: rule__TextArea__Group__1__Impl rule__TextArea__Group__2
            {
            pushFollow(FOLLOW_12);
            rule__TextArea__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TextArea__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__1"


    // $ANTLR start "rule__TextArea__Group__1__Impl"
    // InternalQuickGUI.g:1248:1: rule__TextArea__Group__1__Impl : ( ( rule__TextArea__NameAssignment_1 ) ) ;
    public final void rule__TextArea__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1252:1: ( ( ( rule__TextArea__NameAssignment_1 ) ) )
            // InternalQuickGUI.g:1253:1: ( ( rule__TextArea__NameAssignment_1 ) )
            {
            // InternalQuickGUI.g:1253:1: ( ( rule__TextArea__NameAssignment_1 ) )
            // InternalQuickGUI.g:1254:2: ( rule__TextArea__NameAssignment_1 )
            {
             before(grammarAccess.getTextAreaAccess().getNameAssignment_1()); 
            // InternalQuickGUI.g:1255:2: ( rule__TextArea__NameAssignment_1 )
            // InternalQuickGUI.g:1255:3: rule__TextArea__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__TextArea__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTextAreaAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__1__Impl"


    // $ANTLR start "rule__TextArea__Group__2"
    // InternalQuickGUI.g:1263:1: rule__TextArea__Group__2 : rule__TextArea__Group__2__Impl rule__TextArea__Group__3 ;
    public final void rule__TextArea__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1267:1: ( rule__TextArea__Group__2__Impl rule__TextArea__Group__3 )
            // InternalQuickGUI.g:1268:2: rule__TextArea__Group__2__Impl rule__TextArea__Group__3
            {
            pushFollow(FOLLOW_12);
            rule__TextArea__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TextArea__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__2"


    // $ANTLR start "rule__TextArea__Group__2__Impl"
    // InternalQuickGUI.g:1275:1: rule__TextArea__Group__2__Impl : ( ( rule__TextArea__RowsAssignment_2 )? ) ;
    public final void rule__TextArea__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1279:1: ( ( ( rule__TextArea__RowsAssignment_2 )? ) )
            // InternalQuickGUI.g:1280:1: ( ( rule__TextArea__RowsAssignment_2 )? )
            {
            // InternalQuickGUI.g:1280:1: ( ( rule__TextArea__RowsAssignment_2 )? )
            // InternalQuickGUI.g:1281:2: ( rule__TextArea__RowsAssignment_2 )?
            {
             before(grammarAccess.getTextAreaAccess().getRowsAssignment_2()); 
            // InternalQuickGUI.g:1282:2: ( rule__TextArea__RowsAssignment_2 )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==34) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalQuickGUI.g:1282:3: rule__TextArea__RowsAssignment_2
                    {
                    pushFollow(FOLLOW_2);
                    rule__TextArea__RowsAssignment_2();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTextAreaAccess().getRowsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__2__Impl"


    // $ANTLR start "rule__TextArea__Group__3"
    // InternalQuickGUI.g:1290:1: rule__TextArea__Group__3 : rule__TextArea__Group__3__Impl ;
    public final void rule__TextArea__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1294:1: ( rule__TextArea__Group__3__Impl )
            // InternalQuickGUI.g:1295:2: rule__TextArea__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TextArea__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__3"


    // $ANTLR start "rule__TextArea__Group__3__Impl"
    // InternalQuickGUI.g:1301:1: rule__TextArea__Group__3__Impl : ( ( rule__TextArea__ColsAssignment_3 )? ) ;
    public final void rule__TextArea__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1305:1: ( ( ( rule__TextArea__ColsAssignment_3 )? ) )
            // InternalQuickGUI.g:1306:1: ( ( rule__TextArea__ColsAssignment_3 )? )
            {
            // InternalQuickGUI.g:1306:1: ( ( rule__TextArea__ColsAssignment_3 )? )
            // InternalQuickGUI.g:1307:2: ( rule__TextArea__ColsAssignment_3 )?
            {
             before(grammarAccess.getTextAreaAccess().getColsAssignment_3()); 
            // InternalQuickGUI.g:1308:2: ( rule__TextArea__ColsAssignment_3 )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==35) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalQuickGUI.g:1308:3: rule__TextArea__ColsAssignment_3
                    {
                    pushFollow(FOLLOW_2);
                    rule__TextArea__ColsAssignment_3();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTextAreaAccess().getColsAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__Group__3__Impl"


    // $ANTLR start "rule__CheckBox__Group__0"
    // InternalQuickGUI.g:1317:1: rule__CheckBox__Group__0 : rule__CheckBox__Group__0__Impl rule__CheckBox__Group__1 ;
    public final void rule__CheckBox__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1321:1: ( rule__CheckBox__Group__0__Impl rule__CheckBox__Group__1 )
            // InternalQuickGUI.g:1322:2: rule__CheckBox__Group__0__Impl rule__CheckBox__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__CheckBox__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CheckBox__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CheckBox__Group__0"


    // $ANTLR start "rule__CheckBox__Group__0__Impl"
    // InternalQuickGUI.g:1329:1: rule__CheckBox__Group__0__Impl : ( 'checkBox' ) ;
    public final void rule__CheckBox__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1333:1: ( ( 'checkBox' ) )
            // InternalQuickGUI.g:1334:1: ( 'checkBox' )
            {
            // InternalQuickGUI.g:1334:1: ( 'checkBox' )
            // InternalQuickGUI.g:1335:2: 'checkBox'
            {
             before(grammarAccess.getCheckBoxAccess().getCheckBoxKeyword_0()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getCheckBoxAccess().getCheckBoxKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CheckBox__Group__0__Impl"


    // $ANTLR start "rule__CheckBox__Group__1"
    // InternalQuickGUI.g:1344:1: rule__CheckBox__Group__1 : rule__CheckBox__Group__1__Impl ;
    public final void rule__CheckBox__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1348:1: ( rule__CheckBox__Group__1__Impl )
            // InternalQuickGUI.g:1349:2: rule__CheckBox__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CheckBox__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CheckBox__Group__1"


    // $ANTLR start "rule__CheckBox__Group__1__Impl"
    // InternalQuickGUI.g:1355:1: rule__CheckBox__Group__1__Impl : ( ( rule__CheckBox__TextAssignment_1 ) ) ;
    public final void rule__CheckBox__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1359:1: ( ( ( rule__CheckBox__TextAssignment_1 ) ) )
            // InternalQuickGUI.g:1360:1: ( ( rule__CheckBox__TextAssignment_1 ) )
            {
            // InternalQuickGUI.g:1360:1: ( ( rule__CheckBox__TextAssignment_1 ) )
            // InternalQuickGUI.g:1361:2: ( rule__CheckBox__TextAssignment_1 )
            {
             before(grammarAccess.getCheckBoxAccess().getTextAssignment_1()); 
            // InternalQuickGUI.g:1362:2: ( rule__CheckBox__TextAssignment_1 )
            // InternalQuickGUI.g:1362:3: rule__CheckBox__TextAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CheckBox__TextAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCheckBoxAccess().getTextAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CheckBox__Group__1__Impl"


    // $ANTLR start "rule__ComboBox__Group__0"
    // InternalQuickGUI.g:1371:1: rule__ComboBox__Group__0 : rule__ComboBox__Group__0__Impl rule__ComboBox__Group__1 ;
    public final void rule__ComboBox__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1375:1: ( rule__ComboBox__Group__0__Impl rule__ComboBox__Group__1 )
            // InternalQuickGUI.g:1376:2: rule__ComboBox__Group__0__Impl rule__ComboBox__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__ComboBox__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ComboBox__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__Group__0"


    // $ANTLR start "rule__ComboBox__Group__0__Impl"
    // InternalQuickGUI.g:1383:1: rule__ComboBox__Group__0__Impl : ( 'comboBox' ) ;
    public final void rule__ComboBox__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1387:1: ( ( 'comboBox' ) )
            // InternalQuickGUI.g:1388:1: ( 'comboBox' )
            {
            // InternalQuickGUI.g:1388:1: ( 'comboBox' )
            // InternalQuickGUI.g:1389:2: 'comboBox'
            {
             before(grammarAccess.getComboBoxAccess().getComboBoxKeyword_0()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getComboBoxAccess().getComboBoxKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__Group__0__Impl"


    // $ANTLR start "rule__ComboBox__Group__1"
    // InternalQuickGUI.g:1398:1: rule__ComboBox__Group__1 : rule__ComboBox__Group__1__Impl rule__ComboBox__Group__2 ;
    public final void rule__ComboBox__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1402:1: ( rule__ComboBox__Group__1__Impl rule__ComboBox__Group__2 )
            // InternalQuickGUI.g:1403:2: rule__ComboBox__Group__1__Impl rule__ComboBox__Group__2
            {
            pushFollow(FOLLOW_13);
            rule__ComboBox__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ComboBox__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__Group__1"


    // $ANTLR start "rule__ComboBox__Group__1__Impl"
    // InternalQuickGUI.g:1410:1: rule__ComboBox__Group__1__Impl : ( ( rule__ComboBox__NameAssignment_1 ) ) ;
    public final void rule__ComboBox__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1414:1: ( ( ( rule__ComboBox__NameAssignment_1 ) ) )
            // InternalQuickGUI.g:1415:1: ( ( rule__ComboBox__NameAssignment_1 ) )
            {
            // InternalQuickGUI.g:1415:1: ( ( rule__ComboBox__NameAssignment_1 ) )
            // InternalQuickGUI.g:1416:2: ( rule__ComboBox__NameAssignment_1 )
            {
             before(grammarAccess.getComboBoxAccess().getNameAssignment_1()); 
            // InternalQuickGUI.g:1417:2: ( rule__ComboBox__NameAssignment_1 )
            // InternalQuickGUI.g:1417:3: rule__ComboBox__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ComboBox__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getComboBoxAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__Group__1__Impl"


    // $ANTLR start "rule__ComboBox__Group__2"
    // InternalQuickGUI.g:1425:1: rule__ComboBox__Group__2 : rule__ComboBox__Group__2__Impl ;
    public final void rule__ComboBox__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1429:1: ( rule__ComboBox__Group__2__Impl )
            // InternalQuickGUI.g:1430:2: rule__ComboBox__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ComboBox__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__Group__2"


    // $ANTLR start "rule__ComboBox__Group__2__Impl"
    // InternalQuickGUI.g:1436:1: rule__ComboBox__Group__2__Impl : ( ( rule__ComboBox__ItemsAssignment_2 ) ) ;
    public final void rule__ComboBox__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1440:1: ( ( ( rule__ComboBox__ItemsAssignment_2 ) ) )
            // InternalQuickGUI.g:1441:1: ( ( rule__ComboBox__ItemsAssignment_2 ) )
            {
            // InternalQuickGUI.g:1441:1: ( ( rule__ComboBox__ItemsAssignment_2 ) )
            // InternalQuickGUI.g:1442:2: ( rule__ComboBox__ItemsAssignment_2 )
            {
             before(grammarAccess.getComboBoxAccess().getItemsAssignment_2()); 
            // InternalQuickGUI.g:1443:2: ( rule__ComboBox__ItemsAssignment_2 )
            // InternalQuickGUI.g:1443:3: rule__ComboBox__ItemsAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ComboBox__ItemsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getComboBoxAccess().getItemsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__Group__2__Impl"


    // $ANTLR start "rule__Slider__Group__0"
    // InternalQuickGUI.g:1452:1: rule__Slider__Group__0 : rule__Slider__Group__0__Impl rule__Slider__Group__1 ;
    public final void rule__Slider__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1456:1: ( rule__Slider__Group__0__Impl rule__Slider__Group__1 )
            // InternalQuickGUI.g:1457:2: rule__Slider__Group__0__Impl rule__Slider__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Slider__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Slider__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__0"


    // $ANTLR start "rule__Slider__Group__0__Impl"
    // InternalQuickGUI.g:1464:1: rule__Slider__Group__0__Impl : ( 'slider' ) ;
    public final void rule__Slider__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1468:1: ( ( 'slider' ) )
            // InternalQuickGUI.g:1469:1: ( 'slider' )
            {
            // InternalQuickGUI.g:1469:1: ( 'slider' )
            // InternalQuickGUI.g:1470:2: 'slider'
            {
             before(grammarAccess.getSliderAccess().getSliderKeyword_0()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getSliderAccess().getSliderKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__0__Impl"


    // $ANTLR start "rule__Slider__Group__1"
    // InternalQuickGUI.g:1479:1: rule__Slider__Group__1 : rule__Slider__Group__1__Impl rule__Slider__Group__2 ;
    public final void rule__Slider__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1483:1: ( rule__Slider__Group__1__Impl rule__Slider__Group__2 )
            // InternalQuickGUI.g:1484:2: rule__Slider__Group__1__Impl rule__Slider__Group__2
            {
            pushFollow(FOLLOW_14);
            rule__Slider__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Slider__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__1"


    // $ANTLR start "rule__Slider__Group__1__Impl"
    // InternalQuickGUI.g:1491:1: rule__Slider__Group__1__Impl : ( ( rule__Slider__NameAssignment_1 ) ) ;
    public final void rule__Slider__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1495:1: ( ( ( rule__Slider__NameAssignment_1 ) ) )
            // InternalQuickGUI.g:1496:1: ( ( rule__Slider__NameAssignment_1 ) )
            {
            // InternalQuickGUI.g:1496:1: ( ( rule__Slider__NameAssignment_1 ) )
            // InternalQuickGUI.g:1497:2: ( rule__Slider__NameAssignment_1 )
            {
             before(grammarAccess.getSliderAccess().getNameAssignment_1()); 
            // InternalQuickGUI.g:1498:2: ( rule__Slider__NameAssignment_1 )
            // InternalQuickGUI.g:1498:3: rule__Slider__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Slider__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSliderAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__1__Impl"


    // $ANTLR start "rule__Slider__Group__2"
    // InternalQuickGUI.g:1506:1: rule__Slider__Group__2 : rule__Slider__Group__2__Impl rule__Slider__Group__3 ;
    public final void rule__Slider__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1510:1: ( rule__Slider__Group__2__Impl rule__Slider__Group__3 )
            // InternalQuickGUI.g:1511:2: rule__Slider__Group__2__Impl rule__Slider__Group__3
            {
            pushFollow(FOLLOW_15);
            rule__Slider__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Slider__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__2"


    // $ANTLR start "rule__Slider__Group__2__Impl"
    // InternalQuickGUI.g:1518:1: rule__Slider__Group__2__Impl : ( ( rule__Slider__RangeAssignment_2 ) ) ;
    public final void rule__Slider__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1522:1: ( ( ( rule__Slider__RangeAssignment_2 ) ) )
            // InternalQuickGUI.g:1523:1: ( ( rule__Slider__RangeAssignment_2 ) )
            {
            // InternalQuickGUI.g:1523:1: ( ( rule__Slider__RangeAssignment_2 ) )
            // InternalQuickGUI.g:1524:2: ( rule__Slider__RangeAssignment_2 )
            {
             before(grammarAccess.getSliderAccess().getRangeAssignment_2()); 
            // InternalQuickGUI.g:1525:2: ( rule__Slider__RangeAssignment_2 )
            // InternalQuickGUI.g:1525:3: rule__Slider__RangeAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Slider__RangeAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getSliderAccess().getRangeAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__2__Impl"


    // $ANTLR start "rule__Slider__Group__3"
    // InternalQuickGUI.g:1533:1: rule__Slider__Group__3 : rule__Slider__Group__3__Impl ;
    public final void rule__Slider__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1537:1: ( rule__Slider__Group__3__Impl )
            // InternalQuickGUI.g:1538:2: rule__Slider__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Slider__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__3"


    // $ANTLR start "rule__Slider__Group__3__Impl"
    // InternalQuickGUI.g:1544:1: rule__Slider__Group__3__Impl : ( ( rule__Slider__ValueAssignment_3 ) ) ;
    public final void rule__Slider__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1548:1: ( ( ( rule__Slider__ValueAssignment_3 ) ) )
            // InternalQuickGUI.g:1549:1: ( ( rule__Slider__ValueAssignment_3 ) )
            {
            // InternalQuickGUI.g:1549:1: ( ( rule__Slider__ValueAssignment_3 ) )
            // InternalQuickGUI.g:1550:2: ( rule__Slider__ValueAssignment_3 )
            {
             before(grammarAccess.getSliderAccess().getValueAssignment_3()); 
            // InternalQuickGUI.g:1551:2: ( rule__Slider__ValueAssignment_3 )
            // InternalQuickGUI.g:1551:3: rule__Slider__ValueAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Slider__ValueAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getSliderAccess().getValueAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__Group__3__Impl"


    // $ANTLR start "rule__Separator__Group__0"
    // InternalQuickGUI.g:1560:1: rule__Separator__Group__0 : rule__Separator__Group__0__Impl rule__Separator__Group__1 ;
    public final void rule__Separator__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1564:1: ( rule__Separator__Group__0__Impl rule__Separator__Group__1 )
            // InternalQuickGUI.g:1565:2: rule__Separator__Group__0__Impl rule__Separator__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__Separator__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Separator__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Separator__Group__0"


    // $ANTLR start "rule__Separator__Group__0__Impl"
    // InternalQuickGUI.g:1572:1: rule__Separator__Group__0__Impl : ( () ) ;
    public final void rule__Separator__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1576:1: ( ( () ) )
            // InternalQuickGUI.g:1577:1: ( () )
            {
            // InternalQuickGUI.g:1577:1: ( () )
            // InternalQuickGUI.g:1578:2: ()
            {
             before(grammarAccess.getSeparatorAccess().getSeparatorAction_0()); 
            // InternalQuickGUI.g:1579:2: ()
            // InternalQuickGUI.g:1579:3: 
            {
            }

             after(grammarAccess.getSeparatorAccess().getSeparatorAction_0()); 

            }


            }

        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Separator__Group__0__Impl"


    // $ANTLR start "rule__Separator__Group__1"
    // InternalQuickGUI.g:1587:1: rule__Separator__Group__1 : rule__Separator__Group__1__Impl ;
    public final void rule__Separator__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1591:1: ( rule__Separator__Group__1__Impl )
            // InternalQuickGUI.g:1592:2: rule__Separator__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Separator__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Separator__Group__1"


    // $ANTLR start "rule__Separator__Group__1__Impl"
    // InternalQuickGUI.g:1598:1: rule__Separator__Group__1__Impl : ( 'separator' ) ;
    public final void rule__Separator__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1602:1: ( ( 'separator' ) )
            // InternalQuickGUI.g:1603:1: ( 'separator' )
            {
            // InternalQuickGUI.g:1603:1: ( 'separator' )
            // InternalQuickGUI.g:1604:2: 'separator'
            {
             before(grammarAccess.getSeparatorAccess().getSeparatorKeyword_1()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getSeparatorAccess().getSeparatorKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Separator__Group__1__Impl"


    // $ANTLR start "rule__Panel__Group__0"
    // InternalQuickGUI.g:1614:1: rule__Panel__Group__0 : rule__Panel__Group__0__Impl rule__Panel__Group__1 ;
    public final void rule__Panel__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1618:1: ( rule__Panel__Group__0__Impl rule__Panel__Group__1 )
            // InternalQuickGUI.g:1619:2: rule__Panel__Group__0__Impl rule__Panel__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Panel__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Panel__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__0"


    // $ANTLR start "rule__Panel__Group__0__Impl"
    // InternalQuickGUI.g:1626:1: rule__Panel__Group__0__Impl : ( 'panel' ) ;
    public final void rule__Panel__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1630:1: ( ( 'panel' ) )
            // InternalQuickGUI.g:1631:1: ( 'panel' )
            {
            // InternalQuickGUI.g:1631:1: ( 'panel' )
            // InternalQuickGUI.g:1632:2: 'panel'
            {
             before(grammarAccess.getPanelAccess().getPanelKeyword_0()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getPanelAccess().getPanelKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__0__Impl"


    // $ANTLR start "rule__Panel__Group__1"
    // InternalQuickGUI.g:1641:1: rule__Panel__Group__1 : rule__Panel__Group__1__Impl rule__Panel__Group__2 ;
    public final void rule__Panel__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1645:1: ( rule__Panel__Group__1__Impl rule__Panel__Group__2 )
            // InternalQuickGUI.g:1646:2: rule__Panel__Group__1__Impl rule__Panel__Group__2
            {
            pushFollow(FOLLOW_17);
            rule__Panel__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Panel__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__1"


    // $ANTLR start "rule__Panel__Group__1__Impl"
    // InternalQuickGUI.g:1653:1: rule__Panel__Group__1__Impl : ( ( rule__Panel__TitleAssignment_1 ) ) ;
    public final void rule__Panel__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1657:1: ( ( ( rule__Panel__TitleAssignment_1 ) ) )
            // InternalQuickGUI.g:1658:1: ( ( rule__Panel__TitleAssignment_1 ) )
            {
            // InternalQuickGUI.g:1658:1: ( ( rule__Panel__TitleAssignment_1 ) )
            // InternalQuickGUI.g:1659:2: ( rule__Panel__TitleAssignment_1 )
            {
             before(grammarAccess.getPanelAccess().getTitleAssignment_1()); 
            // InternalQuickGUI.g:1660:2: ( rule__Panel__TitleAssignment_1 )
            // InternalQuickGUI.g:1660:3: rule__Panel__TitleAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Panel__TitleAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getPanelAccess().getTitleAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__1__Impl"


    // $ANTLR start "rule__Panel__Group__2"
    // InternalQuickGUI.g:1668:1: rule__Panel__Group__2 : rule__Panel__Group__2__Impl rule__Panel__Group__3 ;
    public final void rule__Panel__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1672:1: ( rule__Panel__Group__2__Impl rule__Panel__Group__3 )
            // InternalQuickGUI.g:1673:2: rule__Panel__Group__2__Impl rule__Panel__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Panel__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Panel__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__2"


    // $ANTLR start "rule__Panel__Group__2__Impl"
    // InternalQuickGUI.g:1680:1: rule__Panel__Group__2__Impl : ( '{' ) ;
    public final void rule__Panel__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1684:1: ( ( '{' ) )
            // InternalQuickGUI.g:1685:1: ( '{' )
            {
            // InternalQuickGUI.g:1685:1: ( '{' )
            // InternalQuickGUI.g:1686:2: '{'
            {
             before(grammarAccess.getPanelAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getPanelAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__2__Impl"


    // $ANTLR start "rule__Panel__Group__3"
    // InternalQuickGUI.g:1695:1: rule__Panel__Group__3 : rule__Panel__Group__3__Impl rule__Panel__Group__4 ;
    public final void rule__Panel__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1699:1: ( rule__Panel__Group__3__Impl rule__Panel__Group__4 )
            // InternalQuickGUI.g:1700:2: rule__Panel__Group__3__Impl rule__Panel__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__Panel__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Panel__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__3"


    // $ANTLR start "rule__Panel__Group__3__Impl"
    // InternalQuickGUI.g:1707:1: rule__Panel__Group__3__Impl : ( ( rule__Panel__ElementsAssignment_3 )* ) ;
    public final void rule__Panel__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1711:1: ( ( ( rule__Panel__ElementsAssignment_3 )* ) )
            // InternalQuickGUI.g:1712:1: ( ( rule__Panel__ElementsAssignment_3 )* )
            {
            // InternalQuickGUI.g:1712:1: ( ( rule__Panel__ElementsAssignment_3 )* )
            // InternalQuickGUI.g:1713:2: ( rule__Panel__ElementsAssignment_3 )*
            {
             before(grammarAccess.getPanelAccess().getElementsAssignment_3()); 
            // InternalQuickGUI.g:1714:2: ( rule__Panel__ElementsAssignment_3 )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( ((LA7_0>=18 && LA7_0<=27)) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalQuickGUI.g:1714:3: rule__Panel__ElementsAssignment_3
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__Panel__ElementsAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

             after(grammarAccess.getPanelAccess().getElementsAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__3__Impl"


    // $ANTLR start "rule__Panel__Group__4"
    // InternalQuickGUI.g:1722:1: rule__Panel__Group__4 : rule__Panel__Group__4__Impl ;
    public final void rule__Panel__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1726:1: ( rule__Panel__Group__4__Impl )
            // InternalQuickGUI.g:1727:2: rule__Panel__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Panel__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__4"


    // $ANTLR start "rule__Panel__Group__4__Impl"
    // InternalQuickGUI.g:1733:1: rule__Panel__Group__4__Impl : ( '}' ) ;
    public final void rule__Panel__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1737:1: ( ( '}' ) )
            // InternalQuickGUI.g:1738:1: ( '}' )
            {
            // InternalQuickGUI.g:1738:1: ( '}' )
            // InternalQuickGUI.g:1739:2: '}'
            {
             before(grammarAccess.getPanelAccess().getRightCurlyBracketKeyword_4()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getPanelAccess().getRightCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__Group__4__Impl"


    // $ANTLR start "rule__WhenRule__Group__0"
    // InternalQuickGUI.g:1749:1: rule__WhenRule__Group__0 : rule__WhenRule__Group__0__Impl rule__WhenRule__Group__1 ;
    public final void rule__WhenRule__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1753:1: ( rule__WhenRule__Group__0__Impl rule__WhenRule__Group__1 )
            // InternalQuickGUI.g:1754:2: rule__WhenRule__Group__0__Impl rule__WhenRule__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__WhenRule__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__0"


    // $ANTLR start "rule__WhenRule__Group__0__Impl"
    // InternalQuickGUI.g:1761:1: rule__WhenRule__Group__0__Impl : ( 'when' ) ;
    public final void rule__WhenRule__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1765:1: ( ( 'when' ) )
            // InternalQuickGUI.g:1766:1: ( 'when' )
            {
            // InternalQuickGUI.g:1766:1: ( 'when' )
            // InternalQuickGUI.g:1767:2: 'when'
            {
             before(grammarAccess.getWhenRuleAccess().getWhenKeyword_0()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getWhenRuleAccess().getWhenKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__0__Impl"


    // $ANTLR start "rule__WhenRule__Group__1"
    // InternalQuickGUI.g:1776:1: rule__WhenRule__Group__1 : rule__WhenRule__Group__1__Impl rule__WhenRule__Group__2 ;
    public final void rule__WhenRule__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1780:1: ( rule__WhenRule__Group__1__Impl rule__WhenRule__Group__2 )
            // InternalQuickGUI.g:1781:2: rule__WhenRule__Group__1__Impl rule__WhenRule__Group__2
            {
            pushFollow(FOLLOW_18);
            rule__WhenRule__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__1"


    // $ANTLR start "rule__WhenRule__Group__1__Impl"
    // InternalQuickGUI.g:1788:1: rule__WhenRule__Group__1__Impl : ( ( rule__WhenRule__TargetAssignment_1 ) ) ;
    public final void rule__WhenRule__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1792:1: ( ( ( rule__WhenRule__TargetAssignment_1 ) ) )
            // InternalQuickGUI.g:1793:1: ( ( rule__WhenRule__TargetAssignment_1 ) )
            {
            // InternalQuickGUI.g:1793:1: ( ( rule__WhenRule__TargetAssignment_1 ) )
            // InternalQuickGUI.g:1794:2: ( rule__WhenRule__TargetAssignment_1 )
            {
             before(grammarAccess.getWhenRuleAccess().getTargetAssignment_1()); 
            // InternalQuickGUI.g:1795:2: ( rule__WhenRule__TargetAssignment_1 )
            // InternalQuickGUI.g:1795:3: rule__WhenRule__TargetAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__WhenRule__TargetAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getWhenRuleAccess().getTargetAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__1__Impl"


    // $ANTLR start "rule__WhenRule__Group__2"
    // InternalQuickGUI.g:1803:1: rule__WhenRule__Group__2 : rule__WhenRule__Group__2__Impl rule__WhenRule__Group__3 ;
    public final void rule__WhenRule__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1807:1: ( rule__WhenRule__Group__2__Impl rule__WhenRule__Group__3 )
            // InternalQuickGUI.g:1808:2: rule__WhenRule__Group__2__Impl rule__WhenRule__Group__3
            {
            pushFollow(FOLLOW_17);
            rule__WhenRule__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__2"


    // $ANTLR start "rule__WhenRule__Group__2__Impl"
    // InternalQuickGUI.g:1815:1: rule__WhenRule__Group__2__Impl : ( 'changes' ) ;
    public final void rule__WhenRule__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1819:1: ( ( 'changes' ) )
            // InternalQuickGUI.g:1820:1: ( 'changes' )
            {
            // InternalQuickGUI.g:1820:1: ( 'changes' )
            // InternalQuickGUI.g:1821:2: 'changes'
            {
             before(grammarAccess.getWhenRuleAccess().getChangesKeyword_2()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getWhenRuleAccess().getChangesKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__2__Impl"


    // $ANTLR start "rule__WhenRule__Group__3"
    // InternalQuickGUI.g:1830:1: rule__WhenRule__Group__3 : rule__WhenRule__Group__3__Impl rule__WhenRule__Group__4 ;
    public final void rule__WhenRule__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1834:1: ( rule__WhenRule__Group__3__Impl rule__WhenRule__Group__4 )
            // InternalQuickGUI.g:1835:2: rule__WhenRule__Group__3__Impl rule__WhenRule__Group__4
            {
            pushFollow(FOLLOW_19);
            rule__WhenRule__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__3"


    // $ANTLR start "rule__WhenRule__Group__3__Impl"
    // InternalQuickGUI.g:1842:1: rule__WhenRule__Group__3__Impl : ( '{' ) ;
    public final void rule__WhenRule__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1846:1: ( ( '{' ) )
            // InternalQuickGUI.g:1847:1: ( '{' )
            {
            // InternalQuickGUI.g:1847:1: ( '{' )
            // InternalQuickGUI.g:1848:2: '{'
            {
             before(grammarAccess.getWhenRuleAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getWhenRuleAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__3__Impl"


    // $ANTLR start "rule__WhenRule__Group__4"
    // InternalQuickGUI.g:1857:1: rule__WhenRule__Group__4 : rule__WhenRule__Group__4__Impl rule__WhenRule__Group__5 ;
    public final void rule__WhenRule__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1861:1: ( rule__WhenRule__Group__4__Impl rule__WhenRule__Group__5 )
            // InternalQuickGUI.g:1862:2: rule__WhenRule__Group__4__Impl rule__WhenRule__Group__5
            {
            pushFollow(FOLLOW_20);
            rule__WhenRule__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__4"


    // $ANTLR start "rule__WhenRule__Group__4__Impl"
    // InternalQuickGUI.g:1869:1: rule__WhenRule__Group__4__Impl : ( ( rule__WhenRule__ClassifyAssignment_4 ) ) ;
    public final void rule__WhenRule__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1873:1: ( ( ( rule__WhenRule__ClassifyAssignment_4 ) ) )
            // InternalQuickGUI.g:1874:1: ( ( rule__WhenRule__ClassifyAssignment_4 ) )
            {
            // InternalQuickGUI.g:1874:1: ( ( rule__WhenRule__ClassifyAssignment_4 ) )
            // InternalQuickGUI.g:1875:2: ( rule__WhenRule__ClassifyAssignment_4 )
            {
             before(grammarAccess.getWhenRuleAccess().getClassifyAssignment_4()); 
            // InternalQuickGUI.g:1876:2: ( rule__WhenRule__ClassifyAssignment_4 )
            // InternalQuickGUI.g:1876:3: rule__WhenRule__ClassifyAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__WhenRule__ClassifyAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getWhenRuleAccess().getClassifyAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__4__Impl"


    // $ANTLR start "rule__WhenRule__Group__5"
    // InternalQuickGUI.g:1884:1: rule__WhenRule__Group__5 : rule__WhenRule__Group__5__Impl rule__WhenRule__Group__6 ;
    public final void rule__WhenRule__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1888:1: ( rule__WhenRule__Group__5__Impl rule__WhenRule__Group__6 )
            // InternalQuickGUI.g:1889:2: rule__WhenRule__Group__5__Impl rule__WhenRule__Group__6
            {
            pushFollow(FOLLOW_20);
            rule__WhenRule__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__5"


    // $ANTLR start "rule__WhenRule__Group__5__Impl"
    // InternalQuickGUI.g:1896:1: rule__WhenRule__Group__5__Impl : ( ( rule__WhenRule__OnBlocksAssignment_5 )* ) ;
    public final void rule__WhenRule__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1900:1: ( ( ( rule__WhenRule__OnBlocksAssignment_5 )* ) )
            // InternalQuickGUI.g:1901:1: ( ( rule__WhenRule__OnBlocksAssignment_5 )* )
            {
            // InternalQuickGUI.g:1901:1: ( ( rule__WhenRule__OnBlocksAssignment_5 )* )
            // InternalQuickGUI.g:1902:2: ( rule__WhenRule__OnBlocksAssignment_5 )*
            {
             before(grammarAccess.getWhenRuleAccess().getOnBlocksAssignment_5()); 
            // InternalQuickGUI.g:1903:2: ( rule__WhenRule__OnBlocksAssignment_5 )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==31) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalQuickGUI.g:1903:3: rule__WhenRule__OnBlocksAssignment_5
            	    {
            	    pushFollow(FOLLOW_21);
            	    rule__WhenRule__OnBlocksAssignment_5();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

             after(grammarAccess.getWhenRuleAccess().getOnBlocksAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__5__Impl"


    // $ANTLR start "rule__WhenRule__Group__6"
    // InternalQuickGUI.g:1911:1: rule__WhenRule__Group__6 : rule__WhenRule__Group__6__Impl ;
    public final void rule__WhenRule__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1915:1: ( rule__WhenRule__Group__6__Impl )
            // InternalQuickGUI.g:1916:2: rule__WhenRule__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__WhenRule__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__6"


    // $ANTLR start "rule__WhenRule__Group__6__Impl"
    // InternalQuickGUI.g:1922:1: rule__WhenRule__Group__6__Impl : ( '}' ) ;
    public final void rule__WhenRule__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1926:1: ( ( '}' ) )
            // InternalQuickGUI.g:1927:1: ( '}' )
            {
            // InternalQuickGUI.g:1927:1: ( '}' )
            // InternalQuickGUI.g:1928:2: '}'
            {
             before(grammarAccess.getWhenRuleAccess().getRightCurlyBracketKeyword_6()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getWhenRuleAccess().getRightCurlyBracketKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__Group__6__Impl"


    // $ANTLR start "rule__ClassifyBlock__Group__0"
    // InternalQuickGUI.g:1938:1: rule__ClassifyBlock__Group__0 : rule__ClassifyBlock__Group__0__Impl rule__ClassifyBlock__Group__1 ;
    public final void rule__ClassifyBlock__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1942:1: ( rule__ClassifyBlock__Group__0__Impl rule__ClassifyBlock__Group__1 )
            // InternalQuickGUI.g:1943:2: rule__ClassifyBlock__Group__0__Impl rule__ClassifyBlock__Group__1
            {
            pushFollow(FOLLOW_17);
            rule__ClassifyBlock__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassifyBlock__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__0"


    // $ANTLR start "rule__ClassifyBlock__Group__0__Impl"
    // InternalQuickGUI.g:1950:1: rule__ClassifyBlock__Group__0__Impl : ( 'classify' ) ;
    public final void rule__ClassifyBlock__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1954:1: ( ( 'classify' ) )
            // InternalQuickGUI.g:1955:1: ( 'classify' )
            {
            // InternalQuickGUI.g:1955:1: ( 'classify' )
            // InternalQuickGUI.g:1956:2: 'classify'
            {
             before(grammarAccess.getClassifyBlockAccess().getClassifyKeyword_0()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getClassifyBlockAccess().getClassifyKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__0__Impl"


    // $ANTLR start "rule__ClassifyBlock__Group__1"
    // InternalQuickGUI.g:1965:1: rule__ClassifyBlock__Group__1 : rule__ClassifyBlock__Group__1__Impl rule__ClassifyBlock__Group__2 ;
    public final void rule__ClassifyBlock__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1969:1: ( rule__ClassifyBlock__Group__1__Impl rule__ClassifyBlock__Group__2 )
            // InternalQuickGUI.g:1970:2: rule__ClassifyBlock__Group__1__Impl rule__ClassifyBlock__Group__2
            {
            pushFollow(FOLLOW_14);
            rule__ClassifyBlock__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassifyBlock__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__1"


    // $ANTLR start "rule__ClassifyBlock__Group__1__Impl"
    // InternalQuickGUI.g:1977:1: rule__ClassifyBlock__Group__1__Impl : ( '{' ) ;
    public final void rule__ClassifyBlock__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1981:1: ( ( '{' ) )
            // InternalQuickGUI.g:1982:1: ( '{' )
            {
            // InternalQuickGUI.g:1982:1: ( '{' )
            // InternalQuickGUI.g:1983:2: '{'
            {
             before(grammarAccess.getClassifyBlockAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getClassifyBlockAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__1__Impl"


    // $ANTLR start "rule__ClassifyBlock__Group__2"
    // InternalQuickGUI.g:1992:1: rule__ClassifyBlock__Group__2 : rule__ClassifyBlock__Group__2__Impl rule__ClassifyBlock__Group__3 ;
    public final void rule__ClassifyBlock__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:1996:1: ( rule__ClassifyBlock__Group__2__Impl rule__ClassifyBlock__Group__3 )
            // InternalQuickGUI.g:1997:2: rule__ClassifyBlock__Group__2__Impl rule__ClassifyBlock__Group__3
            {
            pushFollow(FOLLOW_22);
            rule__ClassifyBlock__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassifyBlock__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__2"


    // $ANTLR start "rule__ClassifyBlock__Group__2__Impl"
    // InternalQuickGUI.g:2004:1: rule__ClassifyBlock__Group__2__Impl : ( ( ( rule__ClassifyBlock__EntriesAssignment_2 ) ) ( ( rule__ClassifyBlock__EntriesAssignment_2 )* ) ) ;
    public final void rule__ClassifyBlock__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2008:1: ( ( ( ( rule__ClassifyBlock__EntriesAssignment_2 ) ) ( ( rule__ClassifyBlock__EntriesAssignment_2 )* ) ) )
            // InternalQuickGUI.g:2009:1: ( ( ( rule__ClassifyBlock__EntriesAssignment_2 ) ) ( ( rule__ClassifyBlock__EntriesAssignment_2 )* ) )
            {
            // InternalQuickGUI.g:2009:1: ( ( ( rule__ClassifyBlock__EntriesAssignment_2 ) ) ( ( rule__ClassifyBlock__EntriesAssignment_2 )* ) )
            // InternalQuickGUI.g:2010:2: ( ( rule__ClassifyBlock__EntriesAssignment_2 ) ) ( ( rule__ClassifyBlock__EntriesAssignment_2 )* )
            {
            // InternalQuickGUI.g:2010:2: ( ( rule__ClassifyBlock__EntriesAssignment_2 ) )
            // InternalQuickGUI.g:2011:3: ( rule__ClassifyBlock__EntriesAssignment_2 )
            {
             before(grammarAccess.getClassifyBlockAccess().getEntriesAssignment_2()); 
            // InternalQuickGUI.g:2012:3: ( rule__ClassifyBlock__EntriesAssignment_2 )
            // InternalQuickGUI.g:2012:4: rule__ClassifyBlock__EntriesAssignment_2
            {
            pushFollow(FOLLOW_23);
            rule__ClassifyBlock__EntriesAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getClassifyBlockAccess().getEntriesAssignment_2()); 

            }

            // InternalQuickGUI.g:2015:2: ( ( rule__ClassifyBlock__EntriesAssignment_2 )* )
            // InternalQuickGUI.g:2016:3: ( rule__ClassifyBlock__EntriesAssignment_2 )*
            {
             before(grammarAccess.getClassifyBlockAccess().getEntriesAssignment_2()); 
            // InternalQuickGUI.g:2017:3: ( rule__ClassifyBlock__EntriesAssignment_2 )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==37) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalQuickGUI.g:2017:4: rule__ClassifyBlock__EntriesAssignment_2
            	    {
            	    pushFollow(FOLLOW_23);
            	    rule__ClassifyBlock__EntriesAssignment_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

             after(grammarAccess.getClassifyBlockAccess().getEntriesAssignment_2()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__2__Impl"


    // $ANTLR start "rule__ClassifyBlock__Group__3"
    // InternalQuickGUI.g:2026:1: rule__ClassifyBlock__Group__3 : rule__ClassifyBlock__Group__3__Impl ;
    public final void rule__ClassifyBlock__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2030:1: ( rule__ClassifyBlock__Group__3__Impl )
            // InternalQuickGUI.g:2031:2: rule__ClassifyBlock__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassifyBlock__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__3"


    // $ANTLR start "rule__ClassifyBlock__Group__3__Impl"
    // InternalQuickGUI.g:2037:1: rule__ClassifyBlock__Group__3__Impl : ( '}' ) ;
    public final void rule__ClassifyBlock__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2041:1: ( ( '}' ) )
            // InternalQuickGUI.g:2042:1: ( '}' )
            {
            // InternalQuickGUI.g:2042:1: ( '}' )
            // InternalQuickGUI.g:2043:2: '}'
            {
             before(grammarAccess.getClassifyBlockAccess().getRightCurlyBracketKeyword_3()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getClassifyBlockAccess().getRightCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__Group__3__Impl"


    // $ANTLR start "rule__ClassifyEntry__Group__0"
    // InternalQuickGUI.g:2053:1: rule__ClassifyEntry__Group__0 : rule__ClassifyEntry__Group__0__Impl rule__ClassifyEntry__Group__1 ;
    public final void rule__ClassifyEntry__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2057:1: ( rule__ClassifyEntry__Group__0__Impl rule__ClassifyEntry__Group__1 )
            // InternalQuickGUI.g:2058:2: rule__ClassifyEntry__Group__0__Impl rule__ClassifyEntry__Group__1
            {
            pushFollow(FOLLOW_24);
            rule__ClassifyEntry__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassifyEntry__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__Group__0"


    // $ANTLR start "rule__ClassifyEntry__Group__0__Impl"
    // InternalQuickGUI.g:2065:1: rule__ClassifyEntry__Group__0__Impl : ( ( rule__ClassifyEntry__RangeAssignment_0 ) ) ;
    public final void rule__ClassifyEntry__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2069:1: ( ( ( rule__ClassifyEntry__RangeAssignment_0 ) ) )
            // InternalQuickGUI.g:2070:1: ( ( rule__ClassifyEntry__RangeAssignment_0 ) )
            {
            // InternalQuickGUI.g:2070:1: ( ( rule__ClassifyEntry__RangeAssignment_0 ) )
            // InternalQuickGUI.g:2071:2: ( rule__ClassifyEntry__RangeAssignment_0 )
            {
             before(grammarAccess.getClassifyEntryAccess().getRangeAssignment_0()); 
            // InternalQuickGUI.g:2072:2: ( rule__ClassifyEntry__RangeAssignment_0 )
            // InternalQuickGUI.g:2072:3: rule__ClassifyEntry__RangeAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__ClassifyEntry__RangeAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getClassifyEntryAccess().getRangeAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__Group__0__Impl"


    // $ANTLR start "rule__ClassifyEntry__Group__1"
    // InternalQuickGUI.g:2080:1: rule__ClassifyEntry__Group__1 : rule__ClassifyEntry__Group__1__Impl rule__ClassifyEntry__Group__2 ;
    public final void rule__ClassifyEntry__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2084:1: ( rule__ClassifyEntry__Group__1__Impl rule__ClassifyEntry__Group__2 )
            // InternalQuickGUI.g:2085:2: rule__ClassifyEntry__Group__1__Impl rule__ClassifyEntry__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__ClassifyEntry__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ClassifyEntry__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__Group__1"


    // $ANTLR start "rule__ClassifyEntry__Group__1__Impl"
    // InternalQuickGUI.g:2092:1: rule__ClassifyEntry__Group__1__Impl : ( '->' ) ;
    public final void rule__ClassifyEntry__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2096:1: ( ( '->' ) )
            // InternalQuickGUI.g:2097:1: ( '->' )
            {
            // InternalQuickGUI.g:2097:1: ( '->' )
            // InternalQuickGUI.g:2098:2: '->'
            {
             before(grammarAccess.getClassifyEntryAccess().getHyphenMinusGreaterThanSignKeyword_1()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getClassifyEntryAccess().getHyphenMinusGreaterThanSignKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__Group__1__Impl"


    // $ANTLR start "rule__ClassifyEntry__Group__2"
    // InternalQuickGUI.g:2107:1: rule__ClassifyEntry__Group__2 : rule__ClassifyEntry__Group__2__Impl ;
    public final void rule__ClassifyEntry__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2111:1: ( rule__ClassifyEntry__Group__2__Impl )
            // InternalQuickGUI.g:2112:2: rule__ClassifyEntry__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ClassifyEntry__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__Group__2"


    // $ANTLR start "rule__ClassifyEntry__Group__2__Impl"
    // InternalQuickGUI.g:2118:1: rule__ClassifyEntry__Group__2__Impl : ( ( rule__ClassifyEntry__CategoryAssignment_2 ) ) ;
    public final void rule__ClassifyEntry__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2122:1: ( ( ( rule__ClassifyEntry__CategoryAssignment_2 ) ) )
            // InternalQuickGUI.g:2123:1: ( ( rule__ClassifyEntry__CategoryAssignment_2 ) )
            {
            // InternalQuickGUI.g:2123:1: ( ( rule__ClassifyEntry__CategoryAssignment_2 ) )
            // InternalQuickGUI.g:2124:2: ( rule__ClassifyEntry__CategoryAssignment_2 )
            {
             before(grammarAccess.getClassifyEntryAccess().getCategoryAssignment_2()); 
            // InternalQuickGUI.g:2125:2: ( rule__ClassifyEntry__CategoryAssignment_2 )
            // InternalQuickGUI.g:2125:3: rule__ClassifyEntry__CategoryAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ClassifyEntry__CategoryAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getClassifyEntryAccess().getCategoryAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__Group__2__Impl"


    // $ANTLR start "rule__OnBlock__Group__0"
    // InternalQuickGUI.g:2134:1: rule__OnBlock__Group__0 : rule__OnBlock__Group__0__Impl rule__OnBlock__Group__1 ;
    public final void rule__OnBlock__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2138:1: ( rule__OnBlock__Group__0__Impl rule__OnBlock__Group__1 )
            // InternalQuickGUI.g:2139:2: rule__OnBlock__Group__0__Impl rule__OnBlock__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__OnBlock__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__OnBlock__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__0"


    // $ANTLR start "rule__OnBlock__Group__0__Impl"
    // InternalQuickGUI.g:2146:1: rule__OnBlock__Group__0__Impl : ( 'on' ) ;
    public final void rule__OnBlock__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2150:1: ( ( 'on' ) )
            // InternalQuickGUI.g:2151:1: ( 'on' )
            {
            // InternalQuickGUI.g:2151:1: ( 'on' )
            // InternalQuickGUI.g:2152:2: 'on'
            {
             before(grammarAccess.getOnBlockAccess().getOnKeyword_0()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getOnBlockAccess().getOnKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__0__Impl"


    // $ANTLR start "rule__OnBlock__Group__1"
    // InternalQuickGUI.g:2161:1: rule__OnBlock__Group__1 : rule__OnBlock__Group__1__Impl rule__OnBlock__Group__2 ;
    public final void rule__OnBlock__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2165:1: ( rule__OnBlock__Group__1__Impl rule__OnBlock__Group__2 )
            // InternalQuickGUI.g:2166:2: rule__OnBlock__Group__1__Impl rule__OnBlock__Group__2
            {
            pushFollow(FOLLOW_25);
            rule__OnBlock__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__OnBlock__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__1"


    // $ANTLR start "rule__OnBlock__Group__1__Impl"
    // InternalQuickGUI.g:2173:1: rule__OnBlock__Group__1__Impl : ( ( rule__OnBlock__CategoryAssignment_1 ) ) ;
    public final void rule__OnBlock__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2177:1: ( ( ( rule__OnBlock__CategoryAssignment_1 ) ) )
            // InternalQuickGUI.g:2178:1: ( ( rule__OnBlock__CategoryAssignment_1 ) )
            {
            // InternalQuickGUI.g:2178:1: ( ( rule__OnBlock__CategoryAssignment_1 ) )
            // InternalQuickGUI.g:2179:2: ( rule__OnBlock__CategoryAssignment_1 )
            {
             before(grammarAccess.getOnBlockAccess().getCategoryAssignment_1()); 
            // InternalQuickGUI.g:2180:2: ( rule__OnBlock__CategoryAssignment_1 )
            // InternalQuickGUI.g:2180:3: rule__OnBlock__CategoryAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__OnBlock__CategoryAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getOnBlockAccess().getCategoryAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__1__Impl"


    // $ANTLR start "rule__OnBlock__Group__2"
    // InternalQuickGUI.g:2188:1: rule__OnBlock__Group__2 : rule__OnBlock__Group__2__Impl rule__OnBlock__Group__3 ;
    public final void rule__OnBlock__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2192:1: ( rule__OnBlock__Group__2__Impl rule__OnBlock__Group__3 )
            // InternalQuickGUI.g:2193:2: rule__OnBlock__Group__2__Impl rule__OnBlock__Group__3
            {
            pushFollow(FOLLOW_17);
            rule__OnBlock__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__OnBlock__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__2"


    // $ANTLR start "rule__OnBlock__Group__2__Impl"
    // InternalQuickGUI.g:2200:1: rule__OnBlock__Group__2__Impl : ( 'show' ) ;
    public final void rule__OnBlock__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2204:1: ( ( 'show' ) )
            // InternalQuickGUI.g:2205:1: ( 'show' )
            {
            // InternalQuickGUI.g:2205:1: ( 'show' )
            // InternalQuickGUI.g:2206:2: 'show'
            {
             before(grammarAccess.getOnBlockAccess().getShowKeyword_2()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getOnBlockAccess().getShowKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__2__Impl"


    // $ANTLR start "rule__OnBlock__Group__3"
    // InternalQuickGUI.g:2215:1: rule__OnBlock__Group__3 : rule__OnBlock__Group__3__Impl rule__OnBlock__Group__4 ;
    public final void rule__OnBlock__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2219:1: ( rule__OnBlock__Group__3__Impl rule__OnBlock__Group__4 )
            // InternalQuickGUI.g:2220:2: rule__OnBlock__Group__3__Impl rule__OnBlock__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__OnBlock__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__OnBlock__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__3"


    // $ANTLR start "rule__OnBlock__Group__3__Impl"
    // InternalQuickGUI.g:2227:1: rule__OnBlock__Group__3__Impl : ( '{' ) ;
    public final void rule__OnBlock__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2231:1: ( ( '{' ) )
            // InternalQuickGUI.g:2232:1: ( '{' )
            {
            // InternalQuickGUI.g:2232:1: ( '{' )
            // InternalQuickGUI.g:2233:2: '{'
            {
             before(grammarAccess.getOnBlockAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getOnBlockAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__3__Impl"


    // $ANTLR start "rule__OnBlock__Group__4"
    // InternalQuickGUI.g:2242:1: rule__OnBlock__Group__4 : rule__OnBlock__Group__4__Impl rule__OnBlock__Group__5 ;
    public final void rule__OnBlock__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2246:1: ( rule__OnBlock__Group__4__Impl rule__OnBlock__Group__5 )
            // InternalQuickGUI.g:2247:2: rule__OnBlock__Group__4__Impl rule__OnBlock__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__OnBlock__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__OnBlock__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__4"


    // $ANTLR start "rule__OnBlock__Group__4__Impl"
    // InternalQuickGUI.g:2254:1: rule__OnBlock__Group__4__Impl : ( ( rule__OnBlock__ElementsAssignment_4 )* ) ;
    public final void rule__OnBlock__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2258:1: ( ( ( rule__OnBlock__ElementsAssignment_4 )* ) )
            // InternalQuickGUI.g:2259:1: ( ( rule__OnBlock__ElementsAssignment_4 )* )
            {
            // InternalQuickGUI.g:2259:1: ( ( rule__OnBlock__ElementsAssignment_4 )* )
            // InternalQuickGUI.g:2260:2: ( rule__OnBlock__ElementsAssignment_4 )*
            {
             before(grammarAccess.getOnBlockAccess().getElementsAssignment_4()); 
            // InternalQuickGUI.g:2261:2: ( rule__OnBlock__ElementsAssignment_4 )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( ((LA10_0>=18 && LA10_0<=27)) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalQuickGUI.g:2261:3: rule__OnBlock__ElementsAssignment_4
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__OnBlock__ElementsAssignment_4();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

             after(grammarAccess.getOnBlockAccess().getElementsAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__4__Impl"


    // $ANTLR start "rule__OnBlock__Group__5"
    // InternalQuickGUI.g:2269:1: rule__OnBlock__Group__5 : rule__OnBlock__Group__5__Impl ;
    public final void rule__OnBlock__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2273:1: ( rule__OnBlock__Group__5__Impl )
            // InternalQuickGUI.g:2274:2: rule__OnBlock__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__OnBlock__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__5"


    // $ANTLR start "rule__OnBlock__Group__5__Impl"
    // InternalQuickGUI.g:2280:1: rule__OnBlock__Group__5__Impl : ( '}' ) ;
    public final void rule__OnBlock__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2284:1: ( ( '}' ) )
            // InternalQuickGUI.g:2285:1: ( '}' )
            {
            // InternalQuickGUI.g:2285:1: ( '}' )
            // InternalQuickGUI.g:2286:2: '}'
            {
             before(grammarAccess.getOnBlockAccess().getRightCurlyBracketKeyword_5()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getOnBlockAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__Group__5__Impl"


    // $ANTLR start "rule__ColumnsClause__Group__0"
    // InternalQuickGUI.g:2296:1: rule__ColumnsClause__Group__0 : rule__ColumnsClause__Group__0__Impl rule__ColumnsClause__Group__1 ;
    public final void rule__ColumnsClause__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2300:1: ( rule__ColumnsClause__Group__0__Impl rule__ColumnsClause__Group__1 )
            // InternalQuickGUI.g:2301:2: rule__ColumnsClause__Group__0__Impl rule__ColumnsClause__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__ColumnsClause__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColumnsClause__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__0"


    // $ANTLR start "rule__ColumnsClause__Group__0__Impl"
    // InternalQuickGUI.g:2308:1: rule__ColumnsClause__Group__0__Impl : ( 'columns' ) ;
    public final void rule__ColumnsClause__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2312:1: ( ( 'columns' ) )
            // InternalQuickGUI.g:2313:1: ( 'columns' )
            {
            // InternalQuickGUI.g:2313:1: ( 'columns' )
            // InternalQuickGUI.g:2314:2: 'columns'
            {
             before(grammarAccess.getColumnsClauseAccess().getColumnsKeyword_0()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getColumnsClauseAccess().getColumnsKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__0__Impl"


    // $ANTLR start "rule__ColumnsClause__Group__1"
    // InternalQuickGUI.g:2323:1: rule__ColumnsClause__Group__1 : rule__ColumnsClause__Group__1__Impl rule__ColumnsClause__Group__2 ;
    public final void rule__ColumnsClause__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2327:1: ( rule__ColumnsClause__Group__1__Impl rule__ColumnsClause__Group__2 )
            // InternalQuickGUI.g:2328:2: rule__ColumnsClause__Group__1__Impl rule__ColumnsClause__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__ColumnsClause__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColumnsClause__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__1"


    // $ANTLR start "rule__ColumnsClause__Group__1__Impl"
    // InternalQuickGUI.g:2335:1: rule__ColumnsClause__Group__1__Impl : ( '(' ) ;
    public final void rule__ColumnsClause__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2339:1: ( ( '(' ) )
            // InternalQuickGUI.g:2340:1: ( '(' )
            {
            // InternalQuickGUI.g:2340:1: ( '(' )
            // InternalQuickGUI.g:2341:2: '('
            {
             before(grammarAccess.getColumnsClauseAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getColumnsClauseAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__1__Impl"


    // $ANTLR start "rule__ColumnsClause__Group__2"
    // InternalQuickGUI.g:2350:1: rule__ColumnsClause__Group__2 : rule__ColumnsClause__Group__2__Impl rule__ColumnsClause__Group__3 ;
    public final void rule__ColumnsClause__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2354:1: ( rule__ColumnsClause__Group__2__Impl rule__ColumnsClause__Group__3 )
            // InternalQuickGUI.g:2355:2: rule__ColumnsClause__Group__2__Impl rule__ColumnsClause__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__ColumnsClause__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColumnsClause__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__2"


    // $ANTLR start "rule__ColumnsClause__Group__2__Impl"
    // InternalQuickGUI.g:2362:1: rule__ColumnsClause__Group__2__Impl : ( ( rule__ColumnsClause__ValueAssignment_2 ) ) ;
    public final void rule__ColumnsClause__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2366:1: ( ( ( rule__ColumnsClause__ValueAssignment_2 ) ) )
            // InternalQuickGUI.g:2367:1: ( ( rule__ColumnsClause__ValueAssignment_2 ) )
            {
            // InternalQuickGUI.g:2367:1: ( ( rule__ColumnsClause__ValueAssignment_2 ) )
            // InternalQuickGUI.g:2368:2: ( rule__ColumnsClause__ValueAssignment_2 )
            {
             before(grammarAccess.getColumnsClauseAccess().getValueAssignment_2()); 
            // InternalQuickGUI.g:2369:2: ( rule__ColumnsClause__ValueAssignment_2 )
            // InternalQuickGUI.g:2369:3: rule__ColumnsClause__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ColumnsClause__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getColumnsClauseAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__2__Impl"


    // $ANTLR start "rule__ColumnsClause__Group__3"
    // InternalQuickGUI.g:2377:1: rule__ColumnsClause__Group__3 : rule__ColumnsClause__Group__3__Impl ;
    public final void rule__ColumnsClause__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2381:1: ( rule__ColumnsClause__Group__3__Impl )
            // InternalQuickGUI.g:2382:2: rule__ColumnsClause__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ColumnsClause__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__3"


    // $ANTLR start "rule__ColumnsClause__Group__3__Impl"
    // InternalQuickGUI.g:2388:1: rule__ColumnsClause__Group__3__Impl : ( ')' ) ;
    public final void rule__ColumnsClause__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2392:1: ( ( ')' ) )
            // InternalQuickGUI.g:2393:1: ( ')' )
            {
            // InternalQuickGUI.g:2393:1: ( ')' )
            // InternalQuickGUI.g:2394:2: ')'
            {
             before(grammarAccess.getColumnsClauseAccess().getRightParenthesisKeyword_3()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getColumnsClauseAccess().getRightParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__Group__3__Impl"


    // $ANTLR start "rule__RowsClause__Group__0"
    // InternalQuickGUI.g:2404:1: rule__RowsClause__Group__0 : rule__RowsClause__Group__0__Impl rule__RowsClause__Group__1 ;
    public final void rule__RowsClause__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2408:1: ( rule__RowsClause__Group__0__Impl rule__RowsClause__Group__1 )
            // InternalQuickGUI.g:2409:2: rule__RowsClause__Group__0__Impl rule__RowsClause__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__RowsClause__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RowsClause__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__0"


    // $ANTLR start "rule__RowsClause__Group__0__Impl"
    // InternalQuickGUI.g:2416:1: rule__RowsClause__Group__0__Impl : ( 'rows' ) ;
    public final void rule__RowsClause__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2420:1: ( ( 'rows' ) )
            // InternalQuickGUI.g:2421:1: ( 'rows' )
            {
            // InternalQuickGUI.g:2421:1: ( 'rows' )
            // InternalQuickGUI.g:2422:2: 'rows'
            {
             before(grammarAccess.getRowsClauseAccess().getRowsKeyword_0()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getRowsClauseAccess().getRowsKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__0__Impl"


    // $ANTLR start "rule__RowsClause__Group__1"
    // InternalQuickGUI.g:2431:1: rule__RowsClause__Group__1 : rule__RowsClause__Group__1__Impl rule__RowsClause__Group__2 ;
    public final void rule__RowsClause__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2435:1: ( rule__RowsClause__Group__1__Impl rule__RowsClause__Group__2 )
            // InternalQuickGUI.g:2436:2: rule__RowsClause__Group__1__Impl rule__RowsClause__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__RowsClause__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RowsClause__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__1"


    // $ANTLR start "rule__RowsClause__Group__1__Impl"
    // InternalQuickGUI.g:2443:1: rule__RowsClause__Group__1__Impl : ( '(' ) ;
    public final void rule__RowsClause__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2447:1: ( ( '(' ) )
            // InternalQuickGUI.g:2448:1: ( '(' )
            {
            // InternalQuickGUI.g:2448:1: ( '(' )
            // InternalQuickGUI.g:2449:2: '('
            {
             before(grammarAccess.getRowsClauseAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getRowsClauseAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__1__Impl"


    // $ANTLR start "rule__RowsClause__Group__2"
    // InternalQuickGUI.g:2458:1: rule__RowsClause__Group__2 : rule__RowsClause__Group__2__Impl rule__RowsClause__Group__3 ;
    public final void rule__RowsClause__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2462:1: ( rule__RowsClause__Group__2__Impl rule__RowsClause__Group__3 )
            // InternalQuickGUI.g:2463:2: rule__RowsClause__Group__2__Impl rule__RowsClause__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__RowsClause__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RowsClause__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__2"


    // $ANTLR start "rule__RowsClause__Group__2__Impl"
    // InternalQuickGUI.g:2470:1: rule__RowsClause__Group__2__Impl : ( ( rule__RowsClause__ValueAssignment_2 ) ) ;
    public final void rule__RowsClause__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2474:1: ( ( ( rule__RowsClause__ValueAssignment_2 ) ) )
            // InternalQuickGUI.g:2475:1: ( ( rule__RowsClause__ValueAssignment_2 ) )
            {
            // InternalQuickGUI.g:2475:1: ( ( rule__RowsClause__ValueAssignment_2 ) )
            // InternalQuickGUI.g:2476:2: ( rule__RowsClause__ValueAssignment_2 )
            {
             before(grammarAccess.getRowsClauseAccess().getValueAssignment_2()); 
            // InternalQuickGUI.g:2477:2: ( rule__RowsClause__ValueAssignment_2 )
            // InternalQuickGUI.g:2477:3: rule__RowsClause__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RowsClause__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRowsClauseAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__2__Impl"


    // $ANTLR start "rule__RowsClause__Group__3"
    // InternalQuickGUI.g:2485:1: rule__RowsClause__Group__3 : rule__RowsClause__Group__3__Impl ;
    public final void rule__RowsClause__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2489:1: ( rule__RowsClause__Group__3__Impl )
            // InternalQuickGUI.g:2490:2: rule__RowsClause__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RowsClause__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__3"


    // $ANTLR start "rule__RowsClause__Group__3__Impl"
    // InternalQuickGUI.g:2496:1: rule__RowsClause__Group__3__Impl : ( ')' ) ;
    public final void rule__RowsClause__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2500:1: ( ( ')' ) )
            // InternalQuickGUI.g:2501:1: ( ')' )
            {
            // InternalQuickGUI.g:2501:1: ( ')' )
            // InternalQuickGUI.g:2502:2: ')'
            {
             before(grammarAccess.getRowsClauseAccess().getRightParenthesisKeyword_3()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getRowsClauseAccess().getRightParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__Group__3__Impl"


    // $ANTLR start "rule__ColsClause__Group__0"
    // InternalQuickGUI.g:2512:1: rule__ColsClause__Group__0 : rule__ColsClause__Group__0__Impl rule__ColsClause__Group__1 ;
    public final void rule__ColsClause__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2516:1: ( rule__ColsClause__Group__0__Impl rule__ColsClause__Group__1 )
            // InternalQuickGUI.g:2517:2: rule__ColsClause__Group__0__Impl rule__ColsClause__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__ColsClause__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColsClause__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__0"


    // $ANTLR start "rule__ColsClause__Group__0__Impl"
    // InternalQuickGUI.g:2524:1: rule__ColsClause__Group__0__Impl : ( 'cols' ) ;
    public final void rule__ColsClause__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2528:1: ( ( 'cols' ) )
            // InternalQuickGUI.g:2529:1: ( 'cols' )
            {
            // InternalQuickGUI.g:2529:1: ( 'cols' )
            // InternalQuickGUI.g:2530:2: 'cols'
            {
             before(grammarAccess.getColsClauseAccess().getColsKeyword_0()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getColsClauseAccess().getColsKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__0__Impl"


    // $ANTLR start "rule__ColsClause__Group__1"
    // InternalQuickGUI.g:2539:1: rule__ColsClause__Group__1 : rule__ColsClause__Group__1__Impl rule__ColsClause__Group__2 ;
    public final void rule__ColsClause__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2543:1: ( rule__ColsClause__Group__1__Impl rule__ColsClause__Group__2 )
            // InternalQuickGUI.g:2544:2: rule__ColsClause__Group__1__Impl rule__ColsClause__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__ColsClause__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColsClause__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__1"


    // $ANTLR start "rule__ColsClause__Group__1__Impl"
    // InternalQuickGUI.g:2551:1: rule__ColsClause__Group__1__Impl : ( '(' ) ;
    public final void rule__ColsClause__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2555:1: ( ( '(' ) )
            // InternalQuickGUI.g:2556:1: ( '(' )
            {
            // InternalQuickGUI.g:2556:1: ( '(' )
            // InternalQuickGUI.g:2557:2: '('
            {
             before(grammarAccess.getColsClauseAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getColsClauseAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__1__Impl"


    // $ANTLR start "rule__ColsClause__Group__2"
    // InternalQuickGUI.g:2566:1: rule__ColsClause__Group__2 : rule__ColsClause__Group__2__Impl rule__ColsClause__Group__3 ;
    public final void rule__ColsClause__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2570:1: ( rule__ColsClause__Group__2__Impl rule__ColsClause__Group__3 )
            // InternalQuickGUI.g:2571:2: rule__ColsClause__Group__2__Impl rule__ColsClause__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__ColsClause__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColsClause__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__2"


    // $ANTLR start "rule__ColsClause__Group__2__Impl"
    // InternalQuickGUI.g:2578:1: rule__ColsClause__Group__2__Impl : ( ( rule__ColsClause__ValueAssignment_2 ) ) ;
    public final void rule__ColsClause__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2582:1: ( ( ( rule__ColsClause__ValueAssignment_2 ) ) )
            // InternalQuickGUI.g:2583:1: ( ( rule__ColsClause__ValueAssignment_2 ) )
            {
            // InternalQuickGUI.g:2583:1: ( ( rule__ColsClause__ValueAssignment_2 ) )
            // InternalQuickGUI.g:2584:2: ( rule__ColsClause__ValueAssignment_2 )
            {
             before(grammarAccess.getColsClauseAccess().getValueAssignment_2()); 
            // InternalQuickGUI.g:2585:2: ( rule__ColsClause__ValueAssignment_2 )
            // InternalQuickGUI.g:2585:3: rule__ColsClause__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ColsClause__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getColsClauseAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__2__Impl"


    // $ANTLR start "rule__ColsClause__Group__3"
    // InternalQuickGUI.g:2593:1: rule__ColsClause__Group__3 : rule__ColsClause__Group__3__Impl ;
    public final void rule__ColsClause__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2597:1: ( rule__ColsClause__Group__3__Impl )
            // InternalQuickGUI.g:2598:2: rule__ColsClause__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ColsClause__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__3"


    // $ANTLR start "rule__ColsClause__Group__3__Impl"
    // InternalQuickGUI.g:2604:1: rule__ColsClause__Group__3__Impl : ( ')' ) ;
    public final void rule__ColsClause__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2608:1: ( ( ')' ) )
            // InternalQuickGUI.g:2609:1: ( ')' )
            {
            // InternalQuickGUI.g:2609:1: ( ')' )
            // InternalQuickGUI.g:2610:2: ')'
            {
             before(grammarAccess.getColsClauseAccess().getRightParenthesisKeyword_3()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getColsClauseAccess().getRightParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__Group__3__Impl"


    // $ANTLR start "rule__ItemsClause__Group__0"
    // InternalQuickGUI.g:2620:1: rule__ItemsClause__Group__0 : rule__ItemsClause__Group__0__Impl rule__ItemsClause__Group__1 ;
    public final void rule__ItemsClause__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2624:1: ( rule__ItemsClause__Group__0__Impl rule__ItemsClause__Group__1 )
            // InternalQuickGUI.g:2625:2: rule__ItemsClause__Group__0__Impl rule__ItemsClause__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__ItemsClause__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__0"


    // $ANTLR start "rule__ItemsClause__Group__0__Impl"
    // InternalQuickGUI.g:2632:1: rule__ItemsClause__Group__0__Impl : ( 'items' ) ;
    public final void rule__ItemsClause__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2636:1: ( ( 'items' ) )
            // InternalQuickGUI.g:2637:1: ( 'items' )
            {
            // InternalQuickGUI.g:2637:1: ( 'items' )
            // InternalQuickGUI.g:2638:2: 'items'
            {
             before(grammarAccess.getItemsClauseAccess().getItemsKeyword_0()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getItemsClauseAccess().getItemsKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__0__Impl"


    // $ANTLR start "rule__ItemsClause__Group__1"
    // InternalQuickGUI.g:2647:1: rule__ItemsClause__Group__1 : rule__ItemsClause__Group__1__Impl rule__ItemsClause__Group__2 ;
    public final void rule__ItemsClause__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2651:1: ( rule__ItemsClause__Group__1__Impl rule__ItemsClause__Group__2 )
            // InternalQuickGUI.g:2652:2: rule__ItemsClause__Group__1__Impl rule__ItemsClause__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__ItemsClause__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__1"


    // $ANTLR start "rule__ItemsClause__Group__1__Impl"
    // InternalQuickGUI.g:2659:1: rule__ItemsClause__Group__1__Impl : ( '(' ) ;
    public final void rule__ItemsClause__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2663:1: ( ( '(' ) )
            // InternalQuickGUI.g:2664:1: ( '(' )
            {
            // InternalQuickGUI.g:2664:1: ( '(' )
            // InternalQuickGUI.g:2665:2: '('
            {
             before(grammarAccess.getItemsClauseAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getItemsClauseAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__1__Impl"


    // $ANTLR start "rule__ItemsClause__Group__2"
    // InternalQuickGUI.g:2674:1: rule__ItemsClause__Group__2 : rule__ItemsClause__Group__2__Impl rule__ItemsClause__Group__3 ;
    public final void rule__ItemsClause__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2678:1: ( rule__ItemsClause__Group__2__Impl rule__ItemsClause__Group__3 )
            // InternalQuickGUI.g:2679:2: rule__ItemsClause__Group__2__Impl rule__ItemsClause__Group__3
            {
            pushFollow(FOLLOW_26);
            rule__ItemsClause__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__2"


    // $ANTLR start "rule__ItemsClause__Group__2__Impl"
    // InternalQuickGUI.g:2686:1: rule__ItemsClause__Group__2__Impl : ( ( rule__ItemsClause__ItemsAssignment_2 ) ) ;
    public final void rule__ItemsClause__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2690:1: ( ( ( rule__ItemsClause__ItemsAssignment_2 ) ) )
            // InternalQuickGUI.g:2691:1: ( ( rule__ItemsClause__ItemsAssignment_2 ) )
            {
            // InternalQuickGUI.g:2691:1: ( ( rule__ItemsClause__ItemsAssignment_2 ) )
            // InternalQuickGUI.g:2692:2: ( rule__ItemsClause__ItemsAssignment_2 )
            {
             before(grammarAccess.getItemsClauseAccess().getItemsAssignment_2()); 
            // InternalQuickGUI.g:2693:2: ( rule__ItemsClause__ItemsAssignment_2 )
            // InternalQuickGUI.g:2693:3: rule__ItemsClause__ItemsAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ItemsClause__ItemsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getItemsClauseAccess().getItemsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__2__Impl"


    // $ANTLR start "rule__ItemsClause__Group__3"
    // InternalQuickGUI.g:2701:1: rule__ItemsClause__Group__3 : rule__ItemsClause__Group__3__Impl rule__ItemsClause__Group__4 ;
    public final void rule__ItemsClause__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2705:1: ( rule__ItemsClause__Group__3__Impl rule__ItemsClause__Group__4 )
            // InternalQuickGUI.g:2706:2: rule__ItemsClause__Group__3__Impl rule__ItemsClause__Group__4
            {
            pushFollow(FOLLOW_26);
            rule__ItemsClause__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__3"


    // $ANTLR start "rule__ItemsClause__Group__3__Impl"
    // InternalQuickGUI.g:2713:1: rule__ItemsClause__Group__3__Impl : ( ( rule__ItemsClause__Group_3__0 )* ) ;
    public final void rule__ItemsClause__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2717:1: ( ( ( rule__ItemsClause__Group_3__0 )* ) )
            // InternalQuickGUI.g:2718:1: ( ( rule__ItemsClause__Group_3__0 )* )
            {
            // InternalQuickGUI.g:2718:1: ( ( rule__ItemsClause__Group_3__0 )* )
            // InternalQuickGUI.g:2719:2: ( rule__ItemsClause__Group_3__0 )*
            {
             before(grammarAccess.getItemsClauseAccess().getGroup_3()); 
            // InternalQuickGUI.g:2720:2: ( rule__ItemsClause__Group_3__0 )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==16) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalQuickGUI.g:2720:3: rule__ItemsClause__Group_3__0
            	    {
            	    pushFollow(FOLLOW_27);
            	    rule__ItemsClause__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);

             after(grammarAccess.getItemsClauseAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__3__Impl"


    // $ANTLR start "rule__ItemsClause__Group__4"
    // InternalQuickGUI.g:2728:1: rule__ItemsClause__Group__4 : rule__ItemsClause__Group__4__Impl ;
    public final void rule__ItemsClause__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2732:1: ( rule__ItemsClause__Group__4__Impl )
            // InternalQuickGUI.g:2733:2: rule__ItemsClause__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__4"


    // $ANTLR start "rule__ItemsClause__Group__4__Impl"
    // InternalQuickGUI.g:2739:1: rule__ItemsClause__Group__4__Impl : ( ')' ) ;
    public final void rule__ItemsClause__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2743:1: ( ( ')' ) )
            // InternalQuickGUI.g:2744:1: ( ')' )
            {
            // InternalQuickGUI.g:2744:1: ( ')' )
            // InternalQuickGUI.g:2745:2: ')'
            {
             before(grammarAccess.getItemsClauseAccess().getRightParenthesisKeyword_4()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getItemsClauseAccess().getRightParenthesisKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group__4__Impl"


    // $ANTLR start "rule__ItemsClause__Group_3__0"
    // InternalQuickGUI.g:2755:1: rule__ItemsClause__Group_3__0 : rule__ItemsClause__Group_3__0__Impl rule__ItemsClause__Group_3__1 ;
    public final void rule__ItemsClause__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2759:1: ( rule__ItemsClause__Group_3__0__Impl rule__ItemsClause__Group_3__1 )
            // InternalQuickGUI.g:2760:2: rule__ItemsClause__Group_3__0__Impl rule__ItemsClause__Group_3__1
            {
            pushFollow(FOLLOW_3);
            rule__ItemsClause__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group_3__0"


    // $ANTLR start "rule__ItemsClause__Group_3__0__Impl"
    // InternalQuickGUI.g:2767:1: rule__ItemsClause__Group_3__0__Impl : ( ',' ) ;
    public final void rule__ItemsClause__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2771:1: ( ( ',' ) )
            // InternalQuickGUI.g:2772:1: ( ',' )
            {
            // InternalQuickGUI.g:2772:1: ( ',' )
            // InternalQuickGUI.g:2773:2: ','
            {
             before(grammarAccess.getItemsClauseAccess().getCommaKeyword_3_0()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getItemsClauseAccess().getCommaKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group_3__0__Impl"


    // $ANTLR start "rule__ItemsClause__Group_3__1"
    // InternalQuickGUI.g:2782:1: rule__ItemsClause__Group_3__1 : rule__ItemsClause__Group_3__1__Impl ;
    public final void rule__ItemsClause__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2786:1: ( rule__ItemsClause__Group_3__1__Impl )
            // InternalQuickGUI.g:2787:2: rule__ItemsClause__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ItemsClause__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group_3__1"


    // $ANTLR start "rule__ItemsClause__Group_3__1__Impl"
    // InternalQuickGUI.g:2793:1: rule__ItemsClause__Group_3__1__Impl : ( ( rule__ItemsClause__ItemsAssignment_3_1 ) ) ;
    public final void rule__ItemsClause__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2797:1: ( ( ( rule__ItemsClause__ItemsAssignment_3_1 ) ) )
            // InternalQuickGUI.g:2798:1: ( ( rule__ItemsClause__ItemsAssignment_3_1 ) )
            {
            // InternalQuickGUI.g:2798:1: ( ( rule__ItemsClause__ItemsAssignment_3_1 ) )
            // InternalQuickGUI.g:2799:2: ( rule__ItemsClause__ItemsAssignment_3_1 )
            {
             before(grammarAccess.getItemsClauseAccess().getItemsAssignment_3_1()); 
            // InternalQuickGUI.g:2800:2: ( rule__ItemsClause__ItemsAssignment_3_1 )
            // InternalQuickGUI.g:2800:3: rule__ItemsClause__ItemsAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__ItemsClause__ItemsAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getItemsClauseAccess().getItemsAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__Group_3__1__Impl"


    // $ANTLR start "rule__RangeClause__Group__0"
    // InternalQuickGUI.g:2809:1: rule__RangeClause__Group__0 : rule__RangeClause__Group__0__Impl rule__RangeClause__Group__1 ;
    public final void rule__RangeClause__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2813:1: ( rule__RangeClause__Group__0__Impl rule__RangeClause__Group__1 )
            // InternalQuickGUI.g:2814:2: rule__RangeClause__Group__0__Impl rule__RangeClause__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__RangeClause__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RangeClause__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__0"


    // $ANTLR start "rule__RangeClause__Group__0__Impl"
    // InternalQuickGUI.g:2821:1: rule__RangeClause__Group__0__Impl : ( 'range' ) ;
    public final void rule__RangeClause__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2825:1: ( ( 'range' ) )
            // InternalQuickGUI.g:2826:1: ( 'range' )
            {
            // InternalQuickGUI.g:2826:1: ( 'range' )
            // InternalQuickGUI.g:2827:2: 'range'
            {
             before(grammarAccess.getRangeClauseAccess().getRangeKeyword_0()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getRangeClauseAccess().getRangeKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__0__Impl"


    // $ANTLR start "rule__RangeClause__Group__1"
    // InternalQuickGUI.g:2836:1: rule__RangeClause__Group__1 : rule__RangeClause__Group__1__Impl rule__RangeClause__Group__2 ;
    public final void rule__RangeClause__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2840:1: ( rule__RangeClause__Group__1__Impl rule__RangeClause__Group__2 )
            // InternalQuickGUI.g:2841:2: rule__RangeClause__Group__1__Impl rule__RangeClause__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__RangeClause__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RangeClause__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__1"


    // $ANTLR start "rule__RangeClause__Group__1__Impl"
    // InternalQuickGUI.g:2848:1: rule__RangeClause__Group__1__Impl : ( '(' ) ;
    public final void rule__RangeClause__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2852:1: ( ( '(' ) )
            // InternalQuickGUI.g:2853:1: ( '(' )
            {
            // InternalQuickGUI.g:2853:1: ( '(' )
            // InternalQuickGUI.g:2854:2: '('
            {
             before(grammarAccess.getRangeClauseAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getRangeClauseAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__1__Impl"


    // $ANTLR start "rule__RangeClause__Group__2"
    // InternalQuickGUI.g:2863:1: rule__RangeClause__Group__2 : rule__RangeClause__Group__2__Impl rule__RangeClause__Group__3 ;
    public final void rule__RangeClause__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2867:1: ( rule__RangeClause__Group__2__Impl rule__RangeClause__Group__3 )
            // InternalQuickGUI.g:2868:2: rule__RangeClause__Group__2__Impl rule__RangeClause__Group__3
            {
            pushFollow(FOLLOW_9);
            rule__RangeClause__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RangeClause__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__2"


    // $ANTLR start "rule__RangeClause__Group__2__Impl"
    // InternalQuickGUI.g:2875:1: rule__RangeClause__Group__2__Impl : ( ( rule__RangeClause__MinAssignment_2 ) ) ;
    public final void rule__RangeClause__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2879:1: ( ( ( rule__RangeClause__MinAssignment_2 ) ) )
            // InternalQuickGUI.g:2880:1: ( ( rule__RangeClause__MinAssignment_2 ) )
            {
            // InternalQuickGUI.g:2880:1: ( ( rule__RangeClause__MinAssignment_2 ) )
            // InternalQuickGUI.g:2881:2: ( rule__RangeClause__MinAssignment_2 )
            {
             before(grammarAccess.getRangeClauseAccess().getMinAssignment_2()); 
            // InternalQuickGUI.g:2882:2: ( rule__RangeClause__MinAssignment_2 )
            // InternalQuickGUI.g:2882:3: rule__RangeClause__MinAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RangeClause__MinAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRangeClauseAccess().getMinAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__2__Impl"


    // $ANTLR start "rule__RangeClause__Group__3"
    // InternalQuickGUI.g:2890:1: rule__RangeClause__Group__3 : rule__RangeClause__Group__3__Impl rule__RangeClause__Group__4 ;
    public final void rule__RangeClause__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2894:1: ( rule__RangeClause__Group__3__Impl rule__RangeClause__Group__4 )
            // InternalQuickGUI.g:2895:2: rule__RangeClause__Group__3__Impl rule__RangeClause__Group__4
            {
            pushFollow(FOLLOW_8);
            rule__RangeClause__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RangeClause__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__3"


    // $ANTLR start "rule__RangeClause__Group__3__Impl"
    // InternalQuickGUI.g:2902:1: rule__RangeClause__Group__3__Impl : ( ',' ) ;
    public final void rule__RangeClause__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2906:1: ( ( ',' ) )
            // InternalQuickGUI.g:2907:1: ( ',' )
            {
            // InternalQuickGUI.g:2907:1: ( ',' )
            // InternalQuickGUI.g:2908:2: ','
            {
             before(grammarAccess.getRangeClauseAccess().getCommaKeyword_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getRangeClauseAccess().getCommaKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__3__Impl"


    // $ANTLR start "rule__RangeClause__Group__4"
    // InternalQuickGUI.g:2917:1: rule__RangeClause__Group__4 : rule__RangeClause__Group__4__Impl rule__RangeClause__Group__5 ;
    public final void rule__RangeClause__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2921:1: ( rule__RangeClause__Group__4__Impl rule__RangeClause__Group__5 )
            // InternalQuickGUI.g:2922:2: rule__RangeClause__Group__4__Impl rule__RangeClause__Group__5
            {
            pushFollow(FOLLOW_10);
            rule__RangeClause__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RangeClause__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__4"


    // $ANTLR start "rule__RangeClause__Group__4__Impl"
    // InternalQuickGUI.g:2929:1: rule__RangeClause__Group__4__Impl : ( ( rule__RangeClause__MaxAssignment_4 ) ) ;
    public final void rule__RangeClause__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2933:1: ( ( ( rule__RangeClause__MaxAssignment_4 ) ) )
            // InternalQuickGUI.g:2934:1: ( ( rule__RangeClause__MaxAssignment_4 ) )
            {
            // InternalQuickGUI.g:2934:1: ( ( rule__RangeClause__MaxAssignment_4 ) )
            // InternalQuickGUI.g:2935:2: ( rule__RangeClause__MaxAssignment_4 )
            {
             before(grammarAccess.getRangeClauseAccess().getMaxAssignment_4()); 
            // InternalQuickGUI.g:2936:2: ( rule__RangeClause__MaxAssignment_4 )
            // InternalQuickGUI.g:2936:3: rule__RangeClause__MaxAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__RangeClause__MaxAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getRangeClauseAccess().getMaxAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__4__Impl"


    // $ANTLR start "rule__RangeClause__Group__5"
    // InternalQuickGUI.g:2944:1: rule__RangeClause__Group__5 : rule__RangeClause__Group__5__Impl ;
    public final void rule__RangeClause__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2948:1: ( rule__RangeClause__Group__5__Impl )
            // InternalQuickGUI.g:2949:2: rule__RangeClause__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RangeClause__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__5"


    // $ANTLR start "rule__RangeClause__Group__5__Impl"
    // InternalQuickGUI.g:2955:1: rule__RangeClause__Group__5__Impl : ( ')' ) ;
    public final void rule__RangeClause__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2959:1: ( ( ')' ) )
            // InternalQuickGUI.g:2960:1: ( ')' )
            {
            // InternalQuickGUI.g:2960:1: ( ')' )
            // InternalQuickGUI.g:2961:2: ')'
            {
             before(grammarAccess.getRangeClauseAccess().getRightParenthesisKeyword_5()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getRangeClauseAccess().getRightParenthesisKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__Group__5__Impl"


    // $ANTLR start "rule__ValueClause__Group__0"
    // InternalQuickGUI.g:2971:1: rule__ValueClause__Group__0 : rule__ValueClause__Group__0__Impl rule__ValueClause__Group__1 ;
    public final void rule__ValueClause__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2975:1: ( rule__ValueClause__Group__0__Impl rule__ValueClause__Group__1 )
            // InternalQuickGUI.g:2976:2: rule__ValueClause__Group__0__Impl rule__ValueClause__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__ValueClause__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueClause__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__0"


    // $ANTLR start "rule__ValueClause__Group__0__Impl"
    // InternalQuickGUI.g:2983:1: rule__ValueClause__Group__0__Impl : ( 'value' ) ;
    public final void rule__ValueClause__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:2987:1: ( ( 'value' ) )
            // InternalQuickGUI.g:2988:1: ( 'value' )
            {
            // InternalQuickGUI.g:2988:1: ( 'value' )
            // InternalQuickGUI.g:2989:2: 'value'
            {
             before(grammarAccess.getValueClauseAccess().getValueKeyword_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getValueClauseAccess().getValueKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__0__Impl"


    // $ANTLR start "rule__ValueClause__Group__1"
    // InternalQuickGUI.g:2998:1: rule__ValueClause__Group__1 : rule__ValueClause__Group__1__Impl rule__ValueClause__Group__2 ;
    public final void rule__ValueClause__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3002:1: ( rule__ValueClause__Group__1__Impl rule__ValueClause__Group__2 )
            // InternalQuickGUI.g:3003:2: rule__ValueClause__Group__1__Impl rule__ValueClause__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__ValueClause__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueClause__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__1"


    // $ANTLR start "rule__ValueClause__Group__1__Impl"
    // InternalQuickGUI.g:3010:1: rule__ValueClause__Group__1__Impl : ( '(' ) ;
    public final void rule__ValueClause__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3014:1: ( ( '(' ) )
            // InternalQuickGUI.g:3015:1: ( '(' )
            {
            // InternalQuickGUI.g:3015:1: ( '(' )
            // InternalQuickGUI.g:3016:2: '('
            {
             before(grammarAccess.getValueClauseAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getValueClauseAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__1__Impl"


    // $ANTLR start "rule__ValueClause__Group__2"
    // InternalQuickGUI.g:3025:1: rule__ValueClause__Group__2 : rule__ValueClause__Group__2__Impl rule__ValueClause__Group__3 ;
    public final void rule__ValueClause__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3029:1: ( rule__ValueClause__Group__2__Impl rule__ValueClause__Group__3 )
            // InternalQuickGUI.g:3030:2: rule__ValueClause__Group__2__Impl rule__ValueClause__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__ValueClause__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ValueClause__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__2"


    // $ANTLR start "rule__ValueClause__Group__2__Impl"
    // InternalQuickGUI.g:3037:1: rule__ValueClause__Group__2__Impl : ( ( rule__ValueClause__ValueAssignment_2 ) ) ;
    public final void rule__ValueClause__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3041:1: ( ( ( rule__ValueClause__ValueAssignment_2 ) ) )
            // InternalQuickGUI.g:3042:1: ( ( rule__ValueClause__ValueAssignment_2 ) )
            {
            // InternalQuickGUI.g:3042:1: ( ( rule__ValueClause__ValueAssignment_2 ) )
            // InternalQuickGUI.g:3043:2: ( rule__ValueClause__ValueAssignment_2 )
            {
             before(grammarAccess.getValueClauseAccess().getValueAssignment_2()); 
            // InternalQuickGUI.g:3044:2: ( rule__ValueClause__ValueAssignment_2 )
            // InternalQuickGUI.g:3044:3: rule__ValueClause__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ValueClause__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getValueClauseAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__2__Impl"


    // $ANTLR start "rule__ValueClause__Group__3"
    // InternalQuickGUI.g:3052:1: rule__ValueClause__Group__3 : rule__ValueClause__Group__3__Impl ;
    public final void rule__ValueClause__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3056:1: ( rule__ValueClause__Group__3__Impl )
            // InternalQuickGUI.g:3057:2: rule__ValueClause__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ValueClause__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__3"


    // $ANTLR start "rule__ValueClause__Group__3__Impl"
    // InternalQuickGUI.g:3063:1: rule__ValueClause__Group__3__Impl : ( ')' ) ;
    public final void rule__ValueClause__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3067:1: ( ( ')' ) )
            // InternalQuickGUI.g:3068:1: ( ')' )
            {
            // InternalQuickGUI.g:3068:1: ( ')' )
            // InternalQuickGUI.g:3069:2: ')'
            {
             before(grammarAccess.getValueClauseAccess().getRightParenthesisKeyword_3()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getValueClauseAccess().getRightParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__Group__3__Impl"


    // $ANTLR start "rule__Program__WindowAssignment"
    // InternalQuickGUI.g:3079:1: rule__Program__WindowAssignment : ( ruleWindow ) ;
    public final void rule__Program__WindowAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3083:1: ( ( ruleWindow ) )
            // InternalQuickGUI.g:3084:2: ( ruleWindow )
            {
            // InternalQuickGUI.g:3084:2: ( ruleWindow )
            // InternalQuickGUI.g:3085:3: ruleWindow
            {
             before(grammarAccess.getProgramAccess().getWindowWindowParserRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleWindow();

            state._fsp--;

             after(grammarAccess.getProgramAccess().getWindowWindowParserRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Program__WindowAssignment"


    // $ANTLR start "rule__Window__TitleAssignment_1"
    // InternalQuickGUI.g:3094:1: rule__Window__TitleAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Window__TitleAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3098:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3099:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3099:2: ( RULE_STRING )
            // InternalQuickGUI.g:3100:3: RULE_STRING
            {
             before(grammarAccess.getWindowAccess().getTitleSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getWindowAccess().getTitleSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__TitleAssignment_1"


    // $ANTLR start "rule__Window__SizeAssignment_2"
    // InternalQuickGUI.g:3109:1: rule__Window__SizeAssignment_2 : ( ruleSizeClause ) ;
    public final void rule__Window__SizeAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3113:1: ( ( ruleSizeClause ) )
            // InternalQuickGUI.g:3114:2: ( ruleSizeClause )
            {
            // InternalQuickGUI.g:3114:2: ( ruleSizeClause )
            // InternalQuickGUI.g:3115:3: ruleSizeClause
            {
             before(grammarAccess.getWindowAccess().getSizeSizeClauseParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleSizeClause();

            state._fsp--;

             after(grammarAccess.getWindowAccess().getSizeSizeClauseParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__SizeAssignment_2"


    // $ANTLR start "rule__Window__ElementsAssignment_4"
    // InternalQuickGUI.g:3124:1: rule__Window__ElementsAssignment_4 : ( ruleElement ) ;
    public final void rule__Window__ElementsAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3128:1: ( ( ruleElement ) )
            // InternalQuickGUI.g:3129:2: ( ruleElement )
            {
            // InternalQuickGUI.g:3129:2: ( ruleElement )
            // InternalQuickGUI.g:3130:3: ruleElement
            {
             before(grammarAccess.getWindowAccess().getElementsElementParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleElement();

            state._fsp--;

             after(grammarAccess.getWindowAccess().getElementsElementParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Window__ElementsAssignment_4"


    // $ANTLR start "rule__SizeClause__WidthAssignment_2"
    // InternalQuickGUI.g:3139:1: rule__SizeClause__WidthAssignment_2 : ( RULE_INT ) ;
    public final void rule__SizeClause__WidthAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3143:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3144:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3144:2: ( RULE_INT )
            // InternalQuickGUI.g:3145:3: RULE_INT
            {
             before(grammarAccess.getSizeClauseAccess().getWidthINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSizeClauseAccess().getWidthINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__WidthAssignment_2"


    // $ANTLR start "rule__SizeClause__HeightAssignment_4"
    // InternalQuickGUI.g:3154:1: rule__SizeClause__HeightAssignment_4 : ( RULE_INT ) ;
    public final void rule__SizeClause__HeightAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3158:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3159:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3159:2: ( RULE_INT )
            // InternalQuickGUI.g:3160:3: RULE_INT
            {
             before(grammarAccess.getSizeClauseAccess().getHeightINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSizeClauseAccess().getHeightINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizeClause__HeightAssignment_4"


    // $ANTLR start "rule__Label__TextAssignment_1"
    // InternalQuickGUI.g:3169:1: rule__Label__TextAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Label__TextAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3173:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3174:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3174:2: ( RULE_STRING )
            // InternalQuickGUI.g:3175:3: RULE_STRING
            {
             before(grammarAccess.getLabelAccess().getTextSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getLabelAccess().getTextSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Label__TextAssignment_1"


    // $ANTLR start "rule__Button__TextAssignment_1"
    // InternalQuickGUI.g:3184:1: rule__Button__TextAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Button__TextAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3188:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3189:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3189:2: ( RULE_STRING )
            // InternalQuickGUI.g:3190:3: RULE_STRING
            {
             before(grammarAccess.getButtonAccess().getTextSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getButtonAccess().getTextSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Button__TextAssignment_1"


    // $ANTLR start "rule__TextField__NameAssignment_1"
    // InternalQuickGUI.g:3199:1: rule__TextField__NameAssignment_1 : ( RULE_STRING ) ;
    public final void rule__TextField__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3203:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3204:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3204:2: ( RULE_STRING )
            // InternalQuickGUI.g:3205:3: RULE_STRING
            {
             before(grammarAccess.getTextFieldAccess().getNameSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getTextFieldAccess().getNameSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__NameAssignment_1"


    // $ANTLR start "rule__TextField__ColumnsAssignment_2"
    // InternalQuickGUI.g:3214:1: rule__TextField__ColumnsAssignment_2 : ( ruleColumnsClause ) ;
    public final void rule__TextField__ColumnsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3218:1: ( ( ruleColumnsClause ) )
            // InternalQuickGUI.g:3219:2: ( ruleColumnsClause )
            {
            // InternalQuickGUI.g:3219:2: ( ruleColumnsClause )
            // InternalQuickGUI.g:3220:3: ruleColumnsClause
            {
             before(grammarAccess.getTextFieldAccess().getColumnsColumnsClauseParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleColumnsClause();

            state._fsp--;

             after(grammarAccess.getTextFieldAccess().getColumnsColumnsClauseParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextField__ColumnsAssignment_2"


    // $ANTLR start "rule__TextArea__NameAssignment_1"
    // InternalQuickGUI.g:3229:1: rule__TextArea__NameAssignment_1 : ( RULE_STRING ) ;
    public final void rule__TextArea__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3233:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3234:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3234:2: ( RULE_STRING )
            // InternalQuickGUI.g:3235:3: RULE_STRING
            {
             before(grammarAccess.getTextAreaAccess().getNameSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getTextAreaAccess().getNameSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__NameAssignment_1"


    // $ANTLR start "rule__TextArea__RowsAssignment_2"
    // InternalQuickGUI.g:3244:1: rule__TextArea__RowsAssignment_2 : ( ruleRowsClause ) ;
    public final void rule__TextArea__RowsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3248:1: ( ( ruleRowsClause ) )
            // InternalQuickGUI.g:3249:2: ( ruleRowsClause )
            {
            // InternalQuickGUI.g:3249:2: ( ruleRowsClause )
            // InternalQuickGUI.g:3250:3: ruleRowsClause
            {
             before(grammarAccess.getTextAreaAccess().getRowsRowsClauseParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleRowsClause();

            state._fsp--;

             after(grammarAccess.getTextAreaAccess().getRowsRowsClauseParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__RowsAssignment_2"


    // $ANTLR start "rule__TextArea__ColsAssignment_3"
    // InternalQuickGUI.g:3259:1: rule__TextArea__ColsAssignment_3 : ( ruleColsClause ) ;
    public final void rule__TextArea__ColsAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3263:1: ( ( ruleColsClause ) )
            // InternalQuickGUI.g:3264:2: ( ruleColsClause )
            {
            // InternalQuickGUI.g:3264:2: ( ruleColsClause )
            // InternalQuickGUI.g:3265:3: ruleColsClause
            {
             before(grammarAccess.getTextAreaAccess().getColsColsClauseParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleColsClause();

            state._fsp--;

             after(grammarAccess.getTextAreaAccess().getColsColsClauseParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TextArea__ColsAssignment_3"


    // $ANTLR start "rule__CheckBox__TextAssignment_1"
    // InternalQuickGUI.g:3274:1: rule__CheckBox__TextAssignment_1 : ( RULE_STRING ) ;
    public final void rule__CheckBox__TextAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3278:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3279:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3279:2: ( RULE_STRING )
            // InternalQuickGUI.g:3280:3: RULE_STRING
            {
             before(grammarAccess.getCheckBoxAccess().getTextSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCheckBoxAccess().getTextSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CheckBox__TextAssignment_1"


    // $ANTLR start "rule__ComboBox__NameAssignment_1"
    // InternalQuickGUI.g:3289:1: rule__ComboBox__NameAssignment_1 : ( RULE_STRING ) ;
    public final void rule__ComboBox__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3293:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3294:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3294:2: ( RULE_STRING )
            // InternalQuickGUI.g:3295:3: RULE_STRING
            {
             before(grammarAccess.getComboBoxAccess().getNameSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getComboBoxAccess().getNameSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__NameAssignment_1"


    // $ANTLR start "rule__ComboBox__ItemsAssignment_2"
    // InternalQuickGUI.g:3304:1: rule__ComboBox__ItemsAssignment_2 : ( ruleItemsClause ) ;
    public final void rule__ComboBox__ItemsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3308:1: ( ( ruleItemsClause ) )
            // InternalQuickGUI.g:3309:2: ( ruleItemsClause )
            {
            // InternalQuickGUI.g:3309:2: ( ruleItemsClause )
            // InternalQuickGUI.g:3310:3: ruleItemsClause
            {
             before(grammarAccess.getComboBoxAccess().getItemsItemsClauseParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleItemsClause();

            state._fsp--;

             after(grammarAccess.getComboBoxAccess().getItemsItemsClauseParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ComboBox__ItemsAssignment_2"


    // $ANTLR start "rule__Slider__NameAssignment_1"
    // InternalQuickGUI.g:3319:1: rule__Slider__NameAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Slider__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3323:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3324:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3324:2: ( RULE_STRING )
            // InternalQuickGUI.g:3325:3: RULE_STRING
            {
             before(grammarAccess.getSliderAccess().getNameSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getSliderAccess().getNameSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__NameAssignment_1"


    // $ANTLR start "rule__Slider__RangeAssignment_2"
    // InternalQuickGUI.g:3334:1: rule__Slider__RangeAssignment_2 : ( ruleRangeClause ) ;
    public final void rule__Slider__RangeAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3338:1: ( ( ruleRangeClause ) )
            // InternalQuickGUI.g:3339:2: ( ruleRangeClause )
            {
            // InternalQuickGUI.g:3339:2: ( ruleRangeClause )
            // InternalQuickGUI.g:3340:3: ruleRangeClause
            {
             before(grammarAccess.getSliderAccess().getRangeRangeClauseParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleRangeClause();

            state._fsp--;

             after(grammarAccess.getSliderAccess().getRangeRangeClauseParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__RangeAssignment_2"


    // $ANTLR start "rule__Slider__ValueAssignment_3"
    // InternalQuickGUI.g:3349:1: rule__Slider__ValueAssignment_3 : ( ruleValueClause ) ;
    public final void rule__Slider__ValueAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3353:1: ( ( ruleValueClause ) )
            // InternalQuickGUI.g:3354:2: ( ruleValueClause )
            {
            // InternalQuickGUI.g:3354:2: ( ruleValueClause )
            // InternalQuickGUI.g:3355:3: ruleValueClause
            {
             before(grammarAccess.getSliderAccess().getValueValueClauseParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleValueClause();

            state._fsp--;

             after(grammarAccess.getSliderAccess().getValueValueClauseParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Slider__ValueAssignment_3"


    // $ANTLR start "rule__Panel__TitleAssignment_1"
    // InternalQuickGUI.g:3364:1: rule__Panel__TitleAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Panel__TitleAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3368:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3369:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3369:2: ( RULE_STRING )
            // InternalQuickGUI.g:3370:3: RULE_STRING
            {
             before(grammarAccess.getPanelAccess().getTitleSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getPanelAccess().getTitleSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__TitleAssignment_1"


    // $ANTLR start "rule__Panel__ElementsAssignment_3"
    // InternalQuickGUI.g:3379:1: rule__Panel__ElementsAssignment_3 : ( ruleElement ) ;
    public final void rule__Panel__ElementsAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3383:1: ( ( ruleElement ) )
            // InternalQuickGUI.g:3384:2: ( ruleElement )
            {
            // InternalQuickGUI.g:3384:2: ( ruleElement )
            // InternalQuickGUI.g:3385:3: ruleElement
            {
             before(grammarAccess.getPanelAccess().getElementsElementParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleElement();

            state._fsp--;

             after(grammarAccess.getPanelAccess().getElementsElementParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Panel__ElementsAssignment_3"


    // $ANTLR start "rule__WhenRule__TargetAssignment_1"
    // InternalQuickGUI.g:3394:1: rule__WhenRule__TargetAssignment_1 : ( RULE_STRING ) ;
    public final void rule__WhenRule__TargetAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3398:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3399:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3399:2: ( RULE_STRING )
            // InternalQuickGUI.g:3400:3: RULE_STRING
            {
             before(grammarAccess.getWhenRuleAccess().getTargetSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getWhenRuleAccess().getTargetSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__TargetAssignment_1"


    // $ANTLR start "rule__WhenRule__ClassifyAssignment_4"
    // InternalQuickGUI.g:3409:1: rule__WhenRule__ClassifyAssignment_4 : ( ruleClassifyBlock ) ;
    public final void rule__WhenRule__ClassifyAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3413:1: ( ( ruleClassifyBlock ) )
            // InternalQuickGUI.g:3414:2: ( ruleClassifyBlock )
            {
            // InternalQuickGUI.g:3414:2: ( ruleClassifyBlock )
            // InternalQuickGUI.g:3415:3: ruleClassifyBlock
            {
             before(grammarAccess.getWhenRuleAccess().getClassifyClassifyBlockParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleClassifyBlock();

            state._fsp--;

             after(grammarAccess.getWhenRuleAccess().getClassifyClassifyBlockParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__ClassifyAssignment_4"


    // $ANTLR start "rule__WhenRule__OnBlocksAssignment_5"
    // InternalQuickGUI.g:3424:1: rule__WhenRule__OnBlocksAssignment_5 : ( ruleOnBlock ) ;
    public final void rule__WhenRule__OnBlocksAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3428:1: ( ( ruleOnBlock ) )
            // InternalQuickGUI.g:3429:2: ( ruleOnBlock )
            {
            // InternalQuickGUI.g:3429:2: ( ruleOnBlock )
            // InternalQuickGUI.g:3430:3: ruleOnBlock
            {
             before(grammarAccess.getWhenRuleAccess().getOnBlocksOnBlockParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleOnBlock();

            state._fsp--;

             after(grammarAccess.getWhenRuleAccess().getOnBlocksOnBlockParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WhenRule__OnBlocksAssignment_5"


    // $ANTLR start "rule__ClassifyBlock__EntriesAssignment_2"
    // InternalQuickGUI.g:3439:1: rule__ClassifyBlock__EntriesAssignment_2 : ( ruleClassifyEntry ) ;
    public final void rule__ClassifyBlock__EntriesAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3443:1: ( ( ruleClassifyEntry ) )
            // InternalQuickGUI.g:3444:2: ( ruleClassifyEntry )
            {
            // InternalQuickGUI.g:3444:2: ( ruleClassifyEntry )
            // InternalQuickGUI.g:3445:3: ruleClassifyEntry
            {
             before(grammarAccess.getClassifyBlockAccess().getEntriesClassifyEntryParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleClassifyEntry();

            state._fsp--;

             after(grammarAccess.getClassifyBlockAccess().getEntriesClassifyEntryParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyBlock__EntriesAssignment_2"


    // $ANTLR start "rule__ClassifyEntry__RangeAssignment_0"
    // InternalQuickGUI.g:3454:1: rule__ClassifyEntry__RangeAssignment_0 : ( ruleRangeClause ) ;
    public final void rule__ClassifyEntry__RangeAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3458:1: ( ( ruleRangeClause ) )
            // InternalQuickGUI.g:3459:2: ( ruleRangeClause )
            {
            // InternalQuickGUI.g:3459:2: ( ruleRangeClause )
            // InternalQuickGUI.g:3460:3: ruleRangeClause
            {
             before(grammarAccess.getClassifyEntryAccess().getRangeRangeClauseParserRuleCall_0_0()); 
            pushFollow(FOLLOW_2);
            ruleRangeClause();

            state._fsp--;

             after(grammarAccess.getClassifyEntryAccess().getRangeRangeClauseParserRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__RangeAssignment_0"


    // $ANTLR start "rule__ClassifyEntry__CategoryAssignment_2"
    // InternalQuickGUI.g:3469:1: rule__ClassifyEntry__CategoryAssignment_2 : ( RULE_STRING ) ;
    public final void rule__ClassifyEntry__CategoryAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3473:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3474:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3474:2: ( RULE_STRING )
            // InternalQuickGUI.g:3475:3: RULE_STRING
            {
             before(grammarAccess.getClassifyEntryAccess().getCategorySTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getClassifyEntryAccess().getCategorySTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ClassifyEntry__CategoryAssignment_2"


    // $ANTLR start "rule__OnBlock__CategoryAssignment_1"
    // InternalQuickGUI.g:3484:1: rule__OnBlock__CategoryAssignment_1 : ( RULE_STRING ) ;
    public final void rule__OnBlock__CategoryAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3488:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3489:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3489:2: ( RULE_STRING )
            // InternalQuickGUI.g:3490:3: RULE_STRING
            {
             before(grammarAccess.getOnBlockAccess().getCategorySTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getOnBlockAccess().getCategorySTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__CategoryAssignment_1"


    // $ANTLR start "rule__OnBlock__ElementsAssignment_4"
    // InternalQuickGUI.g:3499:1: rule__OnBlock__ElementsAssignment_4 : ( ruleElement ) ;
    public final void rule__OnBlock__ElementsAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3503:1: ( ( ruleElement ) )
            // InternalQuickGUI.g:3504:2: ( ruleElement )
            {
            // InternalQuickGUI.g:3504:2: ( ruleElement )
            // InternalQuickGUI.g:3505:3: ruleElement
            {
             before(grammarAccess.getOnBlockAccess().getElementsElementParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleElement();

            state._fsp--;

             after(grammarAccess.getOnBlockAccess().getElementsElementParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OnBlock__ElementsAssignment_4"


    // $ANTLR start "rule__ColumnsClause__ValueAssignment_2"
    // InternalQuickGUI.g:3514:1: rule__ColumnsClause__ValueAssignment_2 : ( RULE_INT ) ;
    public final void rule__ColumnsClause__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3518:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3519:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3519:2: ( RULE_INT )
            // InternalQuickGUI.g:3520:3: RULE_INT
            {
             before(grammarAccess.getColumnsClauseAccess().getValueINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getColumnsClauseAccess().getValueINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnsClause__ValueAssignment_2"


    // $ANTLR start "rule__RowsClause__ValueAssignment_2"
    // InternalQuickGUI.g:3529:1: rule__RowsClause__ValueAssignment_2 : ( RULE_INT ) ;
    public final void rule__RowsClause__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3533:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3534:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3534:2: ( RULE_INT )
            // InternalQuickGUI.g:3535:3: RULE_INT
            {
             before(grammarAccess.getRowsClauseAccess().getValueINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getRowsClauseAccess().getValueINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RowsClause__ValueAssignment_2"


    // $ANTLR start "rule__ColsClause__ValueAssignment_2"
    // InternalQuickGUI.g:3544:1: rule__ColsClause__ValueAssignment_2 : ( RULE_INT ) ;
    public final void rule__ColsClause__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3548:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3549:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3549:2: ( RULE_INT )
            // InternalQuickGUI.g:3550:3: RULE_INT
            {
             before(grammarAccess.getColsClauseAccess().getValueINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getColsClauseAccess().getValueINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColsClause__ValueAssignment_2"


    // $ANTLR start "rule__ItemsClause__ItemsAssignment_2"
    // InternalQuickGUI.g:3559:1: rule__ItemsClause__ItemsAssignment_2 : ( RULE_STRING ) ;
    public final void rule__ItemsClause__ItemsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3563:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3564:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3564:2: ( RULE_STRING )
            // InternalQuickGUI.g:3565:3: RULE_STRING
            {
             before(grammarAccess.getItemsClauseAccess().getItemsSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getItemsClauseAccess().getItemsSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__ItemsAssignment_2"


    // $ANTLR start "rule__ItemsClause__ItemsAssignment_3_1"
    // InternalQuickGUI.g:3574:1: rule__ItemsClause__ItemsAssignment_3_1 : ( RULE_STRING ) ;
    public final void rule__ItemsClause__ItemsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3578:1: ( ( RULE_STRING ) )
            // InternalQuickGUI.g:3579:2: ( RULE_STRING )
            {
            // InternalQuickGUI.g:3579:2: ( RULE_STRING )
            // InternalQuickGUI.g:3580:3: RULE_STRING
            {
             before(grammarAccess.getItemsClauseAccess().getItemsSTRINGTerminalRuleCall_3_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getItemsClauseAccess().getItemsSTRINGTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ItemsClause__ItemsAssignment_3_1"


    // $ANTLR start "rule__RangeClause__MinAssignment_2"
    // InternalQuickGUI.g:3589:1: rule__RangeClause__MinAssignment_2 : ( RULE_INT ) ;
    public final void rule__RangeClause__MinAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3593:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3594:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3594:2: ( RULE_INT )
            // InternalQuickGUI.g:3595:3: RULE_INT
            {
             before(grammarAccess.getRangeClauseAccess().getMinINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getRangeClauseAccess().getMinINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__MinAssignment_2"


    // $ANTLR start "rule__RangeClause__MaxAssignment_4"
    // InternalQuickGUI.g:3604:1: rule__RangeClause__MaxAssignment_4 : ( RULE_INT ) ;
    public final void rule__RangeClause__MaxAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3608:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3609:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3609:2: ( RULE_INT )
            // InternalQuickGUI.g:3610:3: RULE_INT
            {
             before(grammarAccess.getRangeClauseAccess().getMaxINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getRangeClauseAccess().getMaxINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RangeClause__MaxAssignment_4"


    // $ANTLR start "rule__ValueClause__ValueAssignment_2"
    // InternalQuickGUI.g:3619:1: rule__ValueClause__ValueAssignment_2 : ( RULE_INT ) ;
    public final void rule__ValueClause__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalQuickGUI.g:3623:1: ( ( RULE_INT ) )
            // InternalQuickGUI.g:3624:2: ( RULE_INT )
            {
            // InternalQuickGUI.g:3624:2: ( RULE_INT )
            // InternalQuickGUI.g:3625:3: RULE_INT
            {
             before(grammarAccess.getValueClauseAccess().getValueINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getValueClauseAccess().getValueINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ValueClause__ValueAssignment_2"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000005000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x000000000FFC2000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x000000000FFC0002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000C00000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000080002000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000080000002L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000002000000002L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000000030000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000000010002L});

}