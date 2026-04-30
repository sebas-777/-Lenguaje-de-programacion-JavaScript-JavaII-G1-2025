package ecommerce_ubicua.dominio;

import java.util.Objects;

public class CartItem {

    //Variables
    private Long id;
    private int userId;
    private int quantity;

    //Relationship between clases
    private User user;
    private Product product;

    //Constructors default
    public CartItem() {
    }

    //Constructors
    public CartItem(Long id, int userId, int quantity, User user, Product product) {
        this.id = id;
        this.userId = userId;
        this.quantity = quantity;
        this.user = user;
        this.product = product;
    }

    //Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    //ToString
    @Override
    public String toString() {
        return "CartItem{" +
                "id=" + id +
                ", userId=" + userId +
                ", quantity=" + quantity +
                ", user=" + user +
                ", product=" + product +
                '}';
    }

    //Hash code and equals

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CartItem cartItem = (CartItem) o;
        return userId == cartItem.userId && quantity == cartItem.quantity && Objects.equals(id, cartItem.id) && Objects.equals(user, cartItem.user) && Objects.equals(product, cartItem.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, quantity, user, product);
    }
}
