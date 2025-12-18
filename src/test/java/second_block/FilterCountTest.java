package second_block;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class FilterCountTest {
    @Test
    public void FilterCountTests(){
        FilterCount FilterCount1 = new FilterCount(5);
        FilterCount FilterCount2 = new FilterCount(10);
    }
    @Test(expected = IllegalArgumentException.class)
    public void FilterCountTestNull(){
        FilterCount FilterCount = new FilterCount(-2);
    }
    @Test
    public void applyTestTrue(){
        FilterCount filter1 = new FilterCount(7);
        assertTrue(filter1.apply("Мама"));
    }
    @Test
    public void applyTestFalse(){
        FilterCount filter1 = new FilterCount(5);
        assertFalse(filter1.apply("Локомотив"));
    }
}
