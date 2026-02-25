import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javax.naming.InvalidNameException;

public class Checkers extends CS_214_Project{

    public static int validChecker(String input) {
        int inputNumber = -1;
        try {
            inputNumber = Integer.parseInt(input);
        } catch (Exception e) {
            System.err.println("ERROR, invalid input type");
            return -1;
        }
        try {
            if(inputNumber < 0 || inputNumber > 255) {
                throw new Exception();
            }
        } catch (Exception e) {
            System.err.println("ERROR, input number is out of acceptable range (0-255)");
            return -1;
        }
        return 1;
    }
    // public static boolean clusterChecker(int images, int clusters) throws ArithmeticException{
    //     if(clusters > images) {
    //         throw new ArithmeticException();
    //     }
    //     return true;
    // }
    public static boolean argsChecker(String[] args) throws ArrayIndexOutOfBoundsException {
        try {
            if(args.length == 2) {
                return true;
            }
            else {
                throw new ArrayIndexOutOfBoundsException();
            }
        } catch (Exception e) {
            System.err.println("ERROR, invalid args length");
            return false;
            }
        }

    public static boolean dimesionsChecker(FileReader file1, FileReader file2) throws Exception{
        if(file1.getHeight() != file2.getHeight() || file1.getWidth() != file2.getWidth()) {
            throw new Exception();
            } 
        return true;
    }
    public static boolean heightWidthChecker(File file) throws ArithmeticException {
        FileReader reader = new FileReader(file.getName());
        if(reader.getHeight() != 128 || reader.getWidth() != 128) {
            throw new ArithmeticException();
        }
        return true;
    }
    public static long pixelCompare(FileReader file1, FileReader file2) {
        try {
            dimesionsChecker(file1, file2);
        } catch (Exception e) {
            System.err.println("ERROR, invalid dimensions");
            return -1;
        }
        long sum = 0;
     
        Scanner scanner1 = file1.scanner();
        Scanner scanner2 = file2.scanner();
        FileReader.skipdims(scanner1);
        FileReader.skipdims(scanner2);
        try {            
            // for(int i = 3 ; i < file1.getLength(); ++i) {
            //    sum += (long)Math.pow(Long.parseLong(scanner1.next()) + Long.parseLong(scanner2.next()), 2);
            // }
            while(scanner1.hasNext() && scanner2.hasNext()) {
                sum += (long)Math.pow(Integer.parseInt(scanner1.next()) - Integer.parseInt(scanner2.next()), 2);
            }
        } catch (Exception e) {
            System.err.println(e.getLocalizedMessage());
            System.err.println("ERROR, invalid format (pixelCompare)");
        }
        return sum;
    }

    public static int headerChecker(File file) throws InvalidNameException {
        int returnInt = 0;
        try {
            Scanner scanner = new Scanner(file);
            if(scanner.next().equals("P2")) {
                returnInt = 1;
                scanner.close();
                return returnInt;
            }
            else {
                scanner.close();
                throw new InvalidNameException();
            }
        } catch (FileNotFoundException e) {
            System.err.println("ERROR, cannot make scanner CHECKERS headerChecker");
            return -1;
        }
    }
}