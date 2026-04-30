package ecommerce_ubicua.dominio;

import java.util.Objects;

public class Order {

    //Variables
    private long id;
    private int userId;
    private int addressId;
    private String orderNumber;
    private  float totalAmount;
    private OrderStatus status;

    //relationship between Clase
    private User user;

    //relationship between Clase
    private UserAddress userAddress;

    //Contructor default
    public Order() {
    }

    //Constructor
    public Order(long id, int userId, int addressId, String orderNumber, float totalAmount, OrderStatus status, User user, UserAddress userAddress) {
        this.id = id;
        this.userId = userId;
        this.addressId = addressId;
        this.orderNumber = orderNumber;
        this.totalAmount = totalAmount;
        this.status = status;
        this.user = user;
        this.userAddress = userAddress;
    }

    //Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public UserAddress getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(UserAddress userAddress) {
        this.userAddress = userAddress;
    }

    //ToString

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", userId=" + userId +
                ", addressId=" + addressId +
                ", orderNumber='" + orderNumber + '\'' +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                ", user=" + user +
                ", userAddress=" + userAddress +
                '}';
    }

    //Hashcode and equals

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return id == order.id && userId == order.userId && addressId == order.addressId && Float.compare(totalAmount, order.totalAmount) == 0 && Objects.equals(orderNumber, order.orderNumber) && status == order.status && Objects.equals(user, order.user) && Objects.equals(userAddress, order.userAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, addressId, orderNumber, totalAmount, status, user, userAddress);
    }
}
