import java.util.LinkedList;

public class Perceptron {
    private final int targetClass;
    private double[] weights;
    private double bias;
    private double d;
    private double y;
    private LinkedList<NormalHistogram> normalHistograms;
    private final int epochs = 100;

    public Perceptron(LinkedList<NormalHistogram> normalHistograms, int targetClass) {
        this.targetClass = targetClass;
        this.normalHistograms = normalHistograms;
        double[] weights = new double[64];
        this.weights = weights;
        int bias = 0;
        this.bias = bias;
        double y = 0;
        this.y = y;
        int d = 0;
        this.d = d;
        
    }
    public void updateHist(NormalHistogram normalHistogram) {
        double[] h = normalHistogram.getNormalBounds();
        setD(normalHistogram.getFileName());
            updateY(h);
            updateWeights(h);
            updateBias();
        }
    
    public void updatePerceptron() {
        for(int i = 0; i < epochs; ++i) {
            for(NormalHistogram normalHistogram : normalHistograms) {
                updateHist(normalHistogram); 
            }
        }
    }  
    public void updateY(double[] h) {
        double result = 0;
        for(int i  = 0; i < weights.length; ++i) {
            result += (weights[i] * h[i]);
        }
        y = result + bias;
    }

    public void updateWeights(double[] h) {
        for(int i = 0; i < weights.length; ++i) {
            weights[i] += (d - y) * h[i];
        }
    }
    
    public void updateBias() {
        bias += (d - y);
    }
    public void setD(String fileName) {
        try{
            int target = Integer.parseInt(fileName.substring(5,6));
            if(target == targetClass) {
                d = 1.0;
            }
            else {
                d = -1.0;
            }
        }
        catch(Exception e) {
            System.err.println("ERROR, Could not parse int from fileName");
            d = 0.0;
        }
    }
    public void printWeights() {
        for(int i = 0; i < weights.length; ++i) {
            System.out.print(String.format("%.6f ", weights[i]));
        }
        System.out.println(String.format("%.6f", bias));
    }

    public double[] getWeights(){
        return weights;
    }
    public double getBias() {
        return bias;
    }
    public double getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    public double getD() {
        return d;
    }
}
