package ecommerce_ubicua.dao;

import ecommerce_ubicua.dominio.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;


class ProductDAOTest {
    private  ProductDAO productDAO;
    private Connection mockConnection;
    private PreparedStatement mockStatement;
    private ResultSet mockResultSet;

    @BeforeEach
    void setUp() throws SQLException{

        //Creamos los simulacros mocks
        mockConnection = mock(Connection.class);
        mockStatement = mock(PreparedStatement.class);
        mockResultSet = mock(ResultSet.class);

        //configurar el comportamiento basico de los mocks
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockStatement);
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);


        //Inyectamos la conexion simulada en el DAO
        productDAO = new ProductDAO(){

            protected Connection getConexion(){
                return mockConnection;
            }
        };

    }

    @Test
    void listProduct() throws SQLException{
    //Configuremos el comportamiento del ResultSet simulado

    when(mockResultSet.next()).thenReturn(true,false);

    //Simulamos que hay un registro en la base de datos

    when(mockResultSet.getInt("id")).thenReturn(1);
    when(mockResultSet.getString("name")).thenReturn("Laptop Pro");
    when(mockResultSet.getFloat("price")).thenReturn(1200.50f);
    when(mockResultSet.getInt("stock_quantity")).thenReturn(15);
    when(mockResultSet.getInt("category_id")).thenReturn(1);
    when(mockResultSet.getString("image")).thenReturn("laptop.jpg");

    //Ejecutemos el metodo a probar
        List<Product> result = productDAO.listProduct();

    // Validamos(Assertions)
        assertNotNull(result,"la lista no deberia ser null");

        Product product = result.get(0);
        assertEquals("Laptop Pro", product.getName(), "El nombre del producto no coincide");
        assertEquals(1200.50f, product.getPrice(), 0.01, "El precio no coincide");
        assertEquals(15, product.getStock_quantity(), "La cantidad en stock no coincide");
        assertEquals(1, product.getCategory().getId(), "El ID de categoría no coincide");

    }

    @Test
    void searchProductById() {
    }

    @Test
    void addProducts() {
    }

    @Test
    void updateProducts() {
    }

    @Test
    void deleteProducts() {
    }
}