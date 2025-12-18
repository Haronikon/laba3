package first_block.weight_products;

import first_block.based.Product;

public class WeightProduct extends Product {
    public WeightProduct(){
        super();
    }
    public WeightProduct(String productName, String productDescription){
        super(productName,productDescription);
    }
    public WeightProduct(WeightProduct weightProduct){
        super(weightProduct);
    }
}
