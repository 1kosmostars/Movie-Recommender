package netflix;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecommendationEngineTest {

    private RecommendationEngine engine;

    @BeforeEach
    void setUp() {
        engine = new RecommendationEngine();
    }

    @Test
    void testIdenticalVectors() {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {1.0, 2.0, 3.0};
        double[] w  = {1.0, 1.0, 1.0};

        double result = engine.calculateSimilarity(v1, v2, w);
        assertEquals(1.0, result, 0.0001);
    }


    @Test
    void testOrthogonalVectors() {
        double[] v1 = {1.0, 0.0};
        double[] v2 = {0.0, 1.0};
        double[] w  = {1.0, 1.0};

        double result = engine.calculateSimilarity(v1, v2, w);
        assertEquals(0.0, result, 0.0001);
    }


    @Test
    void testWeightedSimilarity() {
        double[] v1 = {1.0, 1.0};
        double[] v2 = {1.0, 0.0};
        double[] w1 = {0.5, 0.5};

        double result = engine.calculateSimilarity(v1, v2, w1);
        assertEquals(0.7071, result, 0.01);

        // Случай Б: высокий вес для первой характеристики
        double[] w2 = {10.0, 0.1};
        double resultHighWeight = engine.calculateSimilarity(v1, v2, w2);
        // При высоком весе первой (совпадающей) характеристики результат ближе к 1.0
        assertTrue(resultHighWeight > result,
                "Высокий вес совпадающей характеристики должен давать более высокий балл");
    }


    @Test
    void testLengthMismatch() {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {1.0, 2.0};
        double[] w  = {1.0, 1.0, 1.0};

        assertThrows(IllegalArgumentException.class,
                () -> engine.calculateSimilarity(v1, v2, w));
    }
}
