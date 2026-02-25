public class Image {
    private String fileName;
    private int[] dimensions;
    private NormalHistogram normalHistogram;
    // private NormHist4 normHist4;
    private boolean isNormHist4;
  

    public Image() {
    }

    public Image(String fileName) {
        this.fileName = fileName;
        FileReader imageReader = new FileReader(fileName);
        int[] dimensions = imageReader.getDims();
        this.dimensions = dimensions;
        Histogram histogram = new Histogram(fileName);
        histogram.moveThroughHist();
        NormalHistogram normalHistogram = new NormalHistogram(histogram);
        this.normalHistogram = normalHistogram;
        boolean isNormHist4 = false;
        this.isNormHist4 = isNormHist4;
    }
    // public Image(String fileName, int n) {
    //     this.fileName = fileName;
    //     FileReader imageReader = new FileReader(fileName);
    //     int[] dimensions = imageReader.getDims();
    //     this.dimensions = dimensions;
    //     NormHist4 normHist4 = new NormHist4(fileName);
    //     this.normHist4 = normHist4;
    //     boolean isNormHist4 = true;
    //     this.isNormHist4 = isNormHist4;
    // }

    public String getFileName() {
        return fileName;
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
    public NormalHistogram getNormalHistogram() {
        return normalHistogram;
    }
    // public NormHist4 getNormHist4() {
    //     return normHist4;
    // }
    public boolean getIsNormHist4() {
        return isNormHist4;
    }

}