package com.mohammadkamal.stockwatcher.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Entity
@Table(name = "stock")
public class Stock {

    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true,
            length = 10)
    @NotNull
    private String symbol;

    @NotNull
    private BigDecimal currentPrice;

    @Column(length = 100)
    @NotNull
    private String companyName;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;


//   Not needed BI directional relation
//    @ManyToMany(mappedBy = "favoriteStock")
//    private List<User> users = new ArrayList<>();
//    @OneToMany(mappedBy = "stock")
//    private List<StockAlert> stockAlerts = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        lastUpdated = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate(){ lastUpdated = LocalDateTime.now();}

    public Stock() {}

    public Stock(String symbol, BigDecimal currentPrice, String companyName) {
        this.symbol = symbol;
        this.currentPrice = currentPrice;
        this.companyName = companyName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

//    public List<User> getUsers() {
//        return users;
//    }
//
//    public void setUsers(List<User> users) {
//        this.users = users;
//    }

//    public List<StockAlert> getStockAlerts() {
//        return stockAlerts;
//    }
//
//    public void setStockAlerts(List<StockAlert> stockAlert) {
//        this.stockAlerts = stockAlert;
//    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Stock)) return false;
        Stock stock = (Stock) o;
        return Objects.equals(symbol, stock.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol);
    }

    @Override
    public String toString() {
        return "Stock{" +
                "id=" + id +
                ", symbol='" + symbol + '\'' +
                ", companyName='" + companyName + '\'' +
                ", currentPrice=" + currentPrice + '\'' +
                ", lastUpdate=" + lastUpdated +
                '}';
    }
}
