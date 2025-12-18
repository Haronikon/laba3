package first_block;

import org.junit.Test;
import first_block.piece_products.PieceProduct;

public class PieceProductTest {
    @Test
    public void pieceProductTest(){
        PieceProduct pieceProduct = new PieceProduct("Мыло","жидкое",1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void pieceProductTestWrong(){
        PieceProduct pieceProduct1 = new PieceProduct("Мыло","жидкое",0);
        PieceProduct pieceProduct2 = new PieceProduct("Мыло","",1);
        PieceProduct pieceProduct3 = new PieceProduct("","жидкое",1);
    }
}
