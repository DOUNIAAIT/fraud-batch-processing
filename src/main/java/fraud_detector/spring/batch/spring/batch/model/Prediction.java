package fraud_detector.spring.batch.spring.batch.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Prediction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean fraude;
    private double scoreConfiance;
    @OneToOne(optional = false)
    @JoinColumn(name="transaction_id")
    private Transaction transaction;


}
