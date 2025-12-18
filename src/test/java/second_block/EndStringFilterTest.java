package second_block;

import org.junit.Test;


import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class EndStringFilterTest {
    @Test
    public void EndStringFilterTests(){
        EndStringFilter endStringFilter1 = new EndStringFilter("Мама");
        EndStringFilter endStringFilter2 = new EndStringFilter("Площадка");
    }
    @Test(expected = IllegalArgumentException.class)
    public void EndStringFilterTestNull(){
        EndStringFilter beginStringFilter = new EndStringFilter(null);
    }
    @Test
    public void applyTest(){
        EndStringFilter filter1 = new EndStringFilter("мыла");
        assertTrue(filter1.apply("Мама мыла"));
    }
    @Test
    public void applyTestNeg(){
        EndStringFilter filter1 = new EndStringFilter("чай");
        assertFalse(filter1.apply("пить кофе"));
    }


}

