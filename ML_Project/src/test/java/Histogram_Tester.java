// import static org.junit.jupiter.api.Assertions.*;

// import org.junit.jupiter.api.Test;

// public class Histogram_Tester {
//     @Test
//     public void boundsTest1() {
//         Histogram histogram = new Histogram();
//         int[] expected = {};
//         assertEquals(expected.length, histogram.getBounds().length);
//     }
//     @Test
//     public void boundsTest2() {
//         Histogram histogram = new Histogram("input_files/example1.pgm");
//         int[] expected = new int[64];
//         assertEquals(expected.length, histogram.getBounds().length);
//     }
//     @Test
//     public void testIncrement1() {
//         Histogram histogram = new Histogram();
//         int[] newBounds = {1,2,3,4};
//         histogram.setBounds(newBounds);
//         int expected = 1;
//         assertEquals(expected, histogram.getBounds()[0]);
//     }
// }