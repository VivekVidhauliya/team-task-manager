package com.Team_Task_Manager.demo.entity;



import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ManyToOne
    private User createdBy;
}
