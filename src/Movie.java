public class Movie {
    private String title;
    private double[] features;

    public Movie(String title, double[] features) {
        this.title = title;
        this.features = features;
    }

    public String getTitle() {
        return title;
    }

    public double[] getFeatures() {
        return features;
    }
}
