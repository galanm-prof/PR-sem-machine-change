// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Pr/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class Anasint2 extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		PROGRAM=1, VARIABLES=2, CONSTRAINTS=3, RULES=4, PROCESS=5, IF=6, THEN=7, 
		CHECK=8, WAIT=9, NOT=10, AND=11, OR=12, IMPLIES=13, ASSIGN=14, COLON=15, 
		SEMICOLON=16, COMMA=17, OPENPAREN=18, CLOSEPAREN=19, OPENBRACKET=20, CLOSEBRACKET=21, 
		EQUAL=22, DISTINCT=23, GREATERTHAN=24, LESSTHAN=25, IDENT=26, NUMBER=27, 
		WS=28;
	public static final int
		RULE_program = 0, RULE_variables = 1, RULE_decl_var = 2, RULE_decl_vars = 3, 
		RULE_type = 4, RULE_values = 5, RULE_numberValues = 6, RULE_symbolValues = 7, 
		RULE_constraints = 8, RULE_constraint = 9, RULE_rules = 10, RULE_rl = 11, 
		RULE_term = 12, RULE_relation = 13, RULE_formula = 14, RULE_process = 15, 
		RULE_location = 16, RULE_instructions = 17, RULE_assignment = 18, RULE_actions = 19, 
		RULE_assignments = 20, RULE_check = 21, RULE_constraint_refs = 22, RULE_numbers = 23, 
		RULE_waiting = 24;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "variables", "decl_var", "decl_vars", "type", "values", "numberValues", 
			"symbolValues", "constraints", "constraint", "rules", "rl", "term", "relation", 
			"formula", "process", "location", "instructions", "assignment", "actions", 
			"assignments", "check", "constraint_refs", "numbers", "waiting"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'PROGRAM'", "'VARIABLES'", "'CONSTRAINTS'", "'RULES'", "'PROCESS'", 
			"'if'", "'then'", "'check'", "'wait'", "'not'", "'and'", "'or'", "'implies'", 
			"'='", "':'", "';'", "','", "'('", "')'", "'{'", "'}'", "'=='", "'!='", 
			"'>'", "'<'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "PROGRAM", "VARIABLES", "CONSTRAINTS", "RULES", "PROCESS", "IF", 
			"THEN", "CHECK", "WAIT", "NOT", "AND", "OR", "IMPLIES", "ASSIGN", "COLON", 
			"SEMICOLON", "COMMA", "OPENPAREN", "CLOSEPAREN", "OPENBRACKET", "CLOSEBRACKET", 
			"EQUAL", "DISTINCT", "GREATERTHAN", "LESSTHAN", "IDENT", "NUMBER", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Anasint2.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public Anasint2(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode PROGRAM() { return getToken(Anasint2.PROGRAM, 0); }
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public VariablesContext variables() {
			return getRuleContext(VariablesContext.class,0);
		}
		public ConstraintsContext constraints() {
			return getRuleContext(ConstraintsContext.class,0);
		}
		public RulesContext rules() {
			return getRuleContext(RulesContext.class,0);
		}
		public ProcessContext process() {
			return getRuleContext(ProcessContext.class,0);
		}
		public TerminalNode EOF() { return getToken(Anasint2.EOF, 0); }
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(PROGRAM);
			setState(51);
			match(IDENT);
			setState(52);
			variables();
			setState(53);
			constraints();
			setState(54);
			rules();
			setState(55);
			process();
			setState(56);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariablesContext extends ParserRuleContext {
		public TerminalNode VARIABLES() { return getToken(Anasint2.VARIABLES, 0); }
		public Decl_varsContext decl_vars() {
			return getRuleContext(Decl_varsContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public VariablesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variables; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterVariables(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitVariables(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitVariables(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariablesContext variables() throws RecognitionException {
		VariablesContext _localctx = new VariablesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_variables);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			match(VARIABLES);
			setState(59);
			decl_vars();
			setState(60);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Decl_varContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public TerminalNode COLON() { return getToken(Anasint2.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public Decl_varContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decl_var; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterDecl_var(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitDecl_var(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitDecl_var(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Decl_varContext decl_var() throws RecognitionException {
		Decl_varContext _localctx = new Decl_varContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_decl_var);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(62);
			match(IDENT);
			setState(63);
			match(COLON);
			setState(64);
			type();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Decl_varsContext extends ParserRuleContext {
		public Decl_varContext decl_var() {
			return getRuleContext(Decl_varContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public Decl_varsContext decl_vars() {
			return getRuleContext(Decl_varsContext.class,0);
		}
		public Decl_varsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decl_vars; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterDecl_vars(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitDecl_vars(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitDecl_vars(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Decl_varsContext decl_vars() throws RecognitionException {
		Decl_varsContext _localctx = new Decl_varsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_decl_vars);
		try {
			setState(71);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(66);
				decl_var();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(67);
				decl_var();
				setState(68);
				match(COMMA);
				setState(69);
				decl_vars();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public TerminalNode OPENBRACKET() { return getToken(Anasint2.OPENBRACKET, 0); }
		public TerminalNode CLOSEBRACKET() { return getToken(Anasint2.CLOSEBRACKET, 0); }
		public ValuesContext values() {
			return getRuleContext(ValuesContext.class,0);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(OPENBRACKET);
			setState(75);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENT || _la==NUMBER) {
				{
				setState(74);
				values();
				}
			}

			setState(77);
			match(CLOSEBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValuesContext extends ParserRuleContext {
		public NumberValuesContext numberValues() {
			return getRuleContext(NumberValuesContext.class,0);
		}
		public SymbolValuesContext symbolValues() {
			return getRuleContext(SymbolValuesContext.class,0);
		}
		public ValuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_values; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterValues(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitValues(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitValues(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValuesContext values() throws RecognitionException {
		ValuesContext _localctx = new ValuesContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_values);
		try {
			setState(81);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(79);
				numberValues();
				}
				break;
			case IDENT:
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				symbolValues();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NumberValuesContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(Anasint2.NUMBER, 0); }
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public NumberValuesContext numberValues() {
			return getRuleContext(NumberValuesContext.class,0);
		}
		public NumberValuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_numberValues; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterNumberValues(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitNumberValues(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitNumberValues(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NumberValuesContext numberValues() throws RecognitionException {
		NumberValuesContext _localctx = new NumberValuesContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_numberValues);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(83);
			match(NUMBER);
			setState(86);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(84);
				match(COMMA);
				setState(85);
				numberValues();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SymbolValuesContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public SymbolValuesContext symbolValues() {
			return getRuleContext(SymbolValuesContext.class,0);
		}
		public SymbolValuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_symbolValues; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterSymbolValues(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitSymbolValues(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitSymbolValues(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SymbolValuesContext symbolValues() throws RecognitionException {
		SymbolValuesContext _localctx = new SymbolValuesContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_symbolValues);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(88);
			match(IDENT);
			setState(91);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(89);
				match(COMMA);
				setState(90);
				symbolValues();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstraintsContext extends ParserRuleContext {
		public TerminalNode CONSTRAINTS() { return getToken(Anasint2.CONSTRAINTS, 0); }
		public List<ConstraintContext> constraint() {
			return getRuleContexts(ConstraintContext.class);
		}
		public ConstraintContext constraint(int i) {
			return getRuleContext(ConstraintContext.class,i);
		}
		public ConstraintsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constraints; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterConstraints(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitConstraints(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitConstraints(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstraintsContext constraints() throws RecognitionException {
		ConstraintsContext _localctx = new ConstraintsContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_constraints);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(93);
			match(CONSTRAINTS);
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NUMBER) {
				{
				{
				setState(94);
				constraint();
				}
				}
				setState(99);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstraintContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(Anasint2.NUMBER, 0); }
		public TerminalNode COLON() { return getToken(Anasint2.COLON, 0); }
		public List<FormulaContext> formula() {
			return getRuleContexts(FormulaContext.class);
		}
		public FormulaContext formula(int i) {
			return getRuleContext(FormulaContext.class,i);
		}
		public TerminalNode IMPLIES() { return getToken(Anasint2.IMPLIES, 0); }
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public ConstraintContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constraint; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterConstraint(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitConstraint(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitConstraint(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstraintContext constraint() throws RecognitionException {
		ConstraintContext _localctx = new ConstraintContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_constraint);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(100);
			match(NUMBER);
			setState(101);
			match(COLON);
			setState(102);
			formula(0);
			setState(103);
			match(IMPLIES);
			setState(104);
			formula(0);
			setState(105);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RulesContext extends ParserRuleContext {
		public TerminalNode RULES() { return getToken(Anasint2.RULES, 0); }
		public List<RlContext> rl() {
			return getRuleContexts(RlContext.class);
		}
		public RlContext rl(int i) {
			return getRuleContext(RlContext.class,i);
		}
		public RulesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rules; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterRules(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitRules(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitRules(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RulesContext rules() throws RecognitionException {
		RulesContext _localctx = new RulesContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_rules);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(107);
			match(RULES);
			setState(111);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IF) {
				{
				{
				setState(108);
				rl();
				}
				}
				setState(113);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RlContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(Anasint2.IF, 0); }
		public FormulaContext formula() {
			return getRuleContext(FormulaContext.class,0);
		}
		public TerminalNode THEN() { return getToken(Anasint2.THEN, 0); }
		public ActionsContext actions() {
			return getRuleContext(ActionsContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public RlContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterRl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitRl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitRl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RlContext rl() throws RecognitionException {
		RlContext _localctx = new RlContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_rl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(114);
			match(IF);
			setState(115);
			formula(0);
			setState(116);
			match(THEN);
			setState(117);
			actions();
			setState(118);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TermContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(Anasint2.NUMBER, 0); }
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public TermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_term; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterTerm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitTerm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitTerm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TermContext term() throws RecognitionException {
		TermContext _localctx = new TermContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_term);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			_la = _input.LA(1);
			if ( !(_la==IDENT || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RelationContext extends ParserRuleContext {
		public List<TermContext> term() {
			return getRuleContexts(TermContext.class);
		}
		public TermContext term(int i) {
			return getRuleContext(TermContext.class,i);
		}
		public TerminalNode EQUAL() { return getToken(Anasint2.EQUAL, 0); }
		public TerminalNode DISTINCT() { return getToken(Anasint2.DISTINCT, 0); }
		public TerminalNode GREATERTHAN() { return getToken(Anasint2.GREATERTHAN, 0); }
		public TerminalNode LESSTHAN() { return getToken(Anasint2.LESSTHAN, 0); }
		public RelationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_relation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterRelation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitRelation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitRelation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RelationContext relation() throws RecognitionException {
		RelationContext _localctx = new RelationContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_relation);
		try {
			setState(138);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(122);
				term();
				setState(123);
				match(EQUAL);
				setState(124);
				term();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(126);
				term();
				setState(127);
				match(DISTINCT);
				setState(128);
				term();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(130);
				term();
				setState(131);
				match(GREATERTHAN);
				setState(132);
				term();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(134);
				term();
				setState(135);
				match(LESSTHAN);
				setState(136);
				term();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FormulaContext extends ParserRuleContext {
		public FormulaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_formula; }
	 
		public FormulaContext() { }
		public void copyFrom(FormulaContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParenFormulaContext extends FormulaContext {
		public TerminalNode OPENPAREN() { return getToken(Anasint2.OPENPAREN, 0); }
		public FormulaContext formula() {
			return getRuleContext(FormulaContext.class,0);
		}
		public TerminalNode CLOSEPAREN() { return getToken(Anasint2.CLOSEPAREN, 0); }
		public ParenFormulaContext(FormulaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterParenFormula(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitParenFormula(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitParenFormula(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AndFormulaContext extends FormulaContext {
		public FormulaContext left;
		public FormulaContext right;
		public TerminalNode AND() { return getToken(Anasint2.AND, 0); }
		public List<FormulaContext> formula() {
			return getRuleContexts(FormulaContext.class);
		}
		public FormulaContext formula(int i) {
			return getRuleContext(FormulaContext.class,i);
		}
		public AndFormulaContext(FormulaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterAndFormula(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitAndFormula(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitAndFormula(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RelationFormulaContext extends FormulaContext {
		public RelationContext relation() {
			return getRuleContext(RelationContext.class,0);
		}
		public RelationFormulaContext(FormulaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterRelationFormula(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitRelationFormula(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitRelationFormula(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NotFormulaContext extends FormulaContext {
		public TerminalNode NOT() { return getToken(Anasint2.NOT, 0); }
		public FormulaContext formula() {
			return getRuleContext(FormulaContext.class,0);
		}
		public NotFormulaContext(FormulaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterNotFormula(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitNotFormula(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitNotFormula(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class OrFormulaContext extends FormulaContext {
		public FormulaContext left;
		public FormulaContext right;
		public TerminalNode OR() { return getToken(Anasint2.OR, 0); }
		public List<FormulaContext> formula() {
			return getRuleContexts(FormulaContext.class);
		}
		public FormulaContext formula(int i) {
			return getRuleContext(FormulaContext.class,i);
		}
		public OrFormulaContext(FormulaContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterOrFormula(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitOrFormula(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitOrFormula(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FormulaContext formula() throws RecognitionException {
		return formula(0);
	}

	private FormulaContext formula(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		FormulaContext _localctx = new FormulaContext(_ctx, _parentState);
		FormulaContext _prevctx = _localctx;
		int _startState = 28;
		enterRecursionRule(_localctx, 28, RULE_formula, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(148);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENT:
			case NUMBER:
				{
				_localctx = new RelationFormulaContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(141);
				relation();
				}
				break;
			case NOT:
				{
				_localctx = new NotFormulaContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(142);
				match(NOT);
				setState(143);
				formula(4);
				}
				break;
			case OPENPAREN:
				{
				_localctx = new ParenFormulaContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(144);
				match(OPENPAREN);
				setState(145);
				formula(0);
				setState(146);
				match(CLOSEPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(158);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(156);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
					case 1:
						{
						_localctx = new AndFormulaContext(new FormulaContext(_parentctx, _parentState));
						((AndFormulaContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_formula);
						setState(150);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(151);
						match(AND);
						setState(152);
						((AndFormulaContext)_localctx).right = formula(4);
						}
						break;
					case 2:
						{
						_localctx = new OrFormulaContext(new FormulaContext(_parentctx, _parentState));
						((OrFormulaContext)_localctx).left = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_formula);
						setState(153);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(154);
						match(OR);
						setState(155);
						((OrFormulaContext)_localctx).right = formula(3);
						}
						break;
					}
					} 
				}
				setState(160);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProcessContext extends ParserRuleContext {
		public TerminalNode PROCESS() { return getToken(Anasint2.PROCESS, 0); }
		public List<LocationContext> location() {
			return getRuleContexts(LocationContext.class);
		}
		public LocationContext location(int i) {
			return getRuleContext(LocationContext.class,i);
		}
		public ProcessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_process; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterProcess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitProcess(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitProcess(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProcessContext process() throws RecognitionException {
		ProcessContext _localctx = new ProcessContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_process);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(161);
			match(PROCESS);
			setState(165);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NUMBER) {
				{
				{
				setState(162);
				location();
				}
				}
				setState(167);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LocationContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(Anasint2.NUMBER, 0); }
		public TerminalNode COLON() { return getToken(Anasint2.COLON, 0); }
		public InstructionsContext instructions() {
			return getRuleContext(InstructionsContext.class,0);
		}
		public LocationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_location; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterLocation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitLocation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitLocation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LocationContext location() throws RecognitionException {
		LocationContext _localctx = new LocationContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_location);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(168);
			match(NUMBER);
			setState(169);
			match(COLON);
			setState(170);
			instructions();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstructionsContext extends ParserRuleContext {
		public List<AssignmentsContext> assignments() {
			return getRuleContexts(AssignmentsContext.class);
		}
		public AssignmentsContext assignments(int i) {
			return getRuleContext(AssignmentsContext.class,i);
		}
		public CheckContext check() {
			return getRuleContext(CheckContext.class,0);
		}
		public WaitingContext waiting() {
			return getRuleContext(WaitingContext.class,0);
		}
		public InstructionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instructions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterInstructions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitInstructions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitInstructions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionsContext instructions() throws RecognitionException {
		InstructionsContext _localctx = new InstructionsContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_instructions);
		int _la;
		try {
			setState(179);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENT:
				enterOuterAlt(_localctx, 1);
				{
				setState(173); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(172);
					assignments();
					}
					}
					setState(175); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==IDENT );
				}
				break;
			case CHECK:
				enterOuterAlt(_localctx, 2);
				{
				setState(177);
				check();
				}
				break;
			case WAIT:
				enterOuterAlt(_localctx, 3);
				{
				setState(178);
				waiting();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(Anasint2.IDENT, 0); }
		public TerminalNode ASSIGN() { return getToken(Anasint2.ASSIGN, 0); }
		public TermContext term() {
			return getRuleContext(TermContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(181);
			match(IDENT);
			setState(182);
			match(ASSIGN);
			setState(183);
			term();
			setState(184);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActionsContext extends ParserRuleContext {
		public TerminalNode OPENBRACKET() { return getToken(Anasint2.OPENBRACKET, 0); }
		public AssignmentsContext assignments() {
			return getRuleContext(AssignmentsContext.class,0);
		}
		public TerminalNode CLOSEBRACKET() { return getToken(Anasint2.CLOSEBRACKET, 0); }
		public ActionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterActions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitActions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitActions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActionsContext actions() throws RecognitionException {
		ActionsContext _localctx = new ActionsContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_actions);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(186);
			match(OPENBRACKET);
			setState(187);
			assignments();
			setState(188);
			match(CLOSEBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentsContext extends ParserRuleContext {
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public AssignmentsContext assignments() {
			return getRuleContext(AssignmentsContext.class,0);
		}
		public AssignmentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterAssignments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitAssignments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitAssignments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentsContext assignments() throws RecognitionException {
		AssignmentsContext _localctx = new AssignmentsContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_assignments);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(190);
			assignment();
			setState(192);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				{
				setState(191);
				assignments();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CheckContext extends ParserRuleContext {
		public TerminalNode CHECK() { return getToken(Anasint2.CHECK, 0); }
		public TerminalNode OPENPAREN() { return getToken(Anasint2.OPENPAREN, 0); }
		public Constraint_refsContext constraint_refs() {
			return getRuleContext(Constraint_refsContext.class,0);
		}
		public TerminalNode CLOSEPAREN() { return getToken(Anasint2.CLOSEPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public CheckContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_check; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterCheck(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitCheck(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitCheck(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CheckContext check() throws RecognitionException {
		CheckContext _localctx = new CheckContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_check);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(194);
			match(CHECK);
			setState(195);
			match(OPENPAREN);
			setState(196);
			constraint_refs();
			setState(197);
			match(CLOSEPAREN);
			setState(198);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Constraint_refsContext extends ParserRuleContext {
		public TerminalNode OPENBRACKET() { return getToken(Anasint2.OPENBRACKET, 0); }
		public NumbersContext numbers() {
			return getRuleContext(NumbersContext.class,0);
		}
		public TerminalNode CLOSEBRACKET() { return getToken(Anasint2.CLOSEBRACKET, 0); }
		public Constraint_refsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constraint_refs; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterConstraint_refs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitConstraint_refs(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitConstraint_refs(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Constraint_refsContext constraint_refs() throws RecognitionException {
		Constraint_refsContext _localctx = new Constraint_refsContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_constraint_refs);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(200);
			match(OPENBRACKET);
			setState(201);
			numbers();
			setState(202);
			match(CLOSEBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NumbersContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(Anasint2.NUMBER, 0); }
		public TerminalNode COMMA() { return getToken(Anasint2.COMMA, 0); }
		public NumbersContext numbers() {
			return getRuleContext(NumbersContext.class,0);
		}
		public NumbersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_numbers; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterNumbers(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitNumbers(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitNumbers(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NumbersContext numbers() throws RecognitionException {
		NumbersContext _localctx = new NumbersContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_numbers);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			match(NUMBER);
			setState(207);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(205);
				match(COMMA);
				setState(206);
				numbers();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WaitingContext extends ParserRuleContext {
		public TerminalNode WAIT() { return getToken(Anasint2.WAIT, 0); }
		public TerminalNode OPENPAREN() { return getToken(Anasint2.OPENPAREN, 0); }
		public FormulaContext formula() {
			return getRuleContext(FormulaContext.class,0);
		}
		public TerminalNode CLOSEPAREN() { return getToken(Anasint2.CLOSEPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(Anasint2.SEMICOLON, 0); }
		public WaitingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_waiting; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).enterWaiting(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof Anasint2Listener ) ((Anasint2Listener)listener).exitWaiting(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof Anasint2Visitor ) return ((Anasint2Visitor<? extends T>)visitor).visitWaiting(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WaitingContext waiting() throws RecognitionException {
		WaitingContext _localctx = new WaitingContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_waiting);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(209);
			match(WAIT);
			setState(210);
			match(OPENPAREN);
			setState(211);
			formula(0);
			setState(212);
			match(CLOSEPAREN);
			setState(213);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 14:
			return formula_sempred((FormulaContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean formula_sempred(FormulaContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 3);
		case 1:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u001c\u00d8\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003H\b\u0003\u0001"+
		"\u0004\u0001\u0004\u0003\u0004L\b\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0005\u0001\u0005\u0003\u0005R\b\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006W\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0003"+
		"\u0007\\\b\u0007\u0001\b\u0001\b\u0005\b`\b\b\n\b\f\bc\t\b\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0005\nn\b"+
		"\n\n\n\f\nq\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0003\r\u008b\b\r\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e"+
		"\u0095\b\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0005\u000e\u009d\b\u000e\n\u000e\f\u000e\u00a0\t\u000e\u0001"+
		"\u000f\u0001\u000f\u0005\u000f\u00a4\b\u000f\n\u000f\f\u000f\u00a7\t\u000f"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0004\u0011"+
		"\u00ae\b\u0011\u000b\u0011\f\u0011\u00af\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u00b4\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001"+
		"\u0014\u0003\u0014\u00c1\b\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u00d0\b\u0017\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0000\u0001\u001c\u0019\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010"+
		"\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.0\u0000\u0001\u0001"+
		"\u0000\u001a\u001b\u00d2\u00002\u0001\u0000\u0000\u0000\u0002:\u0001\u0000"+
		"\u0000\u0000\u0004>\u0001\u0000\u0000\u0000\u0006G\u0001\u0000\u0000\u0000"+
		"\bI\u0001\u0000\u0000\u0000\nQ\u0001\u0000\u0000\u0000\fS\u0001\u0000"+
		"\u0000\u0000\u000eX\u0001\u0000\u0000\u0000\u0010]\u0001\u0000\u0000\u0000"+
		"\u0012d\u0001\u0000\u0000\u0000\u0014k\u0001\u0000\u0000\u0000\u0016r"+
		"\u0001\u0000\u0000\u0000\u0018x\u0001\u0000\u0000\u0000\u001a\u008a\u0001"+
		"\u0000\u0000\u0000\u001c\u0094\u0001\u0000\u0000\u0000\u001e\u00a1\u0001"+
		"\u0000\u0000\u0000 \u00a8\u0001\u0000\u0000\u0000\"\u00b3\u0001\u0000"+
		"\u0000\u0000$\u00b5\u0001\u0000\u0000\u0000&\u00ba\u0001\u0000\u0000\u0000"+
		"(\u00be\u0001\u0000\u0000\u0000*\u00c2\u0001\u0000\u0000\u0000,\u00c8"+
		"\u0001\u0000\u0000\u0000.\u00cc\u0001\u0000\u0000\u00000\u00d1\u0001\u0000"+
		"\u0000\u000023\u0005\u0001\u0000\u000034\u0005\u001a\u0000\u000045\u0003"+
		"\u0002\u0001\u000056\u0003\u0010\b\u000067\u0003\u0014\n\u000078\u0003"+
		"\u001e\u000f\u000089\u0005\u0000\u0000\u00019\u0001\u0001\u0000\u0000"+
		"\u0000:;\u0005\u0002\u0000\u0000;<\u0003\u0006\u0003\u0000<=\u0005\u0010"+
		"\u0000\u0000=\u0003\u0001\u0000\u0000\u0000>?\u0005\u001a\u0000\u0000"+
		"?@\u0005\u000f\u0000\u0000@A\u0003\b\u0004\u0000A\u0005\u0001\u0000\u0000"+
		"\u0000BH\u0003\u0004\u0002\u0000CD\u0003\u0004\u0002\u0000DE\u0005\u0011"+
		"\u0000\u0000EF\u0003\u0006\u0003\u0000FH\u0001\u0000\u0000\u0000GB\u0001"+
		"\u0000\u0000\u0000GC\u0001\u0000\u0000\u0000H\u0007\u0001\u0000\u0000"+
		"\u0000IK\u0005\u0014\u0000\u0000JL\u0003\n\u0005\u0000KJ\u0001\u0000\u0000"+
		"\u0000KL\u0001\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MN\u0005\u0015"+
		"\u0000\u0000N\t\u0001\u0000\u0000\u0000OR\u0003\f\u0006\u0000PR\u0003"+
		"\u000e\u0007\u0000QO\u0001\u0000\u0000\u0000QP\u0001\u0000\u0000\u0000"+
		"R\u000b\u0001\u0000\u0000\u0000SV\u0005\u001b\u0000\u0000TU\u0005\u0011"+
		"\u0000\u0000UW\u0003\f\u0006\u0000VT\u0001\u0000\u0000\u0000VW\u0001\u0000"+
		"\u0000\u0000W\r\u0001\u0000\u0000\u0000X[\u0005\u001a\u0000\u0000YZ\u0005"+
		"\u0011\u0000\u0000Z\\\u0003\u000e\u0007\u0000[Y\u0001\u0000\u0000\u0000"+
		"[\\\u0001\u0000\u0000\u0000\\\u000f\u0001\u0000\u0000\u0000]a\u0005\u0003"+
		"\u0000\u0000^`\u0003\u0012\t\u0000_^\u0001\u0000\u0000\u0000`c\u0001\u0000"+
		"\u0000\u0000a_\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000\u0000b\u0011"+
		"\u0001\u0000\u0000\u0000ca\u0001\u0000\u0000\u0000de\u0005\u001b\u0000"+
		"\u0000ef\u0005\u000f\u0000\u0000fg\u0003\u001c\u000e\u0000gh\u0005\r\u0000"+
		"\u0000hi\u0003\u001c\u000e\u0000ij\u0005\u0010\u0000\u0000j\u0013\u0001"+
		"\u0000\u0000\u0000ko\u0005\u0004\u0000\u0000ln\u0003\u0016\u000b\u0000"+
		"ml\u0001\u0000\u0000\u0000nq\u0001\u0000\u0000\u0000om\u0001\u0000\u0000"+
		"\u0000op\u0001\u0000\u0000\u0000p\u0015\u0001\u0000\u0000\u0000qo\u0001"+
		"\u0000\u0000\u0000rs\u0005\u0006\u0000\u0000st\u0003\u001c\u000e\u0000"+
		"tu\u0005\u0007\u0000\u0000uv\u0003&\u0013\u0000vw\u0005\u0010\u0000\u0000"+
		"w\u0017\u0001\u0000\u0000\u0000xy\u0007\u0000\u0000\u0000y\u0019\u0001"+
		"\u0000\u0000\u0000z{\u0003\u0018\f\u0000{|\u0005\u0016\u0000\u0000|}\u0003"+
		"\u0018\f\u0000}\u008b\u0001\u0000\u0000\u0000~\u007f\u0003\u0018\f\u0000"+
		"\u007f\u0080\u0005\u0017\u0000\u0000\u0080\u0081\u0003\u0018\f\u0000\u0081"+
		"\u008b\u0001\u0000\u0000\u0000\u0082\u0083\u0003\u0018\f\u0000\u0083\u0084"+
		"\u0005\u0018\u0000\u0000\u0084\u0085\u0003\u0018\f\u0000\u0085\u008b\u0001"+
		"\u0000\u0000\u0000\u0086\u0087\u0003\u0018\f\u0000\u0087\u0088\u0005\u0019"+
		"\u0000\u0000\u0088\u0089\u0003\u0018\f\u0000\u0089\u008b\u0001\u0000\u0000"+
		"\u0000\u008az\u0001\u0000\u0000\u0000\u008a~\u0001\u0000\u0000\u0000\u008a"+
		"\u0082\u0001\u0000\u0000\u0000\u008a\u0086\u0001\u0000\u0000\u0000\u008b"+
		"\u001b\u0001\u0000\u0000\u0000\u008c\u008d\u0006\u000e\uffff\uffff\u0000"+
		"\u008d\u0095\u0003\u001a\r\u0000\u008e\u008f\u0005\n\u0000\u0000\u008f"+
		"\u0095\u0003\u001c\u000e\u0004\u0090\u0091\u0005\u0012\u0000\u0000\u0091"+
		"\u0092\u0003\u001c\u000e\u0000\u0092\u0093\u0005\u0013\u0000\u0000\u0093"+
		"\u0095\u0001\u0000\u0000\u0000\u0094\u008c\u0001\u0000\u0000\u0000\u0094"+
		"\u008e\u0001\u0000\u0000\u0000\u0094\u0090\u0001\u0000\u0000\u0000\u0095"+
		"\u009e\u0001\u0000\u0000\u0000\u0096\u0097\n\u0003\u0000\u0000\u0097\u0098"+
		"\u0005\u000b\u0000\u0000\u0098\u009d\u0003\u001c\u000e\u0004\u0099\u009a"+
		"\n\u0002\u0000\u0000\u009a\u009b\u0005\f\u0000\u0000\u009b\u009d\u0003"+
		"\u001c\u000e\u0003\u009c\u0096\u0001\u0000\u0000\u0000\u009c\u0099\u0001"+
		"\u0000\u0000\u0000\u009d\u00a0\u0001\u0000\u0000\u0000\u009e\u009c\u0001"+
		"\u0000\u0000\u0000\u009e\u009f\u0001\u0000\u0000\u0000\u009f\u001d\u0001"+
		"\u0000\u0000\u0000\u00a0\u009e\u0001\u0000\u0000\u0000\u00a1\u00a5\u0005"+
		"\u0005\u0000\u0000\u00a2\u00a4\u0003 \u0010\u0000\u00a3\u00a2\u0001\u0000"+
		"\u0000\u0000\u00a4\u00a7\u0001\u0000\u0000\u0000\u00a5\u00a3\u0001\u0000"+
		"\u0000\u0000\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6\u001f\u0001\u0000"+
		"\u0000\u0000\u00a7\u00a5\u0001\u0000\u0000\u0000\u00a8\u00a9\u0005\u001b"+
		"\u0000\u0000\u00a9\u00aa\u0005\u000f\u0000\u0000\u00aa\u00ab\u0003\"\u0011"+
		"\u0000\u00ab!\u0001\u0000\u0000\u0000\u00ac\u00ae\u0003(\u0014\u0000\u00ad"+
		"\u00ac\u0001\u0000\u0000\u0000\u00ae\u00af\u0001\u0000\u0000\u0000\u00af"+
		"\u00ad\u0001\u0000\u0000\u0000\u00af\u00b0\u0001\u0000\u0000\u0000\u00b0"+
		"\u00b4\u0001\u0000\u0000\u0000\u00b1\u00b4\u0003*\u0015\u0000\u00b2\u00b4"+
		"\u00030\u0018\u0000\u00b3\u00ad\u0001\u0000\u0000\u0000\u00b3\u00b1\u0001"+
		"\u0000\u0000\u0000\u00b3\u00b2\u0001\u0000\u0000\u0000\u00b4#\u0001\u0000"+
		"\u0000\u0000\u00b5\u00b6\u0005\u001a\u0000\u0000\u00b6\u00b7\u0005\u000e"+
		"\u0000\u0000\u00b7\u00b8\u0003\u0018\f\u0000\u00b8\u00b9\u0005\u0010\u0000"+
		"\u0000\u00b9%\u0001\u0000\u0000\u0000\u00ba\u00bb\u0005\u0014\u0000\u0000"+
		"\u00bb\u00bc\u0003(\u0014\u0000\u00bc\u00bd\u0005\u0015\u0000\u0000\u00bd"+
		"\'\u0001\u0000\u0000\u0000\u00be\u00c0\u0003$\u0012\u0000\u00bf\u00c1"+
		"\u0003(\u0014\u0000\u00c0\u00bf\u0001\u0000\u0000\u0000\u00c0\u00c1\u0001"+
		"\u0000\u0000\u0000\u00c1)\u0001\u0000\u0000\u0000\u00c2\u00c3\u0005\b"+
		"\u0000\u0000\u00c3\u00c4\u0005\u0012\u0000\u0000\u00c4\u00c5\u0003,\u0016"+
		"\u0000\u00c5\u00c6\u0005\u0013\u0000\u0000\u00c6\u00c7\u0005\u0010\u0000"+
		"\u0000\u00c7+\u0001\u0000\u0000\u0000\u00c8\u00c9\u0005\u0014\u0000\u0000"+
		"\u00c9\u00ca\u0003.\u0017\u0000\u00ca\u00cb\u0005\u0015\u0000\u0000\u00cb"+
		"-\u0001\u0000\u0000\u0000\u00cc\u00cf\u0005\u001b\u0000\u0000\u00cd\u00ce"+
		"\u0005\u0011\u0000\u0000\u00ce\u00d0\u0003.\u0017\u0000\u00cf\u00cd\u0001"+
		"\u0000\u0000\u0000\u00cf\u00d0\u0001\u0000\u0000\u0000\u00d0/\u0001\u0000"+
		"\u0000\u0000\u00d1\u00d2\u0005\t\u0000\u0000\u00d2\u00d3\u0005\u0012\u0000"+
		"\u0000\u00d3\u00d4\u0003\u001c\u000e\u0000\u00d4\u00d5\u0005\u0013\u0000"+
		"\u0000\u00d5\u00d6\u0005\u0010\u0000\u0000\u00d61\u0001\u0000\u0000\u0000"+
		"\u0010GKQV[ao\u008a\u0094\u009c\u009e\u00a5\u00af\u00b3\u00c0\u00cf";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}