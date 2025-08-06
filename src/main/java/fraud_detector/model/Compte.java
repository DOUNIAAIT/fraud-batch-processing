package fraud_detector.model;

import fraud_detector.enumeration.Etat;
import fraud_detector.enumeration.TypeCompte;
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
