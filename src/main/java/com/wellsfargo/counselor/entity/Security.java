package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "securities")
public class Security {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticker", nullable = false)
    private String ticker;

    @Column(name = "shares", nullable = false)
    private Integer shares;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id")
    private Portfolio portfolio;

    // Required no-arg constructor for JPA
    public Security() {}

    // Parameterized constructor
    public Security(String ticker, Integer shares, Portfolio portfolio) {
        this.ticker = ticker;
        this.shares = shares;
        this.portfolio = portfolio;
    }

    // Getters and Setters
    public Long getId() { return id; }

    public String getTicker() { return ticker; }
    public void setTicker(String ticker) { this.ticker = ticker; }

    public Integer getShares() { return shares; }
    public void setShares(Integer shares) { this.shares = shares; }

    public Portfolio getPortfolio() { return portfolio; }
    public void setPortfolio(Portfolio portfolio) { this.portfolio = portfolio; }
}