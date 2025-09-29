package com.api.senac.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.senac.data.FuncionarioEntity;
import com.api.senac.dto.FuncionarioDTO;
import com.api.senac.service.FuncionarioService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {

    @Autowired
    FuncionarioService funcionarioService;

    @GetMapping("/listar")
    public ResponseEntity<List> getAllFuncionarios() {
        List<FuncionarioEntity> funcionarios = funcionarioService.listarTodosFuncionarios();
        return ResponseEntity.status(HttpStatus.OK).body(funcionarios);
    }

    @GetMapping("/pesquisar/{id}")
    public ResponseEntity<FuncionarioEntity> getFuncionarioById(@PathVariable Integer id) {
        FuncionarioEntity funcionario = funcionarioService.getFuncionarioById(id);
        return ResponseEntity.status(HttpStatus.OK).body(funcionario);
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<FuncionarioEntity> addFuncionario(@Valid @RequestBody FuncionarioEntity funcionario) {
        FuncionarioEntity novoFuncionario = funcionarioService.cadastrarFuncionario(funcionario);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoFuncionario);
    }

    @PatchMapping("/atualizar/{id}")
    public ResponseEntity<FuncionarioEntity> updateFuncionario(@Valid @PathVariable Integer id,
            @RequestBody FuncionarioDTO dto) {
        FuncionarioEntity funcionarioAtualizado = funcionarioService.atualizarFuncionario(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(funcionarioAtualizado);
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> deleteFuncionario(@PathVariable Integer id) {
        funcionarioService.deletarFuncionarioById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/pesquisar/{nome}")
    public ResponseEntity<List> getFuncionariosByName(@PathVariable String nome) {
        List<FuncionarioEntity> funcionariosPorNome = funcionarioService.getFuncionariosByNome(nome);
        return ResponseEntity.status(HttpStatus.OK).body(funcionariosPorNome);
    }

    @GetMapping("/listar/maiores-salarios")
    public ResponseEntity<List<FuncionarioEntity>> getMaioresSalarios() {
        List<FuncionarioEntity> funcionarios = funcionarioService.getMaioresSalarios();
        return ResponseEntity.status(HttpStatus.OK).body(funcionarios);
    }
}
