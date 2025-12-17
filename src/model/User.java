package model;

public abstract class User {
    protected String id;
    protected String name;
    protected String email;
    protected String password;

    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }
}