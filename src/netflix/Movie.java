package netflix;

public class Movie {
    private String name;
    private double[] features;

    public Movie(String name, double[] features) {
        this.name = name;
        this.features = features;
    }

    public String getName() {
        return name;
    }

    public double[] getFeatures() {
        return features;
    }

    @Override
    public String toString() {
        return name;
    }
}