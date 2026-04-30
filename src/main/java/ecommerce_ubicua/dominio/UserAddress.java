package ecommerce_ubicua.dominio;

import java.util.Objects;

public class UserAddress {

    //Variables
    private int id;
    private int userId;
    private String addressLine1;

    //relationship between clases
    private User user;

    //Constructors default
    public UserAddress() {
    }

    //Constructors
    public UserAddress(int id, int userId, String addressLine1, User user) {
        this.id = id;
        this.userId = userId;
        this.addressLine1 = addressLine1;
        this.user = user;
    }

    //Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    //ToString
    @Override
    public String toString() {
        return "UserAddress{" +
                "id=" + id +
                ", userId=" + userId +
                ", addressLine1='" + addressLine1 + '\'' +
                ", user=" + user +
                '}';
    }

    //Hash code and equals

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserAddress that = (UserAddress) o;
        return id == that.id && userId == that.userId && Objects.equals(addressLine1, that.addressLine1) && Objects.equals(user, that.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, addressLine1, user);
    }
}
