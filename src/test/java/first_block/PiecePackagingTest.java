package first_block;

import first_block.based.Packaging;
import org.junit.Test;
import first_block.piece_products.PackagedPieceProduct;

import static org.junit.Assert.assertEquals;

public class PiecePackagingTest {

    @Test
    public void PieceProductPackagingTests(){
        Packaging packaging = new Packaging("коробка",10);
        PackagedPieceProduct packagedPieceProduct = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,5,packaging);

    }
    @Test(expected = IllegalArgumentException.class)
    public void PieceProductPackagingTestsNeg(){
        Packaging packaging = new Packaging("коробка",10);
        PackagedPieceProduct packagedPieceProduct = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,0,packaging);
    }
    @Test
    public void getNettoTest(){
        Packaging packaging = new Packaging("коробка",10);
        PackagedPieceProduct packagedPieceProduct = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,5,packaging);

        assertEquals(5, packagedPieceProduct.getNetto(),0.1);
    }
    @Test
    public void getBruttoTest(){
        Packaging packaging = new Packaging("коробка",10);
        PackagedPieceProduct packagedPieceProduct = new PackagedPieceProduct("Мыло", "жидкое",
                1 ,5,packaging);

        assertEquals(15, packagedPieceProduct.getBrutto(),0.1);
    }

}
