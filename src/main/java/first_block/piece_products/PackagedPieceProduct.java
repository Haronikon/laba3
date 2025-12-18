package first_block.piece_products;

import first_block.based.Packaging;
import first_block.iface.Weightable;

import java.util.Objects;

public class PackagedPieceProduct extends PieceProduct implements Weightable {
    private int count;
    private Packaging packaging;

    public PackagedPieceProduct(String name, String description, double weightOneProduct, int count, Packaging packaging) {
        super(name, description, weightOneProduct);
        if(count<=0){
            throw new IllegalArgumentException("количество товаров равно или меньше нуля");
        }
        this.count = count;
        this.packaging = packaging;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public double getNetto() {
        return getWeight() * count;
    }

    @Override
    public double getBrutto() {
        return getWeight() * count + packaging.getWeight();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PackagedPieceProduct that = (PackagedPieceProduct) o;
        return count == that.count && Objects.equals(packaging, that.packaging);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), count, packaging);
    }

    public Packaging getPackaging() {
        return packaging;
    }

    public void setPackaging(Packaging packaging) {
        this.packaging = packaging;
    }
    @Override
    public String getName(){
        return getProductName();
    }
}
