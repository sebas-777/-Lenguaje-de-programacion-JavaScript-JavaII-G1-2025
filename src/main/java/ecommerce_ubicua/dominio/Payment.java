package ecommerce_ubicua.dominio;

import java.util.Objects;

public class Payment {


    //Variablas
    private int id;
    private  Order order;
    private PaymentProvider paymentProvider;
    private String transactions_id;

    //Constructors Default
    public Payment() {
    }

    //Constructrs

    public Payment(int id, Order order, PaymentProvider paymentProvider, String transactions_id) {
        this.id = id;
        this.order = order;
        this.paymentProvider = paymentProvider;
        this.transactions_id = transactions_id;
    }

    //Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public PaymentProvider getPaymentProvider() {
        return paymentProvider;
    }

    public void setPaymentProvider(PaymentProvider paymentProvider) {
        this.paymentProvider = paymentProvider;
    }

    public String getTransactions_id() {
        return transactions_id;
    }

    public void setTransactions_id(String transactions_id) {
        this.transactions_id = transactions_id;
    }

    //ToString
    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", order=" + order +
                ", paymentProvider=" + paymentProvider +
                ", transactions_id='" + transactions_id + '\'' +
                '}';
    }

    //Hasdcode and equaels

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return id == payment.id && Objects.equals(order, payment.order) && paymentProvider == payment.paymentProvider && Objects.equals(transactions_id, payment.transactions_id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, order, paymentProvider, transactions_id);
    }
}
