import java.io.File;
import java.util.LinkedList;
import java.util.concurrent.ExecutionException;

import javax.naming.InvalidNameException;

public class Main {

    public static void main(String[] args){
        // long start = System.currentTimeMillis();
        try {
            if(args.length != 3) {
                throw new Exception();
            }
            String file = args[0];
            // int numOfClusters = Integer.parseInt(args[1]);
            // int comparisonType = Integer.parseInt(args[2]);
       

            LinkedList<File> files = FileReader.getFilesFromArgs(file);
            
            for(File currentFile : files) {
                Checkers.heightWidthChecker(currentFile);
                Checkers.headerChecker(currentFile);
            }
            // LinkedList<Image> images = new LinkedList<Image>();
            // for(File currentFile : files) {
            //     Image image = new Image(currentFile.getName());
            //     images.add(image);
            // }
            // LinkedList<NormalHistogram> normalHistograms = new LinkedList<NormalHistogram>();
            // for(Image image : images) {
            //     NormalHistogram norm = image.getNormalHistogram();
            //     normalHistograms.add(norm);
            // }
            // Perceptron perceptron = new Perceptron(normalHistograms, targetClass);
            // perceptron.updatePerceptron();
            // perceptron.printWeights();
            // long end = System.currentTimeMillis();

            // System.out.println(end - start);  
        }
         
        catch (ArrayIndexOutOfBoundsException e) {
           System.err.println("ERROR, file Not Found");
        }
        catch (InvalidNameException e) {
            System.err.println("ERROR, File header is invalid");
         }
        catch (ArithmeticException e) {
            System.err.println("ERROR, file has incompatable height or width");
        }
        catch(Exception e){
            System.err.println("ERROR, Too many inputs");
        }
           
        
        
     }
    }










    //lynx -dump build/jacocoHtml/index.html

//     // String firstFile = "input_files/204_right.txt";
    //     // String SecondFile = "input_files/error_negative_input.txt";

    //     Histogram FistHist = new Histogram(firstFile);
    //     Histogram SecondHist = new Histogram(SecondFile);

    //     System.out.println(String.format("%.8f", print(FistHist, SecondHist, firstFile,SecondFile)));
    // } catch (Exception e) {
    //     System.err.println("ERROR, file not found/incorrect args");
    // }






