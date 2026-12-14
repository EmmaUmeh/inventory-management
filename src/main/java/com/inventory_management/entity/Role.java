package com.inventory_management.entity;


import com.inventory_management.constants.RoleName;
import jakarta.persistence.*;


@Entity
@Table(name = "roles")
public class Role extends Base {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private RoleName name;

    protected Role() {
    }

    public Role(RoleName name) {
        this.name = name;
    }

    // Getters and setters
}