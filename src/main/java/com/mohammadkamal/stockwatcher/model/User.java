package com.mohammadkamal.stockwatcher.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue
    private Long id;

    @NotNull
    private String firstName;

    @NotNull
    private String lastName;

    @Email
    @NotNull
    @Column(unique = true)
    private String email;

    @NotNull
    private LocalDate birthDate;

//    @ManyToMany
//    @JoinTable(
//            name = "favorite_stocks",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "stock_id")
//    )
//    private List<Stock> favoriteStocks= new ArrayList<>();


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FavoriteStock> favoriteStocks;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StockAlert> stockAlerts;


    public User() {
    }

    public User(String firstName, String lastName, String email, LocalDate birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.birthDate = birthDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public List<FavoriteStock> getFavorateStocks() {
        return favoriteStocks;
    }

//    public void addFavorateStock(FavorateStock )

    public void setFavorateStocks(List<FavoriteStock> favoriteStocks) {
        this.favoriteStocks = favoriteStocks;
    }

    public List<StockAlert> getStockAlerts() {
        return stockAlerts;
    }

    public void setStockAlerts(List<StockAlert> stockAlerts) {
        this.stockAlerts = stockAlerts;
    }

    // legacy code

//    public List<Stock> getFavoriteStocks() {
//        return favoriteStocks;
//    }
//
//    public void setFavoriteStocks(List<Stock> favoriteStocks) {
//        this.favoriteStocks = favoriteStocks;
//    }

//    public List<StockAlert> getStockAlerts() {
//        return stockAlerts;
//    }
//
//    public void setStockAlerts(List<StockAlert> stockAlerts) {
//        this.stockAlerts = stockAlerts;
//    }


}
