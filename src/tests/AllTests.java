package tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

/**
 * Master test suite that runs all Picasso tests.
 * 
 * To run all tests, run this class as a JUnit test.
 * 
 * @author Mohamed Soliman
 */
@Suite
@SuiteDisplayName("Picasso Complete Test Suite")
@SelectClasses({
    // Core Expression Tests
    RGBColorTest.class,
    EvaluatorTests.class,
    
    // Parser Tests
    TokenizerTest.class,
    SemanticAnalyzerTest.class,
    ExpressionTreeGeneratorTests.class,
    
    // Unary Function Tests
    AbsoluteTests.class,
    AtanTests.class,
    CeilTests.class,
    ClampTests.class,
    CosTests.class,
    ExpTests.class,
    FloorTests.class,
    LogTests.class,
    SinTests.class,
    TanTests.class,
    WrapTests.class,
    NegationTests.class,
    
    // Binary Operation Tests
    AdditionTests.class,
    SubtractionTests.class,
    MultiplicationTests.class,
    DivisionTests.class,
    ExponentiationTests.class,
    ModuloTests.class,
    
    // Color Conversion Tests
    RgbToYCrCbTests.class,
    YCrCbToRGBTests.class,
    
    // Image Tests
    ImageTests.class,
    ImageWrapTests.class,
    ImageClipTests.class,
    
    // Perlin Noise Tests
    PerlinBWTests.class,
    PerlinColorTests.class,
    
    // Variable & Assignment Tests
    AssignmentTests.class,
    
    // Random & Generator Tests
    RandomFunctionTests.class,
    RandomExpressionGeneratorTests.class,
    
    // Error Handling Tests
    ErrorParsedEvaluatedTests.class,
    ErrorHandlingTests.class,
    
    // Learning Mode Tests
    LearningExpressionTreeGeneratorTest.class,
    LearningEvaluatorTest.class,
    
    // Model Tests
    PixmapTests.class
})
public class AllTests {
    // This class is just a holder for the annotations above
}

