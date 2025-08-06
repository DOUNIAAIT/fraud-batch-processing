package fraud_detector.spring.batch.spring.batch.model;

import fraud_detector.spring.batch.spring.batch.enumeration.Type_transaction;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "t_ransaction")
public class Transaction {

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



