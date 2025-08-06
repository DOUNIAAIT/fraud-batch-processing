package com.fraudbatch.model;

import com.fraudbatch.enumeration.Type_transaction;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_ransaction")
public class Transaction {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Type_transaction getType() {
        return type;
    }

    public void setType(Type_transaction type) {
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Compte getCompte() {
        return compte;
    }

    public void setCompte(Compte compte) {
        this.compte = compte;
    }

    public Compte getCompteRecu() {
        return compteRecu;
    }

    public void setCompteRecu(Compte compteRecu) {
        this.compteRecu = compteRecu;
    }

    public Prediction getPrediction() {
        return prediction;
    }

    public void setPrediction(Prediction prediction) {
        this.prediction = prediction;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private Type_transaction type;
    private  double montant ;
    @ManyToOne(optional = false)
    private Compte compte;
    @ManyToOne(optional = false)
    private Compte compteRecu;
    @OneToOne
    private Prediction prediction;

    }



