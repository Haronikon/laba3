package first_block;

import first_block.based.Product;
import org.junit.Test;

public class ProductTest {
    @Test
    public void productTest(){
        Product product = new Product("Шампунь","детский");
    }
    @Test(expected = IllegalArgumentException.class)
    public void productTestWrong(){
        Product product1 = new Product("","от 15 лет");
        Product product2 = new Product(null,"ррр");
        Product product3 = new Product("АВн","");
    }
}
