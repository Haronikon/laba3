package second_block;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BeginStringFilterTest {
    @Test
    public void BeginStringFilterTests() {
        BeginStringFilter beginStringFilter1 = new BeginStringFilter("Мама");
        BeginStringFilter beginStringFilter2 = new BeginStringFilter("Площадка");
    }

    @Test(expected = IllegalArgumentException.class)
    public void BeginStringFilterTestNull() {
        BeginStringFilter beginStringFilter = new BeginStringFilter(null);
    }

    @Test
    public void applyTest() {
        BeginStringFilter filter1 = new BeginStringFilter("Мама");
        assertTrue(filter1.apply("Мама мыла"));
    }

    @Test
    public void applyTestNeg() {
        BeginStringFilter filter1 = new BeginStringFilter("мыла");
        assertFalse(filter1.apply("Мама"));
    }


}
