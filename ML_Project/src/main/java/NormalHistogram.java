public class NormalHistogram extends Histogram {

    private int[] bounds;
    private Histogram h1;
    private double[] normBounds;

    public NormalHistogram() {
        int[] bounds = new int[64];
        this.bounds = bounds;
    }
    
    public NormalHistogram(Histogram h1) {
        this.h1 = h1;
        int[] bounds = h1.getBounds();
        this.bounds = bounds;
        double[] normBounds = findNorm(h1.getLength());
        this.normBounds = normBounds;
    }

    public double[] findNorm(double length) {
        double[] normList = new double[64];
        for(int i = 0; i < 64; ++i) {
            normList[i] = bounds[i]/length;
        }
        return normList;
}
    public double[] getNormalBounds() {
        return normBounds;
    }
    public Histogram getHist() {
        return h1;
    }
    public String getFileName() {
        return h1.getFileName();
    }
}