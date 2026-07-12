package com.anduong.tournament_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import  com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Data
@NoArgsConstructor
@Table(name= "teams")

public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private  String name;

    private  Integer seed;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="tournament_id")
    @JsonBackReference

    private Tournament tournament;

    public Team( String name, Integer seed, Tournament tournament){
        this.name = name;
        this.seed = seed;
        this.tournament = tournament;
    }
}
