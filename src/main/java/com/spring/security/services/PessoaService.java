package com.spring.security.services;

import com.spring.security.enums.UserRole;
import com.spring.security.models.PessoaModel;
import com.spring.security.repositories.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    @Autowired
    PessoaRepository pessoaRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public List<PessoaModel> findAll(){
        return pessoaRepository.findAll();
    }

    public PessoaModel criarPessoa(PessoaModel pessoaModel){

        pessoaModel.setSenha(
                passwordEncoder.encode(pessoaModel.getSenha())
        );

        if(pessoaModel.getRole() == null){
            pessoaModel.setRole(UserRole.USER);
        }

        return pessoaRepository.save(pessoaModel);
    }
}