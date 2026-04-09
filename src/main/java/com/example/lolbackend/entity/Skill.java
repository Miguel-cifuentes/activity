package com.example.lolbackend.entity;

import jakarta.persistence.*;

@Entity
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String skillKey;
    private Integer costMana;
    private String skilltype;
    private Float cooldown;
    @ManyToOne
    @JoinColumn(name = "champion_id")
    private Champion champion;


}
