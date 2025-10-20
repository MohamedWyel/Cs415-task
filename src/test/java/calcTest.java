import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {

    @Test
    void sub() {
        assertEquals(2,Calc.sub(4,2));
    }

    @Test
    void multiply() {
        assertEquals(3,Calc.multiply(3,1));
    }
}