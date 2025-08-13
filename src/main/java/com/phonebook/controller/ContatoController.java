package com.phonebook.controller;


import com.phonebook.model.Contato;
import com.phonebook.service.ContatoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contatos")
public class ContatoController {


    private ContatoService service;

    public ContatoController(ContatoService service) {
        this.service = service;
    }

    @PostMapping
    public Contato create(@RequestBody Contato contato ) {
       return service.save(contato);
    }

    @GetMapping
    public List<Contato> list() {
      return service.list();
    }

    @GetMapping("/{id}")
    public Contato searchById(@PathVariable Long id) {
        return service.searchById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }


}
