package com.assimsaude.testetecnico.controller;

import com.assimsaude.testetecnico.model.Funcionario;
import com.assimsaude.testetecnico.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin("*")
public class FuncionarioController {

    @Autowired
    FuncionarioRepository repoFunc;

    @GetMapping
    public List<Funcionario> listarTudo(@RequestParam(required = false) String nome,
                                        @RequestParam(required = false) String cpf) {
        
        List<Funcionario> listaInteira = repoFunc.findAll();
        List<Funcionario> retorno = new ArrayList<>();

        for(int i = 0; i < listaInteira.size(); i++) {
            Funcionario f = listaInteira.get(i);
            boolean passaNome = true;
            boolean passaCpf = true;

            if(nome != null && !nome.equals("")) {
                if(!f.getNome().toLowerCase().contains(nome.toLowerCase())) {
                    passaNome = false;
                }
            }

            if(cpf != null && !cpf.equals("")) {
                String cpfLimpo = cpf.replace(".", "").replace("-", "");
                if(!f.getCpf().equals(cpfLimpo)) {
                    passaCpf = false;
                }
            }

            if(passaNome && passaCpf) {
                retorno.add(f);
            }
        }
        return retorno;
    }

    @GetMapping("/relatorio")
    public List<Funcionario> tiraRelatorio(@RequestParam(required = false) String nome,
                                           @RequestParam(required = false) Long cargoId) {
        
        List<Funcionario> tudo = repoFunc.findAll();
        List<Funcionario> filtrado = new ArrayList<>();

        for (Funcionario f : tudo) {
            boolean nOk = true;
            boolean cOk = true;

            if (nome != null && !nome.isEmpty()) {
                nOk = f.getNome().toLowerCase().contains(nome.toLowerCase());
            }
            if (cargoId != null) {
                cOk = f.getCargo().getId().equals(cargoId);
            }

            if (nOk && cOk) {
                filtrado.add(f);
            }
        }
        return filtrado;
    }

    @GetMapping("/{id}")
    public Funcionario pegarUm(@PathVariable Long id) {
        return repoFunc.findById(id).orElse(null);
    }

    @PostMapping
    public ResponseEntity<?> criarFunc(@RequestBody Funcionario f) {
        String limpo = f.getCpf().replace(".", "").replace("-", "");
        f.setCpf(limpo);

        if (!validaCpfMatematico(limpo)) {
            return ResponseEntity.badRequest().body("CPF inválido!.");
        }

        List<Funcionario> geral = repoFunc.findAll();
        for(Funcionario funcBanco : geral) {
            if(funcBanco.getCpf().equals(limpo)) {
                return ResponseEntity.badRequest().body("CPF já cadastrado!");
            }
        }

        Funcionario salvo = repoFunc.save(f);
        return ResponseEntity.ok(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarFunc(@PathVariable Long id, @RequestBody Funcionario f) {
        f.setId(id);
        
        String limpo = f.getCpf().replace(".", "").replace("-", "");
        f.setCpf(limpo);
        
        if (!validaCpfMatematico(limpo)) {
            return ResponseEntity.badRequest().body("CPF inválido na hora de atualizar!");
        }
        
        Funcionario salvo = repoFunc.save(f);
        return ResponseEntity.ok(salvo);
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        repoFunc.deleteById(id);
    }

    private boolean validaCpfMatematico(String cpf) {
        if (cpf == null || cpf.length() != 11 || cpf.equals("00000000000") || 
            cpf.equals("11111111111") || cpf.equals("22222222222") || cpf.equals("33333333333") || 
            cpf.equals("44444444444") || cpf.equals("55555555555") || cpf.equals("66666666666") || 
            cpf.equals("77777777777") || cpf.equals("88888888888") || cpf.equals("99999999999")) {
            return false;
        }

        try {
            int soma = 0;
            int peso = 10;
            for (int i = 0; i < 9; i++) {
                int num = (int) (cpf.charAt(i) - 48); 
                soma = soma + (num * peso);
                peso--;
            }
            int resto = 11 - (soma % 11);
            char digito1;
            if (resto == 10 || resto == 11) digito1 = '0';
            else digito1 = (char) (resto + 48);

            soma = 0;
            peso = 11;
            for (int i = 0; i < 10; i++) {
                int num = (int) (cpf.charAt(i) - 48);
                soma = soma + (num * peso);
                peso--;
            }
            resto = 11 - (soma % 11);
            char digito2;
            if (resto == 10 || resto == 11) digito2 = '0';
            else digito2 = (char) (resto + 48);

            if (digito1 == cpf.charAt(9) && digito2 == cpf.charAt(10)) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }
}