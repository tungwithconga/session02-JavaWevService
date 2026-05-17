package ra.session02.service.impl;

import org.springframework.stereotype.Service;
import ra.session02.model.entity.Product;
import ra.session02.service.ProductService;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public List<Product> getHotProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("HP001", "Áo thun 'Code is Life'", 199000));
        products.add(new Product("HP002", "Móc khóa 'Bug Free'", 99000));
        return products;
    }
}
