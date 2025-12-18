package first_block;

import first_block.based.Product;
import first_block.based.Packaging;
import org.junit.Test;
import first_block.weight_products.PackagedWeightProduct;

import static org.junit.Assert.assertEquals;

public class WeightPackagingTest {
    @Test
    public void WeightProductPackagingTests(){
        Packaging packaging = new Packaging("пакет",10);
        PackagedWeightProduct packagedWeightProduct = new PackagedWeightProduct("Шампунь","зеленый",
                5,packaging);
    }
    @Test(expected = IllegalArgumentException.class)
    public void WeightProductPackagingTestsException(){
        Product product = new Product("шампунь","зеленый");
        Packaging packaging = new Packaging("пакет",10);
        PackagedWeightProduct packagedWeightProduct = new PackagedWeightProduct("Шампунь","зеленый",
                -2,packaging);
    }
    @Test
    public void getNettoTest(){
        Product product = new Product("шампунь","зеленый");
        Packaging packaging = new Packaging("пакет",10);
        double weightProduct = 6;
        PackagedWeightProduct packagedWeightProduct = new PackagedWeightProduct("Шампунь","зеленый",
                6,packaging);
        assertEquals(6, packagedWeightProduct.getNetto(),0.01);
    }
    @Test
    public void getBruttoTest(){
        Product product = new Product("шампунь","зеленый");
        Packaging packaging = new Packaging("пакет",10);
        double weightProduct = 6;
        PackagedWeightProduct packagedWeightProduct = new PackagedWeightProduct("Шампунь","зеленый",
                6,packaging);
        assertEquals(16, packagedWeightProduct.getBrutto(),0.01);
    }

}
