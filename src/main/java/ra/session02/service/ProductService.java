package ra.session02.service;

import ra.session02.model.entity.Product;
import java.util.List;

public interface ProductService {
    List<Product> getHotProducts();
}
