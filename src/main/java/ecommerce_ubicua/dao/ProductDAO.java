package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Category;
import ecommerce_ubicua.dominio.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static ecommerce_ubicua.conexion.Conexion.getConexion;

public class ProductDAO implements IProductDAO{
    @Override
    public List<Product> listProduct() {
        List<Product> products = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        var sql ="SELECT * FROM PRODUCTS ORDER BY id";
        try {
            ps =con.prepareStatement(sql);
            rs =ps.executeQuery();
            while(rs.next()){
                var product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getFloat("price"));
                product.setStock_quantity(rs.getInt("stock_quantity"));
                product.setImage(rs.getString("image"));

                int catId = rs.getInt("category_id");
                Category category = new Category();
                category.setId(catId);
                product.setCategory(category);

                products.add(product);
            }
        } catch (Exception e) {
           // System.out.println("Error al listar productos : " + e.getMessage());
            e.printStackTrace();
        }finally {
            try{
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return products;
    }

    @Override
    public boolean searchProductById(Product products) {
        return false;
    }

    @Override
    public boolean addProducts(Product products) {
        return false;
    }

    @Override
    public boolean updateProducts(Product products) {
        return false;
    }

    @Override
    public boolean deleteProducts(Product products) {
        return false;
    }

    public static void main(String[] args) {
        //listar productos
        System.out.println("**** Listar productos***");
        IProductDAO productDAO = new ProductDAO();
        var products = productDAO.listProduct();
        products.forEach(System.out::println);
    }
}
