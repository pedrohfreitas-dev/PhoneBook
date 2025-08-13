package com.phonebook.service;

import com.phonebook.model.Contato;
import com.phonebook.repository.ContatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ContatoService {


    private ContatoRepository repository;

    public ContatoService(ContatoRepository repository) {
        this.repository = repository;
    }

    public Contato save(Contato contato) {
        return repository.save(contato);
    }

    public List<Contato> list() {
        return repository.findAll();
    }

    public Contato searchById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }


}
