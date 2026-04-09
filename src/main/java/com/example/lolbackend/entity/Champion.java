package com.example.lolbackend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "champions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Champion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String heroType;
    private String damageType;
    private String attackType;
    private Integer health;
    private Integer mana;
    private String gender;
}
