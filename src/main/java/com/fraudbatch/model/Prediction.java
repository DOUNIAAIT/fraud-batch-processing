package com.fraudbatch.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity

public class Prediction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean fraude;
    private double scoreConfiance;
    @OneToOne(optional = false)
    @JoinColumn(name="transaction_id")
    private Transaction transaction;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isFraude() {
        return fraude;
    }

    public void setFraude(boolean fraude) {
        this.fraude = fraude;
    }

    public double getScoreConfiance() {
        return scoreConfiance;
    }

    public void setScoreConfiance(double scoreConfiance) {
        this.scoreConfiance = scoreConfiance;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }
}
