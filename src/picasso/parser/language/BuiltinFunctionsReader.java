package picasso.parser.language;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Handles reading the available built-in functions from a configuration file.
 * 
 * @author Mohamed Soliman
 */
public class BuiltinFunctionsReader {

	private static List<String> functionsList;
	private static String FUNCTIONS_CONF_FILE = "conf/functions.conf";

	/**
	 * Get the list of built-in function names
	 * 
	 * @return the list of built-in function names
	 */
	public static List<String> getFunctionsList() {
		if (functionsList == null) {
			readFunctionsFromFile();
		}
		return functionsList;
	}

	/**
	 * Reads the function names from the configuration file.
	 */
	private static void readFunctionsFromFile() {
		functionsList = new ArrayList<>();
		try (Scanner reader = new Scanner(new File(FUNCTIONS_CONF_FILE))) {
			while (reader.hasNextLine()) {
				String function = reader.nextLine().trim();
				if (!function.isBlank()) {
					functionsList.add(function);
				}
			}
		} catch (FileNotFoundException e) {
			System.err.println("Functions config file not found: " + FUNCTIONS_CONF_FILE);
		}
	}

}
