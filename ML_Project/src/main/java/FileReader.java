import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;



public class FileReader{

    //private Scanner fileReader;
    private String fileName;
    private int[] dimensions;
    private int length;

    public FileReader(String fileName) {
        this.fileName = fileName;
        int length = returnFileLength();
        this.length = length;
        try {
            int[] dimesions = widthHeightMax();
            this.dimensions = dimesions;
        } catch (FileNotFoundException e) {
            System.err.println("ERROR, file not found");
        }
    }

    public Scanner scanner() {
        try {
            File file = new File("input_files/" + fileName.trim());
            Scanner sc = new Scanner(file);
            return sc;
        } catch (FileNotFoundException e) {
            System.err.println("ERROR, File Not found");
        }
        return null;
    }
    public static void skipdims(Scanner scanner) {
        for(int i = 0; i < 4; ++i) {
            scanner.next();
        }
    }

    private int[] widthHeightMax() throws FileNotFoundException {
        int[] valHolder = new int[3];
        Scanner scanner = scanner();
        try {
            scanner.next();
        for(int i = 0; i < 3; ++i) {
            valHolder[i] = scanner.nextInt();
        }
        scanner.close();
        return valHolder;
        } catch (Exception e) {
           System.err.println("ERROR, invalid file content");
           return null;
        }
    }
    private int returnFileLength() {
        int length = 0;
        try{
            Scanner counter = scanner();
            while(counter.hasNext()) {
                length++;
                counter.next();
            }
            return length;
        }
        catch (Exception e) {
            System.err.println("ERROR, cannot make scanner");
            return -1;
        }
    }
    public static LinkedList<File> getFilesFromArgs(String args) {
        LinkedList<File> files = new LinkedList<>();;
        File fileOfFiles = new File(args);
        LinkedList<String> filesAsString = new LinkedList<>();
        try {
            Scanner scanner = new Scanner(fileOfFiles);
            while(scanner.hasNext()) {
                String currentFile = scanner.nextLine().trim();
                filesAsString.add(currentFile);
            }
            Collections.sort(filesAsString);
            for(String currentFile : filesAsString){
                File file = new File(currentFile);
                files.add(file);
            }
            scanner.close();
        } 
        catch (FileNotFoundException e) {
            System.err.println("ERROR, invalid argument provided");
        }
        catch (Exception e) {
            System.err.println("ERROR, invalid files in arg file");
        }
        return files;
    }
    public int getWidth() {
        return dimensions[0];
    }
    public int getHeight() {
        return dimensions[1];
    }
    public int getMax() {
        return dimensions[2];
    }
    public int getLength() {
        return length;
    }
    public String getFileNameWithoutPath() {
        try {
            File file = new File(fileName);
            return file.getName();
        } catch (Exception e) {
            System.err.println("ERROR, file name not found");
        }
        return "not found";
    }
    public String getFileName() {
        return fileName;
    }
    public int[] getDims() {
        return dimensions;
    }


    
}   