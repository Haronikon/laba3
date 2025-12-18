package first_block;

import first_block.based.Packaging;
import first_block.iface.Weightable;
import org.junit.Test;
import first_block.piece_products.PackagedPieceProduct;
import first_block.weight_products.PackagedWeightProduct;

import static org.junit.Assert.assertEquals;

public class PartyProductsTest {
    @Test
    public void PartyProductsTests(){
        Packaging packaging = new Packaging("Коробка", 0.2);
        PackagedPieceProduct packagedPieceProduct = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,5,packaging);
        PackagedWeightProduct packagedWeightProduct = new PackagedWeightProduct("Шампунь","зеленый",
                5,packaging);
        Weightable[] products = {packagedPieceProduct, packagedWeightProduct};
        PartyProducts party = new PartyProducts("общая партия", products);
    }
    @Test
    public void allWeightTest() {
        Packaging packaging = new Packaging("Коробка", 1);
        PackagedPieceProduct packagedPieceProduct = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,5,packaging);
        PackagedWeightProduct packagedWeightProduct = new PackagedWeightProduct("Шампунь","зеленый",
                5,packaging);
        Weightable[] products = {packagedPieceProduct, packagedWeightProduct};
        PartyProducts party = new PartyProducts("общая партия", products);
        double totalWeight = party.allWeight();
        assertEquals(12, totalWeight, 0.01);
    }

}
