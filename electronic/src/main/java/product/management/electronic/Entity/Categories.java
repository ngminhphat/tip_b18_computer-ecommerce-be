package product.management.electronic.Entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "categories")
public class Categories {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        @Column(nullable = false)
        private String name;
        private String description;
        @Column(nullable = false)
        private String type;
        @Column(nullable = false, updatable = false)
        private Timestamp createdAt;
        public Categories(){}
    public Categories(int id, String name, String description, String type, Timestamp createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.createdAt = createdAt;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
