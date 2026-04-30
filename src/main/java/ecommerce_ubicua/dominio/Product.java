package ecommerce_ubicua.dominio;


import java.util.Objects;

public class Product {

    private int id;
    private  String name;
    private  float price;
    private String image;
    private  int stock_quantity;

    //Relationship between clase
    private Category category;

    // constructor default
    public Product() {
    }

    // constructor id
    public Product(int id) {
        this.id = id;
    }


  //constructor
    public Product(String name, float price, String image, int stock_quantity,Category category) {
        this.name = name;
        this.price = price;
        this.image = image;
        this.stock_quantity = stock_quantity;
        this.category = category;
    }

    //Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getStock_quantity() {
        return stock_quantity;
    }

    public void setStock_quantity(int stock_quantity) {
        this.stock_quantity = stock_quantity;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    // to string

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", image='" + image + '\'' +
                ", stock_quantity=" + stock_quantity +
                ", category=" + category +
                '}';
    }

    //Hasd and equals

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id && Float.compare(price, product.price) == 0 && stock_quantity == product.stock_quantity && Objects.equals(name, product.name) && Objects.equals(image, product.image) && Objects.equals(category, product.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, image, stock_quantity, category);
    }
}