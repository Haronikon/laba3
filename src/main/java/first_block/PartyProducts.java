package first_block;

import first_block.iface.Weightable;
import first_block.piece_products.PackagedPieceProduct;
import first_block.weight_products.PackagedWeightProduct;

import java.util.Arrays;
import java.util.Objects;

public class PartyProducts {
    private String description;
    private Weightable[] products;
    public PartyProducts(String description, Weightable[] products) {
        this.description = description;
        this.products = products;
    }

    public String getDescription() {
        return description;
    }

    public Weightable[] getProducts() {
        return products;
    }

    public double allWeight() {
        double sum = 0;
        for (Weightable product : products) {
            if (product instanceof PackagedWeightProduct packagedWeightProduct) {
                sum += packagedWeightProduct.getBrutto();
            }
            if (product instanceof PackagedPieceProduct packagedPieceProduct) {
                sum += packagedPieceProduct.getBrutto();
            }
        }
        return sum;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PartyProducts that = (PartyProducts) o;
        return Objects.equals(description, that.description) && Objects.deepEquals(products, that.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, Arrays.hashCode(products));
    }
}
