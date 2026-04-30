package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CategoryDAOTest {

    private CategoryDAO categoryDAO;
    private Connection mockConnection;
    private PreparedStatement mockStatement;
    private ResultSet mockResultSet;

    @BeforeEach
    void setUp()throws SQLException{

        //Creamos los simulacros mocks
        mockConnection = mock(Connection.class);
        mockStatement = mock(PreparedStatement.class);
        mockResultSet = mock(ResultSet.class);

        //Configurar el comportamiento basico de los mocks
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockStatement);
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);

        //Inyectamos la conexion simulada en el DAO
        categoryDAO = new CategoryDAO(){

            protected  Connection getConexion(){
                return mockConnection;
            }
        };

    }


    @Test
    void listCategory() throws SQLException{

        //Configuramos el comportamiento del ResultSet simulado
        when(mockResultSet.next()).thenReturn(true,false);

        //Simulamos que hay un registro en la base de datos
        when(mockResultSet.getInt("id")).thenReturn(1);
        when(mockResultSet.getString("name")).thenReturn("Hadware");
        when(mockResultSet.getString("description")).thenReturn(null);

        //Ejecutamos el metodo a probar
        List<Category>  result = categoryDAO.listCategory();

        //Validamos(Assertions)
        assertNotNull(result,"La lista no deberia ser null");

        Category category = result.get(0);
        assertEquals("Hadware",category.getName(),"el nombre de la categoria no coincide");
        assertEquals(null,category.getDescription(),"la descripcion no coincide ");

    }

    @Test
    void searchCategoryById() {
    }

    @Test
    void addCategory() {
    }

    @Test
    void updateCategory() {
    }

    @Test
    void deleteCategory() {
    }
}