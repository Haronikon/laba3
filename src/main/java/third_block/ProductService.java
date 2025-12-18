package third_block;

import first_block.PartyProducts;
import first_block.iface.Weightable;
import second_block.Filter;

public class ProductService {
    public static int countByFilter(PartyProducts partyProducts, Filter filter){
        int count = 0;
        for(Weightable product : partyProducts.getProducts()){
            if(filter.apply(product.getName())){
                count++;
            }

        }
        return count;

    }

}
