package product.management.electronic.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import product.management.electronic.enums.RoleType;


@Getter
@Setter
@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    @Enumerated(EnumType.STRING)
    @Column(length = 20,unique = true,nullable = false)
    private RoleType name;
}
