import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

public class Checkers_Tester {
     @Test
    public void testValidChecker1() {
        assertEquals(1, Checkers.validChecker("100"));
    }

    @Test
    public void testValidChecker2() {
        assertEquals(-1, Checkers.validChecker("invalid"));
    }

    @Test
    public void testValidChecker3() {
        assertEquals(-1, Checkers.validChecker("300"));
    }

    // @Test
    // public void testClusterChecker() {
    //     assertTrue(Checkers.clusterChecker(10, 5));
    // }


    // @Test
    // public void testArgsChecker1() {
    //     String[] args = {"arg1", "arg2", "arg3"};
    //     assertFalse(Checkers.argsChecker(args));
    // }
    // @Test
    // public void testArgsChecker2() {
    //     String[] args = {"arg1", "arg2"};
    //     assertTrue(Checkers.argsChecker(args));
    // }


    // @Test
    // public void testDimensionsChecker_ValidDimensions() throws Exception {
    //     FileReader file1 = new FileReader("input_files/class1_1.pgm");
    //     FileReader file2 = new FileReader("input_files/class2_1.pgm");

    //     assertTrue(Checkers.dimesionsChecker(file1, file2));
    // }

    // @Test
    // public void testHeightWidthChecker1() {
    //     File validFile = new File("input_files/test/class0_1.pgm");
    //     assertFalse(Checkers.heightWidthChecker(validFile));
    // }


    @Test
    public void testPixelCompare1() {
        FileReader file1 = new FileReader("input_files/class1_1.pgm");
        FileReader file2 = new FileReader("input_files/class2_1.pgm");
        long result = Checkers.pixelCompare(file1, file2);

        assertTrue(result <= 0);
    }

    // @Test
    // public void testPixelCompare2() {
    //     FileReader file1 = new FileReader("input_files/class1_1.pgm");
    //     FileReader file2 = new FileReader("input_files/class1.pgm");

    //     assertEquals(-1, Checkers.pixelCompare(file1, file2));
    // }
}