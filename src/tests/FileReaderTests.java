
package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import picasso.model.Pixmap;
import picasso.view.ButtonPanel;
import picasso.view.commands.FileReader;
import picasso.view.commands.Evaluator;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the FileReader class.
 */
public class FileReaderTests {

	 private ButtonPanel bp;
	 private Evaluator evaluator;
	 private Pixmap pixmap;
	 private FileReader reader;
	 
	 @BeforeEach
	 public void setUp() {
		bp = new ButtonPanel(null);
        evaluator = new Evaluator(bp);
        pixmap = new Pixmap();
        reader = new FileReader(bp, evaluator);
		
	 }
	 
	 public void setExpressionText() throws IOException {
		 Path testFile = Files.createTempFile("test", ".txt");
		 Files.writeString(testFile, "abs(x+y)");
		 
		 reader.execute(pixmap);
	 }

}
