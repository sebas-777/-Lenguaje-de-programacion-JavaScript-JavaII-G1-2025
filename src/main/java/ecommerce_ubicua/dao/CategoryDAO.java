package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Category;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static ecommerce_ubicua.conexion.Conexion.getConexion;

public class CategoryDAO implements ICategoryDAO {

    @Override
    public List<Category> listCategory() {
        List<Category> categories = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        var sql = "SELECT * FROM CATEGORIES ORDER BY id";
        try{
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()){
                var category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
                categories.add(category);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally{
            try{
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return categories;
    }

    @Override
    public boolean searchCategoryById(Category category) {
        return false;
    }

    @Override
    public boolean addCategory(Category category) {
        return false;
    }

    @Override
    public boolean updateCategory(Category category) {
        return false;
    }

    @Override
    public boolean deleteCategory(Category category) {
        return false;
    }

    public static void main(String[] args) {

        // listar categorias
        System.out.println("*** Listar categorias ***");
        ICategoryDAO categoryDAO = new CategoryDAO();
        var categories = categoryDAO.listCategory();
        categories.forEach(System.out::println);
    }
}
