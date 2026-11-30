import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestOperation {

    @BeforeEach
    void setUp() throws Exception {
       
    }

    @Test
    void testAdd() {
        Calculator c1 = new Calculator(5,3);
        assertEquals(c1.addNumber(),8);
    }
   
    @Test
    void testSubtract() {
        Calculator c1 = new Calculator(5,3);
        assertEquals(c1.subNumber(),2);
    }
   
    @Test
    void testMultiply() {
        Calculator c1 = new Calculator(5,3);
        assertEquals(c1.mulNumber(),15);
    }

}
