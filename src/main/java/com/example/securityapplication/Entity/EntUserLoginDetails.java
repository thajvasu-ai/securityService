package com.example.securityapplication.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user_login_details")
public class EntUserLoginDetails {

    @Id
    @Column(name="customer_id", nullable = false)
    private Long customerId;
    @Column(name="username", nullable = false)
    private String username;
    @Column(name="password", nullable = false)
    private String password;
    @Column(name="roles", nullable = false)
    private String roles;

    public EntUserLoginDetails() {
    }

    public EntUserLoginDetails(Long customerId, String username, String password, String roles) {
        this.customerId = customerId;
        this.username = username;
        this.password = password;
        this.roles = roles;
    }


    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

}
