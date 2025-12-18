package first_block.piece_products;

import first_block.based.Product;

import java.util.Objects;

public class PieceProduct extends Product {
    private double weightOneProduct;

    public PieceProduct(String name, String description, double weightOneProduct) {
        super(name, description);
        if (weightOneProduct <= 0) {
            throw new IllegalArgumentException("weight is a negative or a zero");
        }
        this.weightOneProduct = weightOneProduct;
    }

    public PieceProduct(PieceProduct pieceProduct) {
        super(pieceProduct.getProductName(), pieceProduct.getProductDescription());
        this.weightOneProduct = pieceProduct.getWeight();
    }


    public double getWeight() {
        return weightOneProduct;
    }

    public void setWeight(double weightOneProduct) {
        this.weightOneProduct = weightOneProduct;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PieceProduct that = (PieceProduct) o;
        return Double.compare(weightOneProduct, that.weightOneProduct) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weightOneProduct);
    }

    @Override
    public String toString() {
        return "first_block.piece_products.PieceProduct{" + "name: " + getProductName() + "description: " + getProductDescription() +
                "weight=" + weightOneProduct +
                '}';
    }
}
