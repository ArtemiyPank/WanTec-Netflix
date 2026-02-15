import java.util.ArrayList;
import java.util.List;

public class RecommendationEngine {

    public static double calculateSimilarity(double[] features1, double[] features2, double[] weights) {
        if (features1 == null || features2 == null || weights == null) {
            throw new IllegalArgumentException("Arrays must not be null");
        }
        if (features1.length == 0 || features2.length == 0 || weights.length == 0) {
            throw new IllegalArgumentException("Arrays must not be empty");
        }
        if (features1.length != features2.length || features1.length != weights.length) {
            throw new IllegalArgumentException("Arrays must have the same length");
        }

        double a = 0.0;
        double b = 0.0;
        double c= 0.0;

        for (int i = 0; i < features1.length; i++) {
            double w = weights[i];
            a += w * features1[i] * features2[i];
            b += w * features1[i] * features1[i];
            c += w * features2[i] * features2[i];
        }

        if (b == 0.0 || c == 0.0) {
            return 0.0;
        }

        return a / (Math.sqrt(b) * Math.sqrt(c));
    }

    public static List<Movie> getRecommendations(List<Movie> movies, double[] targetFeatures, double[] weights, int count) {
        List<Movie> sortedMovies = new ArrayList<>(movies);

        sortedMovies.sort((m1, m2) -> {
            double vec1 = calculateSimilarity(m1.getFeatures(), targetFeatures, weights);
            double vec2 = calculateSimilarity(m2.getFeatures(), targetFeatures, weights);
            return Double.compare(vec2, vec1);
        });

        return sortedMovies.subList(0, Math.min(count, sortedMovies.size()));
    }
}
