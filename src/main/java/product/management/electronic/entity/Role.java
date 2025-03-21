package product.management.electronic.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import product.management.electronic.Enums.RoleType;

import java.util.UUID;


@Getter
@Setter
@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "BINARY(16)", updatable = false, nullable = false)
    private UUID Id;
    @Enumerated(EnumType.STRING)
    @Column(length = 20,unique = true,nullable = false)
    private RoleType name;
}
