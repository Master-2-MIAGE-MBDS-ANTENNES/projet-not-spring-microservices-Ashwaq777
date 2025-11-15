package com.exam.taskservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor // constructeur complet avec id
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus statut;

    @ElementCollection
    private List<Long> userIds; // IDs des utilisateurs assignés

    public enum TaskStatus {
        OUVERTE, EN_COURS, TERMINEE
    }

    // Constructeur pratique sans id (pour créer avant persistance)
    public Task(String titre, String description, TaskStatus statut, List<Long> userIds) {
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.userIds = userIds;
    }
}
