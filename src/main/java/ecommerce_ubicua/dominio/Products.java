package ecommerce_ubicua.dominio;

import java.util.Date;
import java.util.Objects;

public class Products {

    private int id;
    private String sku;
    private  String name;
    private  float price;
    private float weight;
    private String descriptions;
    private String thumbnail;
    private String image;
    private String category;
    private Date create_date;
    private  int stock;

    // constructor default
    public Products() {
    }

    // constructor id
    public Products(int id) {
        this.id = id;
    }

    //constructor
    public Products(String sku, String name, float price, float weight, String descriptions, String thumbnail, String image, String category, Date create_date, int stock) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.descriptions = descriptions;
        this.thumbnail = thumbnail;
        this.image = image;
        this.category = category;
        this.create_date = create_date;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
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

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public String getDescriptions() {
        return descriptions;
    }

    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Date getCreate_date() {
        return create_date;
    }

    public void setCreate_date(Date create_date) {
        this.create_date = create_date;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Products{" +
                "id=" + id +
                ", sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", weight=" + weight +
                ", descriptions='" + descriptions + '\'' +
                ", thumbnail='" + thumbnail + '\'' +
                ", image='" + image + '\'' +
                ", category='" + category + '\'' +
                ", create_date=" + create_date +
                ", stock=" + stock +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Products products = (Products) o;
        return id == products.id && Float.compare(price, products.price) == 0 && Float.compare(weight, products.weight) == 0 && stock == products.stock && Objects.equals(sku, products.sku) && Objects.equals(name, products.name) && Objects.equals(descriptions, products.descriptions) && Objects.equals(thumbnail, products.thumbnail) && Objects.equals(image, products.image) && Objects.equals(category, products.category) && Objects.equals(create_date, products.create_date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sku, name, price, weight, descriptions, thumbnail, image, category, create_date, stock);
    }
}