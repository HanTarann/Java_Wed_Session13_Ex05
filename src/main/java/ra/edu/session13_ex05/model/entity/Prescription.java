package ra.edu.session13_ex05.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/*
========================================
Phân tích:
- 1 Prescription có nhiều Detail
- cascade = ALL → save/xóa tự động
- LAZY → tránh load nặng
========================================
*/

@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientCode;

    @OneToMany(mappedBy = "prescription",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private List<PrescriptionDetail> details = new ArrayList<>();
}