package com.spring.security.repositories;

import com.spring.security.models.PessoaModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PessoaRepository extends JpaRepository<PessoaModel, Long> {

    Optional<PessoaModel> findByEmail(String email);

}