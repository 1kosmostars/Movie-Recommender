package netflix;

import java.io.*;
import java.util.*;

public class CsvReader {

    private List<Movie> movies = new ArrayList<>();
    private String[] featureNames;
    private double[] weights;

    public void load(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        int lineIndex = 0;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");

            if (lineIndex == 0) {
                // Первая строка — заголовки (пропускаем первый столбец "name")
                featureNames = Arrays.copyOfRange(parts, 1, parts.length);

            } else if (lineIndex == 1) {
                // Вторая строка — веса
                weights = new double[parts.length - 1];
                for (int i = 1; i < parts.length; i++) {
                    weights[i - 1] = Double.parseDouble(parts[i].trim());
                }

            } else {
                // Остальные строки — фильмы
                String name = parts[0].trim();
                double[] features = new double[parts.length - 1];
                for (int i = 1; i < parts.length; i++) {
                    features[i - 1] = Double.parseDouble(parts[i].trim());
                }
                movies.add(new Movie(name, features));
            }

            lineIndex++;
        }

        reader.close();
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public String[] getFeatureNames() {
        return featureNames;
    }

    public double[] getWeights() {
        return weights;
    }
}