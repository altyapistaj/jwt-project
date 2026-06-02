package dev.danvega.jwt.model;

import java.util.List;

public class MyFakeUser {
    private Long id;
    private String username;
    private String password;
    private String email;
    private List<String> authorities;


    public MyFakeUser(Long id, String username, String password, String email, List<String> authorities) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.authorities = authorities;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public List<String> getAuthorities() { return authorities; }
}
