package com.assimsaude.testetecnico.controller;

import com.assimsaude.testetecnico.model.Cargo;
import com.assimsaude.testetecnico.repository.CargoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cargos")
@CrossOrigin("*")
public class CargoController {

    @Autowired
    CargoRepository banco; 

    @GetMapping
    public List<Cargo> listarCargos(@RequestParam(required = false) String nome) {
        if (nome == null || nome.equals("")) {
            return banco.findAll();
        } else {
            List<Cargo> todos = banco.findAll();
            List<Cargo> filtrados = new ArrayList<>();
            
            for(Cargo c : todos) {
                if(c.getNome().toLowerCase().contains(nome.toLowerCase())) {
                    filtrados.add(c);
                }
            }
            return filtrados;
        }
    }

    @GetMapping("/{id}")
    public Cargo buscarUm(@PathVariable Long id) {
        return banco.findById(id).orElse(null);
    }

    @PostMapping
    public Cargo salvar(@RequestBody Cargo c) {
        return banco.save(c);
    }

    @PutMapping("/{id}")
    public Cargo alterar(@PathVariable Long id, @RequestBody Cargo c) {
        c.setId(id);
        return banco.save(c);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        try {
            banco.deleteById(id);
        } catch (Exception e) {
            System.out.println("Erro ao deletar cargo: " + e.getMessage());
        }
    }
}