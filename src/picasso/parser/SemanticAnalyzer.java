package picasso.parser;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

import picasso.parser.language.BuiltinFunctionsReader;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.TokenFactory;

/**
 * SemanticAnalyzer calls appropriate SemanticAnalyzer for the given token.
 * Maps token classes to their corresponding analyzers and builds expression trees.
 * 
 * @author Mohamed Soliman
 */
public class SemanticAnalyzer implements SemanticAnalyzerInterface {

	private Map<Class<?>, SemanticAnalyzerInterface> tokenToSemAnalyzer;
	private static SemanticAnalyzer ourInstance;

	private static final String PARSER_PACKAGE = "picasso.parser.";
	private static final String OPERATIONS_TOKENS_PACKAGE = PARSER_PACKAGE + "tokens.operations.";
	private static final String TOKENS_PACKAGE_NAME = PARSER_PACKAGE + "tokens.";
	private static final String OPS_FILE = "conf/operations.prop";

	/**
	 * Make sure that there is only one semantic analyzer for the application.
	 * 
	 * @return the semantic analyzer
	 */
	public static SemanticAnalyzer getInstance() {
		if (ourInstance == null) {
			ourInstance = new SemanticAnalyzer();
		}
		return ourInstance;
	}

	/**
	 * Private constructor for singleton pattern.
	 * Initializes all token-to-analyzer mappings.
	 */
	private SemanticAnalyzer() {
		tokenToSemAnalyzer = new HashMap<>();
		createFunctionParserMappings();
		createOperationMappings();

		// Register constant analyzer
		addSemanticAnalyzerMapping(
				TOKENS_PACKAGE_NAME + "NumberToken",
				PARSER_PACKAGE + "ConstantAnalyzer");

		// Register identifier analyzer
		addSemanticAnalyzerMapping(
				TOKENS_PACKAGE_NAME + "IdentifierToken",
				PARSER_PACKAGE + "IdentifierAnalyzer");

		// Register color analyzer
		addSemanticAnalyzerMapping(
				TOKENS_PACKAGE_NAME + "ColorToken",
				PARSER_PACKAGE + "ColorAnalyzer");

		// Register image analyzer
		addSemanticAnalyzerMapping(
				TOKENS_PACKAGE_NAME + "ImageToken",
				PARSER_PACKAGE + "ImageAnalyzer");
	}

	/**
	 * Adds the mapping between the Token class and the SemanticAnalyzer class
	 * 
	 * @param tokenName            the name of the token class
	 * @param semanticAnalyzerName the name of the semantic analyzer class that
	 *                             handles the token
	 */
	private void addSemanticAnalyzerMapping(String tokenName, String semanticAnalyzerName) {
		Class<?> tokenClass = null;
		try {
			tokenClass = Class.forName(tokenName);
		} catch (ClassNotFoundException e) {
			throw new PicassoUserException(ErrorType.GENERAL, 
					"Token class not found: " + tokenName,
					"This may be a configuration error");
		}

		SemanticAnalyzerInterface p = null;
		try {
			p = (SemanticAnalyzerInterface) Class.forName(semanticAnalyzerName).getDeclaredConstructor().newInstance();
		} catch (ClassNotFoundException e) {
			throw new PicassoUserException(ErrorType.GENERAL, 
					"Analyzer not found: " + semanticAnalyzerName,
					"This may be a configuration error");
		} catch (InstantiationException | IllegalAccessException | IllegalArgumentException 
				| InvocationTargetException | NoSuchMethodException | SecurityException e) {
			throw new PicassoUserException(ErrorType.GENERAL, 
					"Could not create analyzer: " + semanticAnalyzerName,
					"This may be a configuration error");
		}

		// if we got to here, we're good to go
		tokenToSemAnalyzer.put(tokenClass, p);
	}

	/**
	 * Map each function tokens to its semantic analyzer
	 */
	private void createFunctionParserMappings() {
		List<String> functionsList = BuiltinFunctionsReader.getFunctionsList();

		for (String function : functionsList) {
			String functionClass = TokenFactory.capitalize(function);
			String tokenName = TOKENS_PACKAGE_NAME + "functions." + functionClass + "Token";
			String semanticAnalyzer = PARSER_PACKAGE + functionClass + "Analyzer";
			addSemanticAnalyzerMapping(tokenName, semanticAnalyzer);
		}
	}

	/**
	 * Maps each operation token to its semantic analyzer.
	 */
	private void createOperationMappings() {
		Properties opProps = new Properties();
		try {
			opProps.load(new FileReader(OPS_FILE));
		} catch (FileNotFoundException e) {
			throw new PicassoUserException(ErrorType.FILE, 
					"Operations config file not found: " + OPS_FILE,
					"Make sure the conf/ directory exists");
		} catch (IOException e) {
			throw new PicassoUserException(ErrorType.FILE, 
					"Error reading operations config",
					"Check file permissions for " + OPS_FILE);
		}

		for (Object op : opProps.keySet()) {
			String opName = (String) opProps.get(op);
			String tokenName = OPERATIONS_TOKENS_PACKAGE + opName + "Token";
			String parserName = PARSER_PACKAGE + opName + "Analyzer";
			addSemanticAnalyzerMapping(tokenName, parserName);
		}
	}

	/**
	 * From a stack of tokens in postfix order, creates an expression tree
	 * 
	 * @param tokens in postfix order
	 * @return the root node of the expression tree.
	 */
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {

		if (tokens.isEmpty()) {
			throw new PicassoUserException(ErrorType.ARGUMENT, 
					"Missing argument",
					"A function or operator is missing its required argument(s)");
		}

		// Find the appropriate semantic analyzer for the top token.
		Token t = tokens.peek();
		SemanticAnalyzerInterface analyzer = tokenToSemAnalyzer.get(t.getClass());
		if (analyzer == null) {
			throw new PicassoUserException(ErrorType.SEMANTIC, 
					"Unknown token type: " + t.getClass().getSimpleName(),
					"This token is not supported");
		}
		return analyzer.generateExpressionTree(tokens);
	}

}
