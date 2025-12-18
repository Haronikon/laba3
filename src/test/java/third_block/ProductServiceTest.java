package third_block;

import first_block.PartyProducts;
import first_block.based.Packaging;
import first_block.iface.Weightable;
import first_block.piece_products.PackagedPieceProduct;
import first_block.weight_products.PackagedWeightProduct;
import org.junit.Test;
import second_block.BeginStringFilter;
import second_block.FilterCount;

import static org.junit.Assert.assertEquals;

public class ProductServiceTest {
    @Test
    public void countByFilterTest(){
        Packaging packaging = new Packaging("Коробка", 0.2);
        PackagedPieceProduct packagedPieceProduct1 = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,5,packaging);
        PackagedPieceProduct packagedPieceProduct2 = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,5,packaging);
        PackagedWeightProduct packagedWeightProduct = new PackagedWeightProduct("Шампунь","зеленый",
                5,packaging);
        Weightable[] products = {packagedPieceProduct1,packagedPieceProduct2, packagedWeightProduct};
        PartyProducts party = new PartyProducts("общая партия", products);
        double totalWeight = party.allWeight();
        BeginStringFilter beginStringFilter = new BeginStringFilter("Мыло");
        assertEquals(2,ProductService.countByFilter(party, beginStringFilter));

    }
}
