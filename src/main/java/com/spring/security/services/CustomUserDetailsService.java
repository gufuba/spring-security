package com.spring.security.services;

import com.spring.security.models.PessoaModel;
import com.spring.security.repositories.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private PessoaRepository pessoaRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        PessoaModel pessoa = pessoaRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuário não encontrado"));

        return new User(
                pessoa.getEmail(),
                pessoa.getSenha(),
                List.of(
                        new SimpleGrantedAuthority(
                                "ROLE_" + pessoa.getRole().name()
                        )
                )
        );
    }
}