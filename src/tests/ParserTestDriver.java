package tests;

import java.io.InputStreamReader;
import java.util.Scanner;

import picasso.parser.PicassoUserException;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Interactive REPL (Read-Eval-Print Loop) for testing expression parsing.
 * 
 * This is NOT a JUnit test - it's a utility for manual interactive testing.
 * Run this main method to interactively test expression parsing.
 * Type "." to exit.
 * 
 * @author Mohamed Soliman
 */
public class ParserTestDriver {
	public static final String EXIT_COMMAND = ".";
	public static final String PROMPT = "-> ";

	public static void main(String[] args) {
		try (Scanner input = new Scanner(new InputStreamReader(System.in))) {
			ExpressionTreeGenerator parser = new ExpressionTreeGenerator();
			int numExpressions = 1;

			System.out.println("Test parsing expressions");
			System.out.print(numExpressions + PROMPT);

			while (input.hasNext()) {
				String line = input.nextLine();
				if (line == null || line.equals(EXIT_COMMAND)) {
					break;
				} else {
					try {
						ExpressionTreeNode expression = parser.makeExpression(line);
						System.out.println("Created expression: " + expression);
					} catch (PicassoUserException e) {
						System.out.println("Invalid expression: " + line
								+ "\n --- " + e.getMessage());
					}
				}
				numExpressions++;
				System.out.print(numExpressions + PROMPT);
			}
		}
	}


}
