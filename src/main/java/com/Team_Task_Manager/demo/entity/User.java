package com.Team_Task_Manager.demo.entity;


    import jakarta.persistence.*;
import lombok.*;
    import jakarta.validation.constraints.*;

    @Entity
    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @NotBlank
        private String name;

        @Email
        private String email;

        @Size(min = 6)
        private String password;

        @Enumerated(EnumType.STRING)
        private Role role;
    }
