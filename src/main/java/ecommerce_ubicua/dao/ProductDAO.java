package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Products;

import java.util.List;

public class ProductDAO implements IProductDAO{
    @Override
    public List<Products> listProduct() {
        return List.of();
    }

    @Override
    public boolean searchProductById(Products products) {
        return false;
    }

    @Override
    public boolean addProducts(Products products) {
        return false;
    }

    @Override
    public boolean updateProducts(Products products) {
        return false;
    }

    @Override
    public boolean deleteProducts(Products products) {
        return false;
    }
}
