package first_block;

import first_block.based.Packaging;
import org.junit.Test;

public class PackagingTest {
    @Test
    public void productPackagingTest() {
        Packaging packaging = new Packaging("коробка", 12);
    }

    @Test(expected = IllegalArgumentException.class)
    public void productPackagingTestWrong() {
        Packaging packaging1 = new Packaging("", 1);
        Packaging packaging2 = new Packaging(null, 0);
        Packaging packaging3 = new Packaging("АВн", -6);
    }

}
