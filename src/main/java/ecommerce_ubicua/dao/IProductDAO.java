package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Product;

import java.util.List;

public interface IProductDAO {

    List<Product> listProduct();
    boolean searchProductById(Product products);
    boolean addProducts(Product products);
    boolean updateProducts(Product products);
    boolean deleteProducts(Product products);

}
