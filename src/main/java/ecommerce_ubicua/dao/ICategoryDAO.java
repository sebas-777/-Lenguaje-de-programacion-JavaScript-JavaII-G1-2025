package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Category;

import java.util.List;

public interface ICategoryDAO {

    List<Category> listCategory();
    boolean searchCategoryById(Category category);
    boolean addCategory(Category category);
    boolean updateCategory(Category category);
    boolean deleteCategory(Category category);

}
