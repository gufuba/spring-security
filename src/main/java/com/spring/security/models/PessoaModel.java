package com.spring.security.models;


import com.spring.security.enums.UserRole;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "TBL_PESSOAS")
@Data
public class PessoaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    @Column(unique = true)
    private String email;

    private String senha;

    @Enumerated(EnumType.STRING)
    private UserRole role;
}
