package ra.demo.entity;

import jakarta.persistence.*;

@Entity
public class PrescriptionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Prescription prescription;

    @ManyToOne
    private Medicine medicine;
    private Integer quantity;
    private String usageInstruction;
}