package first_block.weight_products;

import first_block.based.Packaging;
import first_block.iface.Weightable;

import java.util.Objects;

public class PackagedWeightProduct extends WeightProduct implements Weightable {
    private double weightProduct;
    private Packaging packaging;

    public PackagedWeightProduct(String productName, String productDescription, double weightProduct, Packaging packaging) {
        super(productName, productDescription);
        if (weightProduct <= 0) {
            throw new IllegalArgumentException("отрицательный или нулевой вес");
        }
        this.weightProduct = weightProduct;
        this.packaging = packaging;
    }

    @Override
    public double getNetto() {
        return weightProduct;
    }

    public void setWeightProduct(double weightProduct) {
        this.weightProduct = weightProduct;
    }

    @Override
    public double getBrutto() {
        return weightProduct + packaging.getWeight();
    }

    @Override
    public String getName() {
        return getProductName();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PackagedWeightProduct that = (PackagedWeightProduct) o;
        return Double.compare(weightProduct, that.weightProduct) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weightProduct);
    }

    public Packaging getPackaging() {
        return packaging;
    }

    public void setPackaging(Packaging packaging) {
        this.packaging = packaging;
    }
}
