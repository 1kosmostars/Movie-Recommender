package netflix;

import java.util.*;

public class RecommendationEngine {


    public double calculateSimilarity(double[] features1, double[] features2, double[] weights) {
        if (features1 == null || features2 == null || weights == null) {
            throw new IllegalArgumentException("Массивы не могут быть null");
        }
        if (features1.length == 0 || features2.length == 0 || weights.length == 0) {
            throw new IllegalArgumentException("Массивы не могут быть пустыми");
        }
        if (features1.length != features2.length || features1.length != weights.length) {
            throw new IllegalArgumentException(
                    "Массивы должны быть одинаковой длины. " +
                            "features1=" + features1.length +
                            ", features2=" + features2.length +
                            ", weights=" + weights.length
            );
        }

        double dotProduct = 0.0;
        double norm1 = 0.0;
        double norm2 = 0.0;

        for (int i = 0; i < features1.length; i++) {
            double w = weights[i];
            dotProduct += w * features1[i] * features2[i];
            norm1 += w * features1[i] * features1[i];
            norm2 += w * features2[i] * features2[i];
        }

        if (norm1 == 0.0 || norm2 == 0.0) {
            return 0.0;
        }

        return dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }


    public List<Movie> getRecommendations(List<Movie> movies, double[] targetFeatures,
                                          double[] weights, int topN) {
        // Создаём список пар (фильм, сходство) и сортируем по убыванию
        List<Map.Entry<Movie, Double>> scores = new ArrayList<>();

        for (Movie movie : movies) {
            double similarity = calculateSimilarity(movie.getFeatures(), targetFeatures, weights);
            scores.add(new AbstractMap.SimpleEntry<>(movie, similarity));
        }

        scores.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        List<Movie> result = new ArrayList<>();
        for (int i = 0; i < Math.min(topN, scores.size()); i++) {
            result.add(scores.get(i).getKey());
        }

        return result;
    }
}