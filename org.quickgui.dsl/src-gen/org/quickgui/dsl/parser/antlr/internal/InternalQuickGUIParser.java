package org.quickgui.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.quickgui.dsl.services.QuickGUIGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalQuickGUIParser extends AbstractInternalAntlrParser {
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

        public InternalQuickGUIParser(TokenStream input, QuickGUIGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Program";
       	}

       	@Override
       	protected QuickGUIGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleProgram"
    // InternalQuickGUI.g:64:1: entryRuleProgram returns [EObject current=null] : iv_ruleProgram= ruleProgram EOF ;
    public final EObject entryRuleProgram() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleProgram = null;


        try {
            // InternalQuickGUI.g:64:48: (iv_ruleProgram= ruleProgram EOF )
            // InternalQuickGUI.g:65:2: iv_ruleProgram= ruleProgram EOF
            {
             newCompositeNode(grammarAccess.getProgramRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleProgram=ruleProgram();

            state._fsp--;

             current =iv_ruleProgram; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleProgram"


    // $ANTLR start "ruleProgram"
    // InternalQuickGUI.g:71:1: ruleProgram returns [EObject current=null] : ( (lv_window_0_0= ruleWindow ) ) ;
    public final EObject ruleProgram() throws RecognitionException {
        EObject current = null;

        EObject lv_window_0_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:77:2: ( ( (lv_window_0_0= ruleWindow ) ) )
            // InternalQuickGUI.g:78:2: ( (lv_window_0_0= ruleWindow ) )
            {
            // InternalQuickGUI.g:78:2: ( (lv_window_0_0= ruleWindow ) )
            // InternalQuickGUI.g:79:3: (lv_window_0_0= ruleWindow )
            {
            // InternalQuickGUI.g:79:3: (lv_window_0_0= ruleWindow )
            // InternalQuickGUI.g:80:4: lv_window_0_0= ruleWindow
            {

            				newCompositeNode(grammarAccess.getProgramAccess().getWindowWindowParserRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_window_0_0=ruleWindow();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getProgramRule());
            				}
            				set(
            					current,
            					"window",
            					lv_window_0_0,
            					"org.quickgui.dsl.QuickGUI.Window");
            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleProgram"


    // $ANTLR start "entryRuleWindow"
    // InternalQuickGUI.g:100:1: entryRuleWindow returns [EObject current=null] : iv_ruleWindow= ruleWindow EOF ;
    public final EObject entryRuleWindow() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWindow = null;


        try {
            // InternalQuickGUI.g:100:47: (iv_ruleWindow= ruleWindow EOF )
            // InternalQuickGUI.g:101:2: iv_ruleWindow= ruleWindow EOF
            {
             newCompositeNode(grammarAccess.getWindowRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWindow=ruleWindow();

            state._fsp--;

             current =iv_ruleWindow; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleWindow"


    // $ANTLR start "ruleWindow"
    // InternalQuickGUI.g:107:1: ruleWindow returns [EObject current=null] : (otherlv_0= 'window' ( (lv_title_1_0= RULE_STRING ) ) ( (lv_size_2_0= ruleSizeClause ) )? otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' ) ;
    public final EObject ruleWindow() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_title_1_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_size_2_0 = null;

        EObject lv_elements_4_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:113:2: ( (otherlv_0= 'window' ( (lv_title_1_0= RULE_STRING ) ) ( (lv_size_2_0= ruleSizeClause ) )? otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' ) )
            // InternalQuickGUI.g:114:2: (otherlv_0= 'window' ( (lv_title_1_0= RULE_STRING ) ) ( (lv_size_2_0= ruleSizeClause ) )? otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' )
            {
            // InternalQuickGUI.g:114:2: (otherlv_0= 'window' ( (lv_title_1_0= RULE_STRING ) ) ( (lv_size_2_0= ruleSizeClause ) )? otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' )
            // InternalQuickGUI.g:115:3: otherlv_0= 'window' ( (lv_title_1_0= RULE_STRING ) ) ( (lv_size_2_0= ruleSizeClause ) )? otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getWindowAccess().getWindowKeyword_0());
            		
            // InternalQuickGUI.g:119:3: ( (lv_title_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:120:4: (lv_title_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:120:4: (lv_title_1_0= RULE_STRING )
            // InternalQuickGUI.g:121:5: lv_title_1_0= RULE_STRING
            {
            lv_title_1_0=(Token)match(input,RULE_STRING,FOLLOW_4); 

            					newLeafNode(lv_title_1_0, grammarAccess.getWindowAccess().getTitleSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getWindowRule());
            					}
            					setWithLastConsumed(
            						current,
            						"title",
            						lv_title_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalQuickGUI.g:137:3: ( (lv_size_2_0= ruleSizeClause ) )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==14) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // InternalQuickGUI.g:138:4: (lv_size_2_0= ruleSizeClause )
                    {
                    // InternalQuickGUI.g:138:4: (lv_size_2_0= ruleSizeClause )
                    // InternalQuickGUI.g:139:5: lv_size_2_0= ruleSizeClause
                    {

                    					newCompositeNode(grammarAccess.getWindowAccess().getSizeSizeClauseParserRuleCall_2_0());
                    				
                    pushFollow(FOLLOW_5);
                    lv_size_2_0=ruleSizeClause();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getWindowRule());
                    					}
                    					set(
                    						current,
                    						"size",
                    						lv_size_2_0,
                    						"org.quickgui.dsl.QuickGUI.SizeClause");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            otherlv_3=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getWindowAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalQuickGUI.g:160:3: ( (lv_elements_4_0= ruleElement ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( ((LA2_0>=18 && LA2_0<=27)) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalQuickGUI.g:161:4: (lv_elements_4_0= ruleElement )
            	    {
            	    // InternalQuickGUI.g:161:4: (lv_elements_4_0= ruleElement )
            	    // InternalQuickGUI.g:162:5: lv_elements_4_0= ruleElement
            	    {

            	    					newCompositeNode(grammarAccess.getWindowAccess().getElementsElementParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_elements_4_0=ruleElement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getWindowRule());
            	    					}
            	    					add(
            	    						current,
            	    						"elements",
            	    						lv_elements_4_0,
            	    						"org.quickgui.dsl.QuickGUI.Element");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            otherlv_5=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getWindowAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleWindow"


    // $ANTLR start "entryRuleSizeClause"
    // InternalQuickGUI.g:187:1: entryRuleSizeClause returns [EObject current=null] : iv_ruleSizeClause= ruleSizeClause EOF ;
    public final EObject entryRuleSizeClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSizeClause = null;


        try {
            // InternalQuickGUI.g:187:51: (iv_ruleSizeClause= ruleSizeClause EOF )
            // InternalQuickGUI.g:188:2: iv_ruleSizeClause= ruleSizeClause EOF
            {
             newCompositeNode(grammarAccess.getSizeClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSizeClause=ruleSizeClause();

            state._fsp--;

             current =iv_ruleSizeClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSizeClause"


    // $ANTLR start "ruleSizeClause"
    // InternalQuickGUI.g:194:1: ruleSizeClause returns [EObject current=null] : (otherlv_0= 'size' otherlv_1= '(' ( (lv_width_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_height_4_0= RULE_INT ) ) otherlv_5= ')' ) ;
    public final EObject ruleSizeClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_width_2_0=null;
        Token otherlv_3=null;
        Token lv_height_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:200:2: ( (otherlv_0= 'size' otherlv_1= '(' ( (lv_width_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_height_4_0= RULE_INT ) ) otherlv_5= ')' ) )
            // InternalQuickGUI.g:201:2: (otherlv_0= 'size' otherlv_1= '(' ( (lv_width_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_height_4_0= RULE_INT ) ) otherlv_5= ')' )
            {
            // InternalQuickGUI.g:201:2: (otherlv_0= 'size' otherlv_1= '(' ( (lv_width_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_height_4_0= RULE_INT ) ) otherlv_5= ')' )
            // InternalQuickGUI.g:202:3: otherlv_0= 'size' otherlv_1= '(' ( (lv_width_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_height_4_0= RULE_INT ) ) otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,14,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getSizeClauseAccess().getSizeKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getSizeClauseAccess().getLeftParenthesisKeyword_1());
            		
            // InternalQuickGUI.g:210:3: ( (lv_width_2_0= RULE_INT ) )
            // InternalQuickGUI.g:211:4: (lv_width_2_0= RULE_INT )
            {
            // InternalQuickGUI.g:211:4: (lv_width_2_0= RULE_INT )
            // InternalQuickGUI.g:212:5: lv_width_2_0= RULE_INT
            {
            lv_width_2_0=(Token)match(input,RULE_INT,FOLLOW_9); 

            					newLeafNode(lv_width_2_0, grammarAccess.getSizeClauseAccess().getWidthINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSizeClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"width",
            						lv_width_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getSizeClauseAccess().getCommaKeyword_3());
            		
            // InternalQuickGUI.g:232:3: ( (lv_height_4_0= RULE_INT ) )
            // InternalQuickGUI.g:233:4: (lv_height_4_0= RULE_INT )
            {
            // InternalQuickGUI.g:233:4: (lv_height_4_0= RULE_INT )
            // InternalQuickGUI.g:234:5: lv_height_4_0= RULE_INT
            {
            lv_height_4_0=(Token)match(input,RULE_INT,FOLLOW_10); 

            					newLeafNode(lv_height_4_0, grammarAccess.getSizeClauseAccess().getHeightINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSizeClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"height",
            						lv_height_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getSizeClauseAccess().getRightParenthesisKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSizeClause"


    // $ANTLR start "entryRuleElement"
    // InternalQuickGUI.g:258:1: entryRuleElement returns [EObject current=null] : iv_ruleElement= ruleElement EOF ;
    public final EObject entryRuleElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleElement = null;


        try {
            // InternalQuickGUI.g:258:48: (iv_ruleElement= ruleElement EOF )
            // InternalQuickGUI.g:259:2: iv_ruleElement= ruleElement EOF
            {
             newCompositeNode(grammarAccess.getElementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleElement=ruleElement();

            state._fsp--;

             current =iv_ruleElement; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleElement"


    // $ANTLR start "ruleElement"
    // InternalQuickGUI.g:265:1: ruleElement returns [EObject current=null] : (this_Label_0= ruleLabel | this_Button_1= ruleButton | this_TextField_2= ruleTextField | this_TextArea_3= ruleTextArea | this_CheckBox_4= ruleCheckBox | this_ComboBox_5= ruleComboBox | this_Slider_6= ruleSlider | this_Separator_7= ruleSeparator | this_Panel_8= rulePanel | this_WhenRule_9= ruleWhenRule ) ;
    public final EObject ruleElement() throws RecognitionException {
        EObject current = null;

        EObject this_Label_0 = null;

        EObject this_Button_1 = null;

        EObject this_TextField_2 = null;

        EObject this_TextArea_3 = null;

        EObject this_CheckBox_4 = null;

        EObject this_ComboBox_5 = null;

        EObject this_Slider_6 = null;

        EObject this_Separator_7 = null;

        EObject this_Panel_8 = null;

        EObject this_WhenRule_9 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:271:2: ( (this_Label_0= ruleLabel | this_Button_1= ruleButton | this_TextField_2= ruleTextField | this_TextArea_3= ruleTextArea | this_CheckBox_4= ruleCheckBox | this_ComboBox_5= ruleComboBox | this_Slider_6= ruleSlider | this_Separator_7= ruleSeparator | this_Panel_8= rulePanel | this_WhenRule_9= ruleWhenRule ) )
            // InternalQuickGUI.g:272:2: (this_Label_0= ruleLabel | this_Button_1= ruleButton | this_TextField_2= ruleTextField | this_TextArea_3= ruleTextArea | this_CheckBox_4= ruleCheckBox | this_ComboBox_5= ruleComboBox | this_Slider_6= ruleSlider | this_Separator_7= ruleSeparator | this_Panel_8= rulePanel | this_WhenRule_9= ruleWhenRule )
            {
            // InternalQuickGUI.g:272:2: (this_Label_0= ruleLabel | this_Button_1= ruleButton | this_TextField_2= ruleTextField | this_TextArea_3= ruleTextArea | this_CheckBox_4= ruleCheckBox | this_ComboBox_5= ruleComboBox | this_Slider_6= ruleSlider | this_Separator_7= ruleSeparator | this_Panel_8= rulePanel | this_WhenRule_9= ruleWhenRule )
            int alt3=10;
            switch ( input.LA(1) ) {
            case 18:
                {
                alt3=1;
                }
                break;
            case 19:
                {
                alt3=2;
                }
                break;
            case 20:
                {
                alt3=3;
                }
                break;
            case 21:
                {
                alt3=4;
                }
                break;
            case 22:
                {
                alt3=5;
                }
                break;
            case 23:
                {
                alt3=6;
                }
                break;
            case 24:
                {
                alt3=7;
                }
                break;
            case 25:
                {
                alt3=8;
                }
                break;
            case 26:
                {
                alt3=9;
                }
                break;
            case 27:
                {
                alt3=10;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalQuickGUI.g:273:3: this_Label_0= ruleLabel
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getLabelParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Label_0=ruleLabel();

                    state._fsp--;


                    			current = this_Label_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalQuickGUI.g:282:3: this_Button_1= ruleButton
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getButtonParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Button_1=ruleButton();

                    state._fsp--;


                    			current = this_Button_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalQuickGUI.g:291:3: this_TextField_2= ruleTextField
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getTextFieldParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_TextField_2=ruleTextField();

                    state._fsp--;


                    			current = this_TextField_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalQuickGUI.g:300:3: this_TextArea_3= ruleTextArea
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getTextAreaParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_TextArea_3=ruleTextArea();

                    state._fsp--;


                    			current = this_TextArea_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalQuickGUI.g:309:3: this_CheckBox_4= ruleCheckBox
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCheckBoxParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_CheckBox_4=ruleCheckBox();

                    state._fsp--;


                    			current = this_CheckBox_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalQuickGUI.g:318:3: this_ComboBox_5= ruleComboBox
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getComboBoxParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_ComboBox_5=ruleComboBox();

                    state._fsp--;


                    			current = this_ComboBox_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalQuickGUI.g:327:3: this_Slider_6= ruleSlider
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getSliderParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_Slider_6=ruleSlider();

                    state._fsp--;


                    			current = this_Slider_6;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 8 :
                    // InternalQuickGUI.g:336:3: this_Separator_7= ruleSeparator
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getSeparatorParserRuleCall_7());
                    		
                    pushFollow(FOLLOW_2);
                    this_Separator_7=ruleSeparator();

                    state._fsp--;


                    			current = this_Separator_7;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 9 :
                    // InternalQuickGUI.g:345:3: this_Panel_8= rulePanel
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getPanelParserRuleCall_8());
                    		
                    pushFollow(FOLLOW_2);
                    this_Panel_8=rulePanel();

                    state._fsp--;


                    			current = this_Panel_8;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 10 :
                    // InternalQuickGUI.g:354:3: this_WhenRule_9= ruleWhenRule
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getWhenRuleParserRuleCall_9());
                    		
                    pushFollow(FOLLOW_2);
                    this_WhenRule_9=ruleWhenRule();

                    state._fsp--;


                    			current = this_WhenRule_9;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleElement"


    // $ANTLR start "entryRuleLabel"
    // InternalQuickGUI.g:366:1: entryRuleLabel returns [EObject current=null] : iv_ruleLabel= ruleLabel EOF ;
    public final EObject entryRuleLabel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLabel = null;


        try {
            // InternalQuickGUI.g:366:46: (iv_ruleLabel= ruleLabel EOF )
            // InternalQuickGUI.g:367:2: iv_ruleLabel= ruleLabel EOF
            {
             newCompositeNode(grammarAccess.getLabelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLabel=ruleLabel();

            state._fsp--;

             current =iv_ruleLabel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLabel"


    // $ANTLR start "ruleLabel"
    // InternalQuickGUI.g:373:1: ruleLabel returns [EObject current=null] : (otherlv_0= 'label' ( (lv_text_1_0= RULE_STRING ) ) ) ;
    public final EObject ruleLabel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_text_1_0=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:379:2: ( (otherlv_0= 'label' ( (lv_text_1_0= RULE_STRING ) ) ) )
            // InternalQuickGUI.g:380:2: (otherlv_0= 'label' ( (lv_text_1_0= RULE_STRING ) ) )
            {
            // InternalQuickGUI.g:380:2: (otherlv_0= 'label' ( (lv_text_1_0= RULE_STRING ) ) )
            // InternalQuickGUI.g:381:3: otherlv_0= 'label' ( (lv_text_1_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,18,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getLabelAccess().getLabelKeyword_0());
            		
            // InternalQuickGUI.g:385:3: ( (lv_text_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:386:4: (lv_text_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:386:4: (lv_text_1_0= RULE_STRING )
            // InternalQuickGUI.g:387:5: lv_text_1_0= RULE_STRING
            {
            lv_text_1_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_text_1_0, grammarAccess.getLabelAccess().getTextSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLabelRule());
            					}
            					setWithLastConsumed(
            						current,
            						"text",
            						lv_text_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLabel"


    // $ANTLR start "entryRuleButton"
    // InternalQuickGUI.g:407:1: entryRuleButton returns [EObject current=null] : iv_ruleButton= ruleButton EOF ;
    public final EObject entryRuleButton() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleButton = null;


        try {
            // InternalQuickGUI.g:407:47: (iv_ruleButton= ruleButton EOF )
            // InternalQuickGUI.g:408:2: iv_ruleButton= ruleButton EOF
            {
             newCompositeNode(grammarAccess.getButtonRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleButton=ruleButton();

            state._fsp--;

             current =iv_ruleButton; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleButton"


    // $ANTLR start "ruleButton"
    // InternalQuickGUI.g:414:1: ruleButton returns [EObject current=null] : (otherlv_0= 'button' ( (lv_text_1_0= RULE_STRING ) ) ) ;
    public final EObject ruleButton() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_text_1_0=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:420:2: ( (otherlv_0= 'button' ( (lv_text_1_0= RULE_STRING ) ) ) )
            // InternalQuickGUI.g:421:2: (otherlv_0= 'button' ( (lv_text_1_0= RULE_STRING ) ) )
            {
            // InternalQuickGUI.g:421:2: (otherlv_0= 'button' ( (lv_text_1_0= RULE_STRING ) ) )
            // InternalQuickGUI.g:422:3: otherlv_0= 'button' ( (lv_text_1_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,19,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getButtonAccess().getButtonKeyword_0());
            		
            // InternalQuickGUI.g:426:3: ( (lv_text_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:427:4: (lv_text_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:427:4: (lv_text_1_0= RULE_STRING )
            // InternalQuickGUI.g:428:5: lv_text_1_0= RULE_STRING
            {
            lv_text_1_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_text_1_0, grammarAccess.getButtonAccess().getTextSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getButtonRule());
            					}
            					setWithLastConsumed(
            						current,
            						"text",
            						lv_text_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleButton"


    // $ANTLR start "entryRuleTextField"
    // InternalQuickGUI.g:448:1: entryRuleTextField returns [EObject current=null] : iv_ruleTextField= ruleTextField EOF ;
    public final EObject entryRuleTextField() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTextField = null;


        try {
            // InternalQuickGUI.g:448:50: (iv_ruleTextField= ruleTextField EOF )
            // InternalQuickGUI.g:449:2: iv_ruleTextField= ruleTextField EOF
            {
             newCompositeNode(grammarAccess.getTextFieldRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTextField=ruleTextField();

            state._fsp--;

             current =iv_ruleTextField; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTextField"


    // $ANTLR start "ruleTextField"
    // InternalQuickGUI.g:455:1: ruleTextField returns [EObject current=null] : (otherlv_0= 'textField' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_columns_2_0= ruleColumnsClause ) )? ) ;
    public final EObject ruleTextField() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        EObject lv_columns_2_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:461:2: ( (otherlv_0= 'textField' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_columns_2_0= ruleColumnsClause ) )? ) )
            // InternalQuickGUI.g:462:2: (otherlv_0= 'textField' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_columns_2_0= ruleColumnsClause ) )? )
            {
            // InternalQuickGUI.g:462:2: (otherlv_0= 'textField' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_columns_2_0= ruleColumnsClause ) )? )
            // InternalQuickGUI.g:463:3: otherlv_0= 'textField' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_columns_2_0= ruleColumnsClause ) )?
            {
            otherlv_0=(Token)match(input,20,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getTextFieldAccess().getTextFieldKeyword_0());
            		
            // InternalQuickGUI.g:467:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:468:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:468:4: (lv_name_1_0= RULE_STRING )
            // InternalQuickGUI.g:469:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_11); 

            					newLeafNode(lv_name_1_0, grammarAccess.getTextFieldAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTextFieldRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalQuickGUI.g:485:3: ( (lv_columns_2_0= ruleColumnsClause ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==33) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalQuickGUI.g:486:4: (lv_columns_2_0= ruleColumnsClause )
                    {
                    // InternalQuickGUI.g:486:4: (lv_columns_2_0= ruleColumnsClause )
                    // InternalQuickGUI.g:487:5: lv_columns_2_0= ruleColumnsClause
                    {

                    					newCompositeNode(grammarAccess.getTextFieldAccess().getColumnsColumnsClauseParserRuleCall_2_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_columns_2_0=ruleColumnsClause();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTextFieldRule());
                    					}
                    					set(
                    						current,
                    						"columns",
                    						lv_columns_2_0,
                    						"org.quickgui.dsl.QuickGUI.ColumnsClause");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTextField"


    // $ANTLR start "entryRuleTextArea"
    // InternalQuickGUI.g:508:1: entryRuleTextArea returns [EObject current=null] : iv_ruleTextArea= ruleTextArea EOF ;
    public final EObject entryRuleTextArea() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTextArea = null;


        try {
            // InternalQuickGUI.g:508:49: (iv_ruleTextArea= ruleTextArea EOF )
            // InternalQuickGUI.g:509:2: iv_ruleTextArea= ruleTextArea EOF
            {
             newCompositeNode(grammarAccess.getTextAreaRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTextArea=ruleTextArea();

            state._fsp--;

             current =iv_ruleTextArea; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTextArea"


    // $ANTLR start "ruleTextArea"
    // InternalQuickGUI.g:515:1: ruleTextArea returns [EObject current=null] : (otherlv_0= 'textArea' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_rows_2_0= ruleRowsClause ) )? ( (lv_cols_3_0= ruleColsClause ) )? ) ;
    public final EObject ruleTextArea() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        EObject lv_rows_2_0 = null;

        EObject lv_cols_3_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:521:2: ( (otherlv_0= 'textArea' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_rows_2_0= ruleRowsClause ) )? ( (lv_cols_3_0= ruleColsClause ) )? ) )
            // InternalQuickGUI.g:522:2: (otherlv_0= 'textArea' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_rows_2_0= ruleRowsClause ) )? ( (lv_cols_3_0= ruleColsClause ) )? )
            {
            // InternalQuickGUI.g:522:2: (otherlv_0= 'textArea' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_rows_2_0= ruleRowsClause ) )? ( (lv_cols_3_0= ruleColsClause ) )? )
            // InternalQuickGUI.g:523:3: otherlv_0= 'textArea' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_rows_2_0= ruleRowsClause ) )? ( (lv_cols_3_0= ruleColsClause ) )?
            {
            otherlv_0=(Token)match(input,21,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getTextAreaAccess().getTextAreaKeyword_0());
            		
            // InternalQuickGUI.g:527:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:528:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:528:4: (lv_name_1_0= RULE_STRING )
            // InternalQuickGUI.g:529:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_12); 

            					newLeafNode(lv_name_1_0, grammarAccess.getTextAreaAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTextAreaRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalQuickGUI.g:545:3: ( (lv_rows_2_0= ruleRowsClause ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==34) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalQuickGUI.g:546:4: (lv_rows_2_0= ruleRowsClause )
                    {
                    // InternalQuickGUI.g:546:4: (lv_rows_2_0= ruleRowsClause )
                    // InternalQuickGUI.g:547:5: lv_rows_2_0= ruleRowsClause
                    {

                    					newCompositeNode(grammarAccess.getTextAreaAccess().getRowsRowsClauseParserRuleCall_2_0());
                    				
                    pushFollow(FOLLOW_13);
                    lv_rows_2_0=ruleRowsClause();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTextAreaRule());
                    					}
                    					set(
                    						current,
                    						"rows",
                    						lv_rows_2_0,
                    						"org.quickgui.dsl.QuickGUI.RowsClause");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalQuickGUI.g:564:3: ( (lv_cols_3_0= ruleColsClause ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==35) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalQuickGUI.g:565:4: (lv_cols_3_0= ruleColsClause )
                    {
                    // InternalQuickGUI.g:565:4: (lv_cols_3_0= ruleColsClause )
                    // InternalQuickGUI.g:566:5: lv_cols_3_0= ruleColsClause
                    {

                    					newCompositeNode(grammarAccess.getTextAreaAccess().getColsColsClauseParserRuleCall_3_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_cols_3_0=ruleColsClause();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTextAreaRule());
                    					}
                    					set(
                    						current,
                    						"cols",
                    						lv_cols_3_0,
                    						"org.quickgui.dsl.QuickGUI.ColsClause");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTextArea"


    // $ANTLR start "entryRuleCheckBox"
    // InternalQuickGUI.g:587:1: entryRuleCheckBox returns [EObject current=null] : iv_ruleCheckBox= ruleCheckBox EOF ;
    public final EObject entryRuleCheckBox() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCheckBox = null;


        try {
            // InternalQuickGUI.g:587:49: (iv_ruleCheckBox= ruleCheckBox EOF )
            // InternalQuickGUI.g:588:2: iv_ruleCheckBox= ruleCheckBox EOF
            {
             newCompositeNode(grammarAccess.getCheckBoxRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCheckBox=ruleCheckBox();

            state._fsp--;

             current =iv_ruleCheckBox; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCheckBox"


    // $ANTLR start "ruleCheckBox"
    // InternalQuickGUI.g:594:1: ruleCheckBox returns [EObject current=null] : (otherlv_0= 'checkBox' ( (lv_text_1_0= RULE_STRING ) ) ) ;
    public final EObject ruleCheckBox() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_text_1_0=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:600:2: ( (otherlv_0= 'checkBox' ( (lv_text_1_0= RULE_STRING ) ) ) )
            // InternalQuickGUI.g:601:2: (otherlv_0= 'checkBox' ( (lv_text_1_0= RULE_STRING ) ) )
            {
            // InternalQuickGUI.g:601:2: (otherlv_0= 'checkBox' ( (lv_text_1_0= RULE_STRING ) ) )
            // InternalQuickGUI.g:602:3: otherlv_0= 'checkBox' ( (lv_text_1_0= RULE_STRING ) )
            {
            otherlv_0=(Token)match(input,22,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getCheckBoxAccess().getCheckBoxKeyword_0());
            		
            // InternalQuickGUI.g:606:3: ( (lv_text_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:607:4: (lv_text_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:607:4: (lv_text_1_0= RULE_STRING )
            // InternalQuickGUI.g:608:5: lv_text_1_0= RULE_STRING
            {
            lv_text_1_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_text_1_0, grammarAccess.getCheckBoxAccess().getTextSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCheckBoxRule());
            					}
            					setWithLastConsumed(
            						current,
            						"text",
            						lv_text_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCheckBox"


    // $ANTLR start "entryRuleComboBox"
    // InternalQuickGUI.g:628:1: entryRuleComboBox returns [EObject current=null] : iv_ruleComboBox= ruleComboBox EOF ;
    public final EObject entryRuleComboBox() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComboBox = null;


        try {
            // InternalQuickGUI.g:628:49: (iv_ruleComboBox= ruleComboBox EOF )
            // InternalQuickGUI.g:629:2: iv_ruleComboBox= ruleComboBox EOF
            {
             newCompositeNode(grammarAccess.getComboBoxRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComboBox=ruleComboBox();

            state._fsp--;

             current =iv_ruleComboBox; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComboBox"


    // $ANTLR start "ruleComboBox"
    // InternalQuickGUI.g:635:1: ruleComboBox returns [EObject current=null] : (otherlv_0= 'comboBox' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_items_2_0= ruleItemsClause ) ) ) ;
    public final EObject ruleComboBox() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        EObject lv_items_2_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:641:2: ( (otherlv_0= 'comboBox' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_items_2_0= ruleItemsClause ) ) ) )
            // InternalQuickGUI.g:642:2: (otherlv_0= 'comboBox' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_items_2_0= ruleItemsClause ) ) )
            {
            // InternalQuickGUI.g:642:2: (otherlv_0= 'comboBox' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_items_2_0= ruleItemsClause ) ) )
            // InternalQuickGUI.g:643:3: otherlv_0= 'comboBox' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_items_2_0= ruleItemsClause ) )
            {
            otherlv_0=(Token)match(input,23,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getComboBoxAccess().getComboBoxKeyword_0());
            		
            // InternalQuickGUI.g:647:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:648:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:648:4: (lv_name_1_0= RULE_STRING )
            // InternalQuickGUI.g:649:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

            					newLeafNode(lv_name_1_0, grammarAccess.getComboBoxAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getComboBoxRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalQuickGUI.g:665:3: ( (lv_items_2_0= ruleItemsClause ) )
            // InternalQuickGUI.g:666:4: (lv_items_2_0= ruleItemsClause )
            {
            // InternalQuickGUI.g:666:4: (lv_items_2_0= ruleItemsClause )
            // InternalQuickGUI.g:667:5: lv_items_2_0= ruleItemsClause
            {

            					newCompositeNode(grammarAccess.getComboBoxAccess().getItemsItemsClauseParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_items_2_0=ruleItemsClause();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComboBoxRule());
            					}
            					set(
            						current,
            						"items",
            						lv_items_2_0,
            						"org.quickgui.dsl.QuickGUI.ItemsClause");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComboBox"


    // $ANTLR start "entryRuleSlider"
    // InternalQuickGUI.g:688:1: entryRuleSlider returns [EObject current=null] : iv_ruleSlider= ruleSlider EOF ;
    public final EObject entryRuleSlider() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSlider = null;


        try {
            // InternalQuickGUI.g:688:47: (iv_ruleSlider= ruleSlider EOF )
            // InternalQuickGUI.g:689:2: iv_ruleSlider= ruleSlider EOF
            {
             newCompositeNode(grammarAccess.getSliderRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSlider=ruleSlider();

            state._fsp--;

             current =iv_ruleSlider; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSlider"


    // $ANTLR start "ruleSlider"
    // InternalQuickGUI.g:695:1: ruleSlider returns [EObject current=null] : (otherlv_0= 'slider' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_range_2_0= ruleRangeClause ) ) ( (lv_value_3_0= ruleValueClause ) ) ) ;
    public final EObject ruleSlider() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        EObject lv_range_2_0 = null;

        EObject lv_value_3_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:701:2: ( (otherlv_0= 'slider' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_range_2_0= ruleRangeClause ) ) ( (lv_value_3_0= ruleValueClause ) ) ) )
            // InternalQuickGUI.g:702:2: (otherlv_0= 'slider' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_range_2_0= ruleRangeClause ) ) ( (lv_value_3_0= ruleValueClause ) ) )
            {
            // InternalQuickGUI.g:702:2: (otherlv_0= 'slider' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_range_2_0= ruleRangeClause ) ) ( (lv_value_3_0= ruleValueClause ) ) )
            // InternalQuickGUI.g:703:3: otherlv_0= 'slider' ( (lv_name_1_0= RULE_STRING ) ) ( (lv_range_2_0= ruleRangeClause ) ) ( (lv_value_3_0= ruleValueClause ) )
            {
            otherlv_0=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getSliderAccess().getSliderKeyword_0());
            		
            // InternalQuickGUI.g:707:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:708:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:708:4: (lv_name_1_0= RULE_STRING )
            // InternalQuickGUI.g:709:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_15); 

            					newLeafNode(lv_name_1_0, grammarAccess.getSliderAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSliderRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalQuickGUI.g:725:3: ( (lv_range_2_0= ruleRangeClause ) )
            // InternalQuickGUI.g:726:4: (lv_range_2_0= ruleRangeClause )
            {
            // InternalQuickGUI.g:726:4: (lv_range_2_0= ruleRangeClause )
            // InternalQuickGUI.g:727:5: lv_range_2_0= ruleRangeClause
            {

            					newCompositeNode(grammarAccess.getSliderAccess().getRangeRangeClauseParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_16);
            lv_range_2_0=ruleRangeClause();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSliderRule());
            					}
            					set(
            						current,
            						"range",
            						lv_range_2_0,
            						"org.quickgui.dsl.QuickGUI.RangeClause");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalQuickGUI.g:744:3: ( (lv_value_3_0= ruleValueClause ) )
            // InternalQuickGUI.g:745:4: (lv_value_3_0= ruleValueClause )
            {
            // InternalQuickGUI.g:745:4: (lv_value_3_0= ruleValueClause )
            // InternalQuickGUI.g:746:5: lv_value_3_0= ruleValueClause
            {

            					newCompositeNode(grammarAccess.getSliderAccess().getValueValueClauseParserRuleCall_3_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_3_0=ruleValueClause();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSliderRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_3_0,
            						"org.quickgui.dsl.QuickGUI.ValueClause");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSlider"


    // $ANTLR start "entryRuleSeparator"
    // InternalQuickGUI.g:767:1: entryRuleSeparator returns [EObject current=null] : iv_ruleSeparator= ruleSeparator EOF ;
    public final EObject entryRuleSeparator() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSeparator = null;


        try {
            // InternalQuickGUI.g:767:50: (iv_ruleSeparator= ruleSeparator EOF )
            // InternalQuickGUI.g:768:2: iv_ruleSeparator= ruleSeparator EOF
            {
             newCompositeNode(grammarAccess.getSeparatorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSeparator=ruleSeparator();

            state._fsp--;

             current =iv_ruleSeparator; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSeparator"


    // $ANTLR start "ruleSeparator"
    // InternalQuickGUI.g:774:1: ruleSeparator returns [EObject current=null] : ( () otherlv_1= 'separator' ) ;
    public final EObject ruleSeparator() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:780:2: ( ( () otherlv_1= 'separator' ) )
            // InternalQuickGUI.g:781:2: ( () otherlv_1= 'separator' )
            {
            // InternalQuickGUI.g:781:2: ( () otherlv_1= 'separator' )
            // InternalQuickGUI.g:782:3: () otherlv_1= 'separator'
            {
            // InternalQuickGUI.g:782:3: ()
            // InternalQuickGUI.g:783:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getSeparatorAccess().getSeparatorAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,25,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getSeparatorAccess().getSeparatorKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSeparator"


    // $ANTLR start "entryRulePanel"
    // InternalQuickGUI.g:797:1: entryRulePanel returns [EObject current=null] : iv_rulePanel= rulePanel EOF ;
    public final EObject entryRulePanel() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePanel = null;


        try {
            // InternalQuickGUI.g:797:46: (iv_rulePanel= rulePanel EOF )
            // InternalQuickGUI.g:798:2: iv_rulePanel= rulePanel EOF
            {
             newCompositeNode(grammarAccess.getPanelRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePanel=rulePanel();

            state._fsp--;

             current =iv_rulePanel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePanel"


    // $ANTLR start "rulePanel"
    // InternalQuickGUI.g:804:1: rulePanel returns [EObject current=null] : (otherlv_0= 'panel' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' ) ;
    public final EObject rulePanel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_title_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_elements_3_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:810:2: ( (otherlv_0= 'panel' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' ) )
            // InternalQuickGUI.g:811:2: (otherlv_0= 'panel' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' )
            {
            // InternalQuickGUI.g:811:2: (otherlv_0= 'panel' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' )
            // InternalQuickGUI.g:812:3: otherlv_0= 'panel' ( (lv_title_1_0= RULE_STRING ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}'
            {
            otherlv_0=(Token)match(input,26,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getPanelAccess().getPanelKeyword_0());
            		
            // InternalQuickGUI.g:816:3: ( (lv_title_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:817:4: (lv_title_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:817:4: (lv_title_1_0= RULE_STRING )
            // InternalQuickGUI.g:818:5: lv_title_1_0= RULE_STRING
            {
            lv_title_1_0=(Token)match(input,RULE_STRING,FOLLOW_5); 

            					newLeafNode(lv_title_1_0, grammarAccess.getPanelAccess().getTitleSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPanelRule());
            					}
            					setWithLastConsumed(
            						current,
            						"title",
            						lv_title_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getPanelAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalQuickGUI.g:838:3: ( (lv_elements_3_0= ruleElement ) )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( ((LA7_0>=18 && LA7_0<=27)) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalQuickGUI.g:839:4: (lv_elements_3_0= ruleElement )
            	    {
            	    // InternalQuickGUI.g:839:4: (lv_elements_3_0= ruleElement )
            	    // InternalQuickGUI.g:840:5: lv_elements_3_0= ruleElement
            	    {

            	    					newCompositeNode(grammarAccess.getPanelAccess().getElementsElementParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_elements_3_0=ruleElement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getPanelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"elements",
            	    						lv_elements_3_0,
            	    						"org.quickgui.dsl.QuickGUI.Element");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            otherlv_4=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getPanelAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePanel"


    // $ANTLR start "entryRuleWhenRule"
    // InternalQuickGUI.g:865:1: entryRuleWhenRule returns [EObject current=null] : iv_ruleWhenRule= ruleWhenRule EOF ;
    public final EObject entryRuleWhenRule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWhenRule = null;


        try {
            // InternalQuickGUI.g:865:49: (iv_ruleWhenRule= ruleWhenRule EOF )
            // InternalQuickGUI.g:866:2: iv_ruleWhenRule= ruleWhenRule EOF
            {
             newCompositeNode(grammarAccess.getWhenRuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWhenRule=ruleWhenRule();

            state._fsp--;

             current =iv_ruleWhenRule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleWhenRule"


    // $ANTLR start "ruleWhenRule"
    // InternalQuickGUI.g:872:1: ruleWhenRule returns [EObject current=null] : (otherlv_0= 'when' ( (lv_target_1_0= RULE_STRING ) ) otherlv_2= 'changes' otherlv_3= '{' ( (lv_classify_4_0= ruleClassifyBlock ) ) ( (lv_onBlocks_5_0= ruleOnBlock ) )* otherlv_6= '}' ) ;
    public final EObject ruleWhenRule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_target_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_6=null;
        EObject lv_classify_4_0 = null;

        EObject lv_onBlocks_5_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:878:2: ( (otherlv_0= 'when' ( (lv_target_1_0= RULE_STRING ) ) otherlv_2= 'changes' otherlv_3= '{' ( (lv_classify_4_0= ruleClassifyBlock ) ) ( (lv_onBlocks_5_0= ruleOnBlock ) )* otherlv_6= '}' ) )
            // InternalQuickGUI.g:879:2: (otherlv_0= 'when' ( (lv_target_1_0= RULE_STRING ) ) otherlv_2= 'changes' otherlv_3= '{' ( (lv_classify_4_0= ruleClassifyBlock ) ) ( (lv_onBlocks_5_0= ruleOnBlock ) )* otherlv_6= '}' )
            {
            // InternalQuickGUI.g:879:2: (otherlv_0= 'when' ( (lv_target_1_0= RULE_STRING ) ) otherlv_2= 'changes' otherlv_3= '{' ( (lv_classify_4_0= ruleClassifyBlock ) ) ( (lv_onBlocks_5_0= ruleOnBlock ) )* otherlv_6= '}' )
            // InternalQuickGUI.g:880:3: otherlv_0= 'when' ( (lv_target_1_0= RULE_STRING ) ) otherlv_2= 'changes' otherlv_3= '{' ( (lv_classify_4_0= ruleClassifyBlock ) ) ( (lv_onBlocks_5_0= ruleOnBlock ) )* otherlv_6= '}'
            {
            otherlv_0=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getWhenRuleAccess().getWhenKeyword_0());
            		
            // InternalQuickGUI.g:884:3: ( (lv_target_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:885:4: (lv_target_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:885:4: (lv_target_1_0= RULE_STRING )
            // InternalQuickGUI.g:886:5: lv_target_1_0= RULE_STRING
            {
            lv_target_1_0=(Token)match(input,RULE_STRING,FOLLOW_17); 

            					newLeafNode(lv_target_1_0, grammarAccess.getWhenRuleAccess().getTargetSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getWhenRuleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"target",
            						lv_target_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,28,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getWhenRuleAccess().getChangesKeyword_2());
            		
            otherlv_3=(Token)match(input,12,FOLLOW_18); 

            			newLeafNode(otherlv_3, grammarAccess.getWhenRuleAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalQuickGUI.g:910:3: ( (lv_classify_4_0= ruleClassifyBlock ) )
            // InternalQuickGUI.g:911:4: (lv_classify_4_0= ruleClassifyBlock )
            {
            // InternalQuickGUI.g:911:4: (lv_classify_4_0= ruleClassifyBlock )
            // InternalQuickGUI.g:912:5: lv_classify_4_0= ruleClassifyBlock
            {

            					newCompositeNode(grammarAccess.getWhenRuleAccess().getClassifyClassifyBlockParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_19);
            lv_classify_4_0=ruleClassifyBlock();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getWhenRuleRule());
            					}
            					set(
            						current,
            						"classify",
            						lv_classify_4_0,
            						"org.quickgui.dsl.QuickGUI.ClassifyBlock");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalQuickGUI.g:929:3: ( (lv_onBlocks_5_0= ruleOnBlock ) )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==31) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalQuickGUI.g:930:4: (lv_onBlocks_5_0= ruleOnBlock )
            	    {
            	    // InternalQuickGUI.g:930:4: (lv_onBlocks_5_0= ruleOnBlock )
            	    // InternalQuickGUI.g:931:5: lv_onBlocks_5_0= ruleOnBlock
            	    {

            	    					newCompositeNode(grammarAccess.getWhenRuleAccess().getOnBlocksOnBlockParserRuleCall_5_0());
            	    				
            	    pushFollow(FOLLOW_19);
            	    lv_onBlocks_5_0=ruleOnBlock();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getWhenRuleRule());
            	    					}
            	    					add(
            	    						current,
            	    						"onBlocks",
            	    						lv_onBlocks_5_0,
            	    						"org.quickgui.dsl.QuickGUI.OnBlock");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

            otherlv_6=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getWhenRuleAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleWhenRule"


    // $ANTLR start "entryRuleClassifyBlock"
    // InternalQuickGUI.g:956:1: entryRuleClassifyBlock returns [EObject current=null] : iv_ruleClassifyBlock= ruleClassifyBlock EOF ;
    public final EObject entryRuleClassifyBlock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassifyBlock = null;


        try {
            // InternalQuickGUI.g:956:54: (iv_ruleClassifyBlock= ruleClassifyBlock EOF )
            // InternalQuickGUI.g:957:2: iv_ruleClassifyBlock= ruleClassifyBlock EOF
            {
             newCompositeNode(grammarAccess.getClassifyBlockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClassifyBlock=ruleClassifyBlock();

            state._fsp--;

             current =iv_ruleClassifyBlock; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassifyBlock"


    // $ANTLR start "ruleClassifyBlock"
    // InternalQuickGUI.g:963:1: ruleClassifyBlock returns [EObject current=null] : (otherlv_0= 'classify' otherlv_1= '{' ( (lv_entries_2_0= ruleClassifyEntry ) )+ otherlv_3= '}' ) ;
    public final EObject ruleClassifyBlock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject lv_entries_2_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:969:2: ( (otherlv_0= 'classify' otherlv_1= '{' ( (lv_entries_2_0= ruleClassifyEntry ) )+ otherlv_3= '}' ) )
            // InternalQuickGUI.g:970:2: (otherlv_0= 'classify' otherlv_1= '{' ( (lv_entries_2_0= ruleClassifyEntry ) )+ otherlv_3= '}' )
            {
            // InternalQuickGUI.g:970:2: (otherlv_0= 'classify' otherlv_1= '{' ( (lv_entries_2_0= ruleClassifyEntry ) )+ otherlv_3= '}' )
            // InternalQuickGUI.g:971:3: otherlv_0= 'classify' otherlv_1= '{' ( (lv_entries_2_0= ruleClassifyEntry ) )+ otherlv_3= '}'
            {
            otherlv_0=(Token)match(input,29,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getClassifyBlockAccess().getClassifyKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_15); 

            			newLeafNode(otherlv_1, grammarAccess.getClassifyBlockAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalQuickGUI.g:979:3: ( (lv_entries_2_0= ruleClassifyEntry ) )+
            int cnt9=0;
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==37) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalQuickGUI.g:980:4: (lv_entries_2_0= ruleClassifyEntry )
            	    {
            	    // InternalQuickGUI.g:980:4: (lv_entries_2_0= ruleClassifyEntry )
            	    // InternalQuickGUI.g:981:5: lv_entries_2_0= ruleClassifyEntry
            	    {

            	    					newCompositeNode(grammarAccess.getClassifyBlockAccess().getEntriesClassifyEntryParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_20);
            	    lv_entries_2_0=ruleClassifyEntry();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getClassifyBlockRule());
            	    					}
            	    					add(
            	    						current,
            	    						"entries",
            	    						lv_entries_2_0,
            	    						"org.quickgui.dsl.QuickGUI.ClassifyEntry");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt9 >= 1 ) break loop9;
                        EarlyExitException eee =
                            new EarlyExitException(9, input);
                        throw eee;
                }
                cnt9++;
            } while (true);

            otherlv_3=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getClassifyBlockAccess().getRightCurlyBracketKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassifyBlock"


    // $ANTLR start "entryRuleClassifyEntry"
    // InternalQuickGUI.g:1006:1: entryRuleClassifyEntry returns [EObject current=null] : iv_ruleClassifyEntry= ruleClassifyEntry EOF ;
    public final EObject entryRuleClassifyEntry() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassifyEntry = null;


        try {
            // InternalQuickGUI.g:1006:54: (iv_ruleClassifyEntry= ruleClassifyEntry EOF )
            // InternalQuickGUI.g:1007:2: iv_ruleClassifyEntry= ruleClassifyEntry EOF
            {
             newCompositeNode(grammarAccess.getClassifyEntryRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleClassifyEntry=ruleClassifyEntry();

            state._fsp--;

             current =iv_ruleClassifyEntry; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassifyEntry"


    // $ANTLR start "ruleClassifyEntry"
    // InternalQuickGUI.g:1013:1: ruleClassifyEntry returns [EObject current=null] : ( ( (lv_range_0_0= ruleRangeClause ) ) otherlv_1= '->' ( (lv_category_2_0= RULE_STRING ) ) ) ;
    public final EObject ruleClassifyEntry() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token lv_category_2_0=null;
        EObject lv_range_0_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:1019:2: ( ( ( (lv_range_0_0= ruleRangeClause ) ) otherlv_1= '->' ( (lv_category_2_0= RULE_STRING ) ) ) )
            // InternalQuickGUI.g:1020:2: ( ( (lv_range_0_0= ruleRangeClause ) ) otherlv_1= '->' ( (lv_category_2_0= RULE_STRING ) ) )
            {
            // InternalQuickGUI.g:1020:2: ( ( (lv_range_0_0= ruleRangeClause ) ) otherlv_1= '->' ( (lv_category_2_0= RULE_STRING ) ) )
            // InternalQuickGUI.g:1021:3: ( (lv_range_0_0= ruleRangeClause ) ) otherlv_1= '->' ( (lv_category_2_0= RULE_STRING ) )
            {
            // InternalQuickGUI.g:1021:3: ( (lv_range_0_0= ruleRangeClause ) )
            // InternalQuickGUI.g:1022:4: (lv_range_0_0= ruleRangeClause )
            {
            // InternalQuickGUI.g:1022:4: (lv_range_0_0= ruleRangeClause )
            // InternalQuickGUI.g:1023:5: lv_range_0_0= ruleRangeClause
            {

            					newCompositeNode(grammarAccess.getClassifyEntryAccess().getRangeRangeClauseParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_21);
            lv_range_0_0=ruleRangeClause();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getClassifyEntryRule());
            					}
            					set(
            						current,
            						"range",
            						lv_range_0_0,
            						"org.quickgui.dsl.QuickGUI.RangeClause");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,30,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getClassifyEntryAccess().getHyphenMinusGreaterThanSignKeyword_1());
            		
            // InternalQuickGUI.g:1044:3: ( (lv_category_2_0= RULE_STRING ) )
            // InternalQuickGUI.g:1045:4: (lv_category_2_0= RULE_STRING )
            {
            // InternalQuickGUI.g:1045:4: (lv_category_2_0= RULE_STRING )
            // InternalQuickGUI.g:1046:5: lv_category_2_0= RULE_STRING
            {
            lv_category_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_category_2_0, grammarAccess.getClassifyEntryAccess().getCategorySTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getClassifyEntryRule());
            					}
            					setWithLastConsumed(
            						current,
            						"category",
            						lv_category_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassifyEntry"


    // $ANTLR start "entryRuleOnBlock"
    // InternalQuickGUI.g:1066:1: entryRuleOnBlock returns [EObject current=null] : iv_ruleOnBlock= ruleOnBlock EOF ;
    public final EObject entryRuleOnBlock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOnBlock = null;


        try {
            // InternalQuickGUI.g:1066:48: (iv_ruleOnBlock= ruleOnBlock EOF )
            // InternalQuickGUI.g:1067:2: iv_ruleOnBlock= ruleOnBlock EOF
            {
             newCompositeNode(grammarAccess.getOnBlockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleOnBlock=ruleOnBlock();

            state._fsp--;

             current =iv_ruleOnBlock; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleOnBlock"


    // $ANTLR start "ruleOnBlock"
    // InternalQuickGUI.g:1073:1: ruleOnBlock returns [EObject current=null] : (otherlv_0= 'on' ( (lv_category_1_0= RULE_STRING ) ) otherlv_2= 'show' otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' ) ;
    public final EObject ruleOnBlock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_category_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_elements_4_0 = null;



        	enterRule();

        try {
            // InternalQuickGUI.g:1079:2: ( (otherlv_0= 'on' ( (lv_category_1_0= RULE_STRING ) ) otherlv_2= 'show' otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' ) )
            // InternalQuickGUI.g:1080:2: (otherlv_0= 'on' ( (lv_category_1_0= RULE_STRING ) ) otherlv_2= 'show' otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' )
            {
            // InternalQuickGUI.g:1080:2: (otherlv_0= 'on' ( (lv_category_1_0= RULE_STRING ) ) otherlv_2= 'show' otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}' )
            // InternalQuickGUI.g:1081:3: otherlv_0= 'on' ( (lv_category_1_0= RULE_STRING ) ) otherlv_2= 'show' otherlv_3= '{' ( (lv_elements_4_0= ruleElement ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,31,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getOnBlockAccess().getOnKeyword_0());
            		
            // InternalQuickGUI.g:1085:3: ( (lv_category_1_0= RULE_STRING ) )
            // InternalQuickGUI.g:1086:4: (lv_category_1_0= RULE_STRING )
            {
            // InternalQuickGUI.g:1086:4: (lv_category_1_0= RULE_STRING )
            // InternalQuickGUI.g:1087:5: lv_category_1_0= RULE_STRING
            {
            lv_category_1_0=(Token)match(input,RULE_STRING,FOLLOW_22); 

            					newLeafNode(lv_category_1_0, grammarAccess.getOnBlockAccess().getCategorySTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getOnBlockRule());
            					}
            					setWithLastConsumed(
            						current,
            						"category",
            						lv_category_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,32,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getOnBlockAccess().getShowKeyword_2());
            		
            otherlv_3=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getOnBlockAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalQuickGUI.g:1111:3: ( (lv_elements_4_0= ruleElement ) )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( ((LA10_0>=18 && LA10_0<=27)) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalQuickGUI.g:1112:4: (lv_elements_4_0= ruleElement )
            	    {
            	    // InternalQuickGUI.g:1112:4: (lv_elements_4_0= ruleElement )
            	    // InternalQuickGUI.g:1113:5: lv_elements_4_0= ruleElement
            	    {

            	    					newCompositeNode(grammarAccess.getOnBlockAccess().getElementsElementParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_elements_4_0=ruleElement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getOnBlockRule());
            	    					}
            	    					add(
            	    						current,
            	    						"elements",
            	    						lv_elements_4_0,
            	    						"org.quickgui.dsl.QuickGUI.Element");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

            otherlv_5=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getOnBlockAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOnBlock"


    // $ANTLR start "entryRuleColumnsClause"
    // InternalQuickGUI.g:1138:1: entryRuleColumnsClause returns [EObject current=null] : iv_ruleColumnsClause= ruleColumnsClause EOF ;
    public final EObject entryRuleColumnsClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleColumnsClause = null;


        try {
            // InternalQuickGUI.g:1138:54: (iv_ruleColumnsClause= ruleColumnsClause EOF )
            // InternalQuickGUI.g:1139:2: iv_ruleColumnsClause= ruleColumnsClause EOF
            {
             newCompositeNode(grammarAccess.getColumnsClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleColumnsClause=ruleColumnsClause();

            state._fsp--;

             current =iv_ruleColumnsClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleColumnsClause"


    // $ANTLR start "ruleColumnsClause"
    // InternalQuickGUI.g:1145:1: ruleColumnsClause returns [EObject current=null] : (otherlv_0= 'columns' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) ;
    public final EObject ruleColumnsClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:1151:2: ( (otherlv_0= 'columns' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) )
            // InternalQuickGUI.g:1152:2: (otherlv_0= 'columns' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            {
            // InternalQuickGUI.g:1152:2: (otherlv_0= 'columns' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            // InternalQuickGUI.g:1153:3: otherlv_0= 'columns' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,33,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getColumnsClauseAccess().getColumnsKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getColumnsClauseAccess().getLeftParenthesisKeyword_1());
            		
            // InternalQuickGUI.g:1161:3: ( (lv_value_2_0= RULE_INT ) )
            // InternalQuickGUI.g:1162:4: (lv_value_2_0= RULE_INT )
            {
            // InternalQuickGUI.g:1162:4: (lv_value_2_0= RULE_INT )
            // InternalQuickGUI.g:1163:5: lv_value_2_0= RULE_INT
            {
            lv_value_2_0=(Token)match(input,RULE_INT,FOLLOW_10); 

            					newLeafNode(lv_value_2_0, grammarAccess.getColumnsClauseAccess().getValueINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getColumnsClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getColumnsClauseAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleColumnsClause"


    // $ANTLR start "entryRuleRowsClause"
    // InternalQuickGUI.g:1187:1: entryRuleRowsClause returns [EObject current=null] : iv_ruleRowsClause= ruleRowsClause EOF ;
    public final EObject entryRuleRowsClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRowsClause = null;


        try {
            // InternalQuickGUI.g:1187:51: (iv_ruleRowsClause= ruleRowsClause EOF )
            // InternalQuickGUI.g:1188:2: iv_ruleRowsClause= ruleRowsClause EOF
            {
             newCompositeNode(grammarAccess.getRowsClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRowsClause=ruleRowsClause();

            state._fsp--;

             current =iv_ruleRowsClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRowsClause"


    // $ANTLR start "ruleRowsClause"
    // InternalQuickGUI.g:1194:1: ruleRowsClause returns [EObject current=null] : (otherlv_0= 'rows' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) ;
    public final EObject ruleRowsClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:1200:2: ( (otherlv_0= 'rows' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) )
            // InternalQuickGUI.g:1201:2: (otherlv_0= 'rows' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            {
            // InternalQuickGUI.g:1201:2: (otherlv_0= 'rows' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            // InternalQuickGUI.g:1202:3: otherlv_0= 'rows' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,34,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getRowsClauseAccess().getRowsKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getRowsClauseAccess().getLeftParenthesisKeyword_1());
            		
            // InternalQuickGUI.g:1210:3: ( (lv_value_2_0= RULE_INT ) )
            // InternalQuickGUI.g:1211:4: (lv_value_2_0= RULE_INT )
            {
            // InternalQuickGUI.g:1211:4: (lv_value_2_0= RULE_INT )
            // InternalQuickGUI.g:1212:5: lv_value_2_0= RULE_INT
            {
            lv_value_2_0=(Token)match(input,RULE_INT,FOLLOW_10); 

            					newLeafNode(lv_value_2_0, grammarAccess.getRowsClauseAccess().getValueINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRowsClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getRowsClauseAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRowsClause"


    // $ANTLR start "entryRuleColsClause"
    // InternalQuickGUI.g:1236:1: entryRuleColsClause returns [EObject current=null] : iv_ruleColsClause= ruleColsClause EOF ;
    public final EObject entryRuleColsClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleColsClause = null;


        try {
            // InternalQuickGUI.g:1236:51: (iv_ruleColsClause= ruleColsClause EOF )
            // InternalQuickGUI.g:1237:2: iv_ruleColsClause= ruleColsClause EOF
            {
             newCompositeNode(grammarAccess.getColsClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleColsClause=ruleColsClause();

            state._fsp--;

             current =iv_ruleColsClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleColsClause"


    // $ANTLR start "ruleColsClause"
    // InternalQuickGUI.g:1243:1: ruleColsClause returns [EObject current=null] : (otherlv_0= 'cols' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) ;
    public final EObject ruleColsClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:1249:2: ( (otherlv_0= 'cols' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) )
            // InternalQuickGUI.g:1250:2: (otherlv_0= 'cols' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            {
            // InternalQuickGUI.g:1250:2: (otherlv_0= 'cols' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            // InternalQuickGUI.g:1251:3: otherlv_0= 'cols' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,35,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getColsClauseAccess().getColsKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getColsClauseAccess().getLeftParenthesisKeyword_1());
            		
            // InternalQuickGUI.g:1259:3: ( (lv_value_2_0= RULE_INT ) )
            // InternalQuickGUI.g:1260:4: (lv_value_2_0= RULE_INT )
            {
            // InternalQuickGUI.g:1260:4: (lv_value_2_0= RULE_INT )
            // InternalQuickGUI.g:1261:5: lv_value_2_0= RULE_INT
            {
            lv_value_2_0=(Token)match(input,RULE_INT,FOLLOW_10); 

            					newLeafNode(lv_value_2_0, grammarAccess.getColsClauseAccess().getValueINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getColsClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getColsClauseAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleColsClause"


    // $ANTLR start "entryRuleItemsClause"
    // InternalQuickGUI.g:1285:1: entryRuleItemsClause returns [EObject current=null] : iv_ruleItemsClause= ruleItemsClause EOF ;
    public final EObject entryRuleItemsClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleItemsClause = null;


        try {
            // InternalQuickGUI.g:1285:52: (iv_ruleItemsClause= ruleItemsClause EOF )
            // InternalQuickGUI.g:1286:2: iv_ruleItemsClause= ruleItemsClause EOF
            {
             newCompositeNode(grammarAccess.getItemsClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleItemsClause=ruleItemsClause();

            state._fsp--;

             current =iv_ruleItemsClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleItemsClause"


    // $ANTLR start "ruleItemsClause"
    // InternalQuickGUI.g:1292:1: ruleItemsClause returns [EObject current=null] : (otherlv_0= 'items' otherlv_1= '(' ( (lv_items_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_items_4_0= RULE_STRING ) ) )* otherlv_5= ')' ) ;
    public final EObject ruleItemsClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_items_2_0=null;
        Token otherlv_3=null;
        Token lv_items_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:1298:2: ( (otherlv_0= 'items' otherlv_1= '(' ( (lv_items_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_items_4_0= RULE_STRING ) ) )* otherlv_5= ')' ) )
            // InternalQuickGUI.g:1299:2: (otherlv_0= 'items' otherlv_1= '(' ( (lv_items_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_items_4_0= RULE_STRING ) ) )* otherlv_5= ')' )
            {
            // InternalQuickGUI.g:1299:2: (otherlv_0= 'items' otherlv_1= '(' ( (lv_items_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_items_4_0= RULE_STRING ) ) )* otherlv_5= ')' )
            // InternalQuickGUI.g:1300:3: otherlv_0= 'items' otherlv_1= '(' ( (lv_items_2_0= RULE_STRING ) ) (otherlv_3= ',' ( (lv_items_4_0= RULE_STRING ) ) )* otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,36,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getItemsClauseAccess().getItemsKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getItemsClauseAccess().getLeftParenthesisKeyword_1());
            		
            // InternalQuickGUI.g:1308:3: ( (lv_items_2_0= RULE_STRING ) )
            // InternalQuickGUI.g:1309:4: (lv_items_2_0= RULE_STRING )
            {
            // InternalQuickGUI.g:1309:4: (lv_items_2_0= RULE_STRING )
            // InternalQuickGUI.g:1310:5: lv_items_2_0= RULE_STRING
            {
            lv_items_2_0=(Token)match(input,RULE_STRING,FOLLOW_23); 

            					newLeafNode(lv_items_2_0, grammarAccess.getItemsClauseAccess().getItemsSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getItemsClauseRule());
            					}
            					addWithLastConsumed(
            						current,
            						"items",
            						lv_items_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalQuickGUI.g:1326:3: (otherlv_3= ',' ( (lv_items_4_0= RULE_STRING ) ) )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==16) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalQuickGUI.g:1327:4: otherlv_3= ',' ( (lv_items_4_0= RULE_STRING ) )
            	    {
            	    otherlv_3=(Token)match(input,16,FOLLOW_3); 

            	    				newLeafNode(otherlv_3, grammarAccess.getItemsClauseAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalQuickGUI.g:1331:4: ( (lv_items_4_0= RULE_STRING ) )
            	    // InternalQuickGUI.g:1332:5: (lv_items_4_0= RULE_STRING )
            	    {
            	    // InternalQuickGUI.g:1332:5: (lv_items_4_0= RULE_STRING )
            	    // InternalQuickGUI.g:1333:6: lv_items_4_0= RULE_STRING
            	    {
            	    lv_items_4_0=(Token)match(input,RULE_STRING,FOLLOW_23); 

            	    						newLeafNode(lv_items_4_0, grammarAccess.getItemsClauseAccess().getItemsSTRINGTerminalRuleCall_3_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getItemsClauseRule());
            	    						}
            	    						addWithLastConsumed(
            	    							current,
            	    							"items",
            	    							lv_items_4_0,
            	    							"org.eclipse.xtext.common.Terminals.STRING");
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);

            otherlv_5=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getItemsClauseAccess().getRightParenthesisKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleItemsClause"


    // $ANTLR start "entryRuleRangeClause"
    // InternalQuickGUI.g:1358:1: entryRuleRangeClause returns [EObject current=null] : iv_ruleRangeClause= ruleRangeClause EOF ;
    public final EObject entryRuleRangeClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRangeClause = null;


        try {
            // InternalQuickGUI.g:1358:52: (iv_ruleRangeClause= ruleRangeClause EOF )
            // InternalQuickGUI.g:1359:2: iv_ruleRangeClause= ruleRangeClause EOF
            {
             newCompositeNode(grammarAccess.getRangeClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRangeClause=ruleRangeClause();

            state._fsp--;

             current =iv_ruleRangeClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRangeClause"


    // $ANTLR start "ruleRangeClause"
    // InternalQuickGUI.g:1365:1: ruleRangeClause returns [EObject current=null] : (otherlv_0= 'range' otherlv_1= '(' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= ')' ) ;
    public final EObject ruleRangeClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_min_2_0=null;
        Token otherlv_3=null;
        Token lv_max_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:1371:2: ( (otherlv_0= 'range' otherlv_1= '(' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= ')' ) )
            // InternalQuickGUI.g:1372:2: (otherlv_0= 'range' otherlv_1= '(' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= ')' )
            {
            // InternalQuickGUI.g:1372:2: (otherlv_0= 'range' otherlv_1= '(' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= ')' )
            // InternalQuickGUI.g:1373:3: otherlv_0= 'range' otherlv_1= '(' ( (lv_min_2_0= RULE_INT ) ) otherlv_3= ',' ( (lv_max_4_0= RULE_INT ) ) otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,37,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getRangeClauseAccess().getRangeKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getRangeClauseAccess().getLeftParenthesisKeyword_1());
            		
            // InternalQuickGUI.g:1381:3: ( (lv_min_2_0= RULE_INT ) )
            // InternalQuickGUI.g:1382:4: (lv_min_2_0= RULE_INT )
            {
            // InternalQuickGUI.g:1382:4: (lv_min_2_0= RULE_INT )
            // InternalQuickGUI.g:1383:5: lv_min_2_0= RULE_INT
            {
            lv_min_2_0=(Token)match(input,RULE_INT,FOLLOW_9); 

            					newLeafNode(lv_min_2_0, grammarAccess.getRangeClauseAccess().getMinINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRangeClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"min",
            						lv_min_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,16,FOLLOW_8); 

            			newLeafNode(otherlv_3, grammarAccess.getRangeClauseAccess().getCommaKeyword_3());
            		
            // InternalQuickGUI.g:1403:3: ( (lv_max_4_0= RULE_INT ) )
            // InternalQuickGUI.g:1404:4: (lv_max_4_0= RULE_INT )
            {
            // InternalQuickGUI.g:1404:4: (lv_max_4_0= RULE_INT )
            // InternalQuickGUI.g:1405:5: lv_max_4_0= RULE_INT
            {
            lv_max_4_0=(Token)match(input,RULE_INT,FOLLOW_10); 

            					newLeafNode(lv_max_4_0, grammarAccess.getRangeClauseAccess().getMaxINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRangeClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"max",
            						lv_max_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getRangeClauseAccess().getRightParenthesisKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRangeClause"


    // $ANTLR start "entryRuleValueClause"
    // InternalQuickGUI.g:1429:1: entryRuleValueClause returns [EObject current=null] : iv_ruleValueClause= ruleValueClause EOF ;
    public final EObject entryRuleValueClause() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleValueClause = null;


        try {
            // InternalQuickGUI.g:1429:52: (iv_ruleValueClause= ruleValueClause EOF )
            // InternalQuickGUI.g:1430:2: iv_ruleValueClause= ruleValueClause EOF
            {
             newCompositeNode(grammarAccess.getValueClauseRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleValueClause=ruleValueClause();

            state._fsp--;

             current =iv_ruleValueClause; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleValueClause"


    // $ANTLR start "ruleValueClause"
    // InternalQuickGUI.g:1436:1: ruleValueClause returns [EObject current=null] : (otherlv_0= 'value' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) ;
    public final EObject ruleValueClause() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalQuickGUI.g:1442:2: ( (otherlv_0= 'value' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' ) )
            // InternalQuickGUI.g:1443:2: (otherlv_0= 'value' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            {
            // InternalQuickGUI.g:1443:2: (otherlv_0= 'value' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')' )
            // InternalQuickGUI.g:1444:3: otherlv_0= 'value' otherlv_1= '(' ( (lv_value_2_0= RULE_INT ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,38,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getValueClauseAccess().getValueKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getValueClauseAccess().getLeftParenthesisKeyword_1());
            		
            // InternalQuickGUI.g:1452:3: ( (lv_value_2_0= RULE_INT ) )
            // InternalQuickGUI.g:1453:4: (lv_value_2_0= RULE_INT )
            {
            // InternalQuickGUI.g:1453:4: (lv_value_2_0= RULE_INT )
            // InternalQuickGUI.g:1454:5: lv_value_2_0= RULE_INT
            {
            lv_value_2_0=(Token)match(input,RULE_INT,FOLLOW_10); 

            					newLeafNode(lv_value_2_0, grammarAccess.getValueClauseAccess().getValueINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getValueClauseRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getValueClauseAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleValueClause"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000005000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x000000000FFC2000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000200000002L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000C00000002L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000800000002L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000080002000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000002000002000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000000030000L});

}