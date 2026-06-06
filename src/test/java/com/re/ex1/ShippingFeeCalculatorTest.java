package com.re.ex1;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void testWeightLessOrEqual1kgAndDistanceLessThan10km() {
        double fee = calculator.calculateFee(1, 5);
        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void testWeightIntegerGreaterThan1kgAndDistanceBetween10And50km() {
        double fee = calculator.calculateFee(3, 30);
        assertThat(fee).isEqualTo(220000);
    }

    @Test
    void testWeightFractionalAndDistanceGreaterThan50km() {
        double fee1 = calculator.calculateFee(1.5, 60);
        assertThat(fee1).isEqualTo(300000);

        double fee2 = calculator.calculateFee(2.3, 100);
        assertThat(fee2).isEqualTo(470000);
    }

    @Test
    void testBoundaryDistanceExactly10kmAnd50km() {
        double fee10 = calculator.calculateFee(1, 10);
        assertThat(fee10).isEqualTo(100000);

        double fee50 = calculator.calculateFee(1, 50);
        assertThat(fee50).isEqualTo(250000);
    }

    @Test
    void testInvalidInputThrowsException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 5))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> calculator.calculateFee(5, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
