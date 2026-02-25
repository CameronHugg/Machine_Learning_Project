import java.io.IOException;
import java.util.Scanner;

public class Histogram{

    private int[] bounds;
    private int[] quarter;
    private int length;
    FileReader reader;
    private String fileName;


    public Histogram() {
        int[] bounds = {};
        this.bounds = bounds;
    }

    public Histogram(String fileName) {
        this.fileName = fileName;
        FileReader reader = new FileReader(fileName);
        this.reader = reader;
        this.bounds = new int[64];
        this.length = reader.getLength();
    }
    public Histogram(String fileName, int[] quarter) {
        this.quarter = quarter;
        FileReader reader = new FileReader(fileName);
        this.reader = reader;
        int[] bounds = new int[64];
        this.bounds = bounds;
        moveThroughHist(quarter);
        this.bounds = bounds;
        this.length = reader.getLength();
    }

    public int[] getBounds() {
        return this.bounds;
    }

    public int getLength() {
        return length - 4;
    }
    public boolean pixelChecker() throws ArrayIndexOutOfBoundsException {
        if((reader.getHeight() * reader.getWidth()) != getLength()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return true;
    }

    public void counter(int inputNumber) {
        try {
            int posInArray = Math.floorDiv(inputNumber, 4);
            increment(posInArray);
        } catch (Exception e) {
            System.err.println("ERROR, ints out of range");
        }
    }

    public void increment(int i) {
        bounds[i] += 1;
    }
    public void setBounds(int[] bounds) {
        this.bounds = bounds;
    }
    public void moveThroughHist() {
        try {
            Scanner scanner = reader.scanner();
            Scanner lengthChecker = reader.scanner();
            if(lengthChecker.next() == null) {
                throw new IOException();
            }    
            lengthChecker.close();

            scanner.next();
            scanner.next();
            scanner.next();
            scanner.next();
            while(scanner.hasNext()) {
                String currentStr = scanner.next();
                int valid = Checkers.validChecker(currentStr);
                if(valid == -1) {
                    break;
                }
                int currentInt = Integer.parseInt(currentStr);
                
                counter(currentInt);
            }
            scanner.close();
        } 
        catch (IOException e) {
            System.err.println("ERROR, Empty File");
        }
    }
    public void moveThroughHist(int[] quarter) {
        try {
            Scanner scanner = reader.scanner();
            Scanner lengthChecker = reader.scanner();
            if(lengthChecker.next() == null) {
                throw new IOException();
            }    
            lengthChecker.close();

            for(int i = 0; i < quarter.length; ++i) {
                int currentInt = quarter[i];
                int valid = Checkers.validChecker(currentInt + "");
                if(valid == -1) {
                    break;
                }
                counter(currentInt);
            }
            scanner.close();
        } 
        catch (IOException e) {
            System.err.println("ERROR, Empty File");
        }
    }
    public String getFileName() {
        return fileName;
    }
}