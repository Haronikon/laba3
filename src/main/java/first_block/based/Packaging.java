package first_block.based;

import java.util.Objects;

public class Packaging {
    private String packageName;
    private double packageWeight;

    public Packaging(String packageName, double packageWeight) {
        if (packageName == null || packageName.equals("")) {
            throw new IllegalArgumentException("name is null or empty");
        }
        if (packageWeight <= 0) {
            throw new IllegalArgumentException("weight is negative or zero");
        }
        this.packageName = packageName;
        this.packageWeight = packageWeight;
    }

    public String getName() {
        return packageName;
    }

    public double getWeight() {
        return packageWeight;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public void setWeight(double packageWeight) {
        this.packageWeight = packageWeight;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Packaging that = (Packaging) o;
        return Double.compare(packageWeight, that.packageWeight) == 0 && Objects.equals(packageName, that.packageName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(packageName, packageWeight);
    }

    @Override
    public String toString() {
        return "first_block.based.ProductPackaging{" + "name='" + packageName + '\'' + ", weight=" + packageWeight + '}';
    }
}
