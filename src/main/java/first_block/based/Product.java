package first_block.based;

import java.util.Objects;

public class Product {
    private String productName;
    private String productDescription;

    public Product() {
    }

    public Product(String productName, String productDescription) {
        if (productName == null || productName.equals("")) {
            throw new IllegalArgumentException("name is null or empty");
        }
        if (productDescription == null || productDescription.equals("")) {
            throw new IllegalArgumentException("description is null or empty");
        }
        this.productName = productName;
        this.productDescription = productDescription;
    }

    public Product(Product product) {
        this(product.productName, product.productDescription);
    }

    public String getProductName() {
        return productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setName(String productName) {
        this.productName = productName;
    }

    public void setDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(productName, product.productName) && Objects.equals(productDescription, product.productDescription);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productName, productDescription);
    }

    @Override
    public String toString() {
        return "first_block.based.Product{" +
                "name='" + productName + '\'' +
                ", description='" + productDescription + '\'' +
                '}';
    }
}
