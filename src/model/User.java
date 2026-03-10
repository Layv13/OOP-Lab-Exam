package model;

public class User {
    private int id;
    private String firstname;
    private String lastname;
    private String username;
    private String password;
    private String email;

    // Constructors
    public User() {}

    public User(String firstname, String lastname,
                String username, String password, String email) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.username = username;
        this.password = password;
        this.email = email;
    }

   public int getId() {
    return id;
}

public String getFirstname() {
    return firstname;
}

public String getLastname() {
    return lastname;
}

public String getUsername() {
    return username;
}

public String getEmail() {
    return email;
}
public void setId(int id) {
    this.id = id;
}

public void setFirstname(String firstname) {
    this.firstname = firstname;
}

public void setLastname(String lastname) {
    this.lastname = lastname;
}

public void setUsername(String username) {
    this.username = username;
}

public void setEmail(String email) {
    this.email = email;
}
public String getPassword() {
    return password;
}
public void setPassword(String password) {
    this.password = password;
}
}