package org.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "login", length = 16, nullable = false)
    private String login;

    @Column(name = "tg", length = 33, nullable = true)
    private String tg;

    @Column(name = "name", length = 32, nullable = false, unique = true)
    private String name;

    @Column(name = "password", length = 80, nullable = false)
    private String password;

    @JsonIgnore
    @ElementCollection
    private List<Profile> profiles;

    public User(){}

    public User(String name, String password){
        this.name = name;
        this.password = password;
    }

    public UUID getId() {
        return id;
    }

    public String getTg() {
        return tg;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public List<Profile> getProfiles() {
        return profiles;
    }
}
