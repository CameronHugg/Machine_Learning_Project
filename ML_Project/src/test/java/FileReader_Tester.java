// import static org.junit.jupiter.api.Assertions.*;

// import java.io.File;
// import java.util.LinkedList;

// import org.junit.jupiter.api.Test;

// public class FileReader_Tester {
//     private FileReader fileReader = new FileReader("input_files/test/class0_1.pgm");
//     private String validFileName = "input_files/test/class0_1.pgm";
//     private String invalidFileName = "stupidIdiot.txt";


//     @Test
//     public void testFileName() {
//         assertEquals(validFileName, fileReader.getFileName());
//     }

//     @Test
//     public void testFileNameWithoutPath() {
//         FileReader reader = new FileReader(validFileName);
//         assertEquals("class0_1.pgm", reader.getFileNameWithoutPath());
//     }

//     @Test
//     public void testScannerWithInvalidFile() {
//         FileReader reader = new FileReader(invalidFileName);
//         assertNull(reader.scanner());
//     }

//     @Test
//     public void testGetFilesFromArgs1() {
//         LinkedList<File> files = FileReader.getFilesFromArgs("input_files/test.txt");  
//         assertFalse(files.isEmpty());
//     }
//     @Test
//     public void testGetFilesFromArgs2() {
//         LinkedList<File> files = FileReader.getFilesFromArgs("input_files/train.txt");  
//         assertEquals("class1_8.pgm", files.getFirst().getName()); 
//     }
//     // @Test 
//     // public void testGetFileFromArgs3() {
//     //     String args = "input_files/correctfiles.txt";
//     //     LinkedList<File> files = new LinkedList<>();
//     //     File ex1 = new File("input_files/class1_1.pgm");
//     //     File ex2 = new File("input_files/class1_2.pgm");
//     //     File ex3 = new File("input_files/class2_1.pgm");
//     //     File ex4 = new File("input_files/class2_2.pgm");
//     //     File ex5 = new File("input_files/class3_1.pgm");
//     //     File ex6 = new File("input_files/class3_2.pgm");
//     //     File ex7 = new File("input_files/class4_1.pgm");
//     //     File ex8 = new File("input_files/class4_2.pgm");
//     //     files.add(ex1);
//     //     files.add(ex2);
//     //     files.add(ex3);
//     //     files.add(ex4);
//     //     files.add(ex5);
//     //     files.add(ex6);
//     //     files.add(ex7);
//     //     files.add(ex8);
//     //     assertEquals(files, FileReader.getFilesFromArgs(args));
//     // }

//     @Test
//     public void testGetFilesreaderomArgsWithInvalidFile() {
//         LinkedList<File> files = FileReader.getFilesFromArgs("notAFile.txt");
//         assertTrue(files.isEmpty());
//     }

//     @Test
//     public void testInvalidFileErrorHandling() {
//         FileReader reader = new FileReader(invalidFileName);
//         assertNull(reader.getDims());
//     }
// }