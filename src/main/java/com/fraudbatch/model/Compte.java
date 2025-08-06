package com.fraudbatch.model;

import com.fraudbatch.enumeration.Etat;
import com.fraudbatch.enumeration.TypeCompte;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private TypeCompte type;
    @Enumerated(EnumType.STRING)
    private Etat etat;
    private double solde;

    private String rib;

    @ManyToOne(optional = false)
    private Client client;

}
