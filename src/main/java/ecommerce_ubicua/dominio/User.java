package ecommerce_ubicua.dominio;

import java.util.Objects;

public class User {

    //Variables
    private int id;
    private int role_id;
    private String email;

    //Relationship between clase
    private  Role role;

    //Constructor default
    public User() {
    }

    //Constructor id
    public User(int id) {
        this.id = id;
    }

    //Constructor Complete
    public User(int id, int role_id, String email, Role role) {
        this.id = id;
        this.role_id = role_id;
        this.email = email;
        this.role = role;
    }

    //Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRole_id() {
        return role_id;
    }

    public void setRole_id(int role_id) {
        this.role_id = role_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    //ToString
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", role_id=" + role_id +
                ", email='" + email + '\'' +
                ", role=" + role +
                '}';
    }

    // Equals and HashCode (Basados en el ID)

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id && role_id == user.role_id && Objects.equals(email, user.email) && Objects.equals(role, user.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, role_id, email, role);
    }
}
