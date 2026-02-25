// import static org.junit.jupiter.api.Assertions.*;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;


// public class Image_Tester {
//     private Image imageWithHist4;
//     private String testFileName = "example1.pgm";
//     Image image = new Image("class0_1.pgm");
//     @BeforeEach
//     public void setUp() {
        
//     }

//     @Test
//     public void testFileName1() {
//         assertEquals(testFileName, image.getFileName());
//     }
//     @Test
//     public void testFileName2() {
//         assertEquals(testFileName, imageWithHist4.getFileName());
//     }

//     @Test
//     public void testDimensions1() {
//         int[] expectedDimensions = new FileReader(testFileName).getDims();
        
//         assertArrayEquals(expectedDimensions, new int[]{image.getWidth(), image.getHeight(), image.getMax()});
//     }
//     @Test
//     public void testDimensions2() {
//         int[] expectedDimensions = new FileReader(testFileName).getDims();
        
//         assertArrayEquals(expectedDimensions, new int[]{imageWithHist4.getWidth(), imageWithHist4.getHeight(), imageWithHist4.getMax()});
//     }

//     @Test
//     public void testNormalHistogram1() {
//         assertNotNull(image.getNormalHistogram());
//     }
//     @Test
//     public void testNormalHistogram2() {
//         assertNull(imageWithHist4.getNormalHistogram());
//     }
//     @Test
//     public void testIsNormHist41() {
//         assertFalse(image.getIsNormHist4());
//     }
//     @Test
//     public void testIsNormHist42() {
//         assertTrue(imageWithHist4.getIsNormHist4());
//     }

//     @Test
//     public void testGetWidth1() {
//         int expectedWidth = new FileReader(testFileName).getDims()[0];
//         assertEquals(expectedWidth, image.getWidth());
//     }
//     @Test
//     public void testGetWidth2() {
//         int expectedWidth = new FileReader(testFileName).getDims()[0];
//         assertEquals(expectedWidth, imageWithHist4.getWidth());
//     }

//     @Test
//     public void testGetHeight1() {
//         int expectedHeight = new FileReader(testFileName).getDims()[1];
//         assertEquals(expectedHeight, image.getHeight());
//     }
//     @Test
//     public void testGetHeight2() {
//         int expectedHeight = new FileReader(testFileName).getDims()[1];
//         assertEquals(expectedHeight, imageWithHist4.getHeight());
//     }

//     @Test
//     public void testGetMax1() {
//         int expectedMax = new FileReader(testFileName).getDims()[2];
//         assertEquals(expectedMax, image.getMax());
//     }
//     @Test
//     public void testGetMax2() {
//         int expectedMax = new FileReader(testFileName).getDims()[2];
//         assertEquals(expectedMax, imageWithHist4.getMax());
//     }
// }