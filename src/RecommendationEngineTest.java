import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecommendationEngineTest {

    @Test
    public void testIdenticalVectors() {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {1.0, 2.0, 3.0};
        double[] weights = {1.0, 1.0, 1.0};

        double rez = RecommendationEngine.calculateSimilarity(v1, v2, weights);
        assertEquals(1.0, rez, 0.0001);
    }

    @Test
    public void testOrthogonalVectors() {
        double[] v1 = {1.0, 0.0};
        double[] v2 = {0.0, 1.0};
        double[] weights = {1.0, 1.0};

        double rez = RecommendationEngine.calculateSimilarity(v1, v2, weights);
        assertEquals(0.0, rez, 0.0001);
    }

    @Test
    public void testWeightedSimilarity() {
        double[] v1 = {1.0, 1.0};
        double[] v2 = {1.0, 0.0};
        double[] w1 = {0.5, 0.5};

        double rez = RecommendationEngine.calculateSimilarity(v1, v2, w1);
        assertEquals(0.7071, rez, 0.01);
    }

    @Test
    public void testLengthMismatch() {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {1.0, 2.0};
        double[] weights = {1.0, 1.0, 1.0};

        assertThrows(IllegalArgumentException.class, () -> {
            RecommendationEngine.calculateSimilarity(v1, v2, weights);
        });
    }
}
