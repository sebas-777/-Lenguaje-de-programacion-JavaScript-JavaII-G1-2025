package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Products;

import java.util.List;

public interface IProductDAO {

    List<Products> listProduct();

    boolean searchProductById(Products products);
    boolean addProducts(Products products);
    boolean updateProducts(Products products);
    boolean deleteProducts(Products products);

}
