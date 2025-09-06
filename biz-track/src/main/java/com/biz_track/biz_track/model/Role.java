package com.biz_track.biz_track.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "role_number", nullable = false)
    private String roleNumber;

    @Column(name = "role_name", nullable = false, unique = true)
    private String roleName;
}
