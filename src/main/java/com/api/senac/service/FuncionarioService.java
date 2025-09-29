package com.api.senac.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.api.senac.data.FuncionarioEntity;
import com.api.senac.data.FuncionarioRepository;
import com.api.senac.dto.FuncionarioDTO;
import com.api.senac.exception.ResourceNotFoundException;
import com.api.senac.service.updater.EntityUpdater;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;
    private final EntityUpdater<FuncionarioEntity, FuncionarioDTO> entityUpdater;

    public FuncionarioService(FuncionarioRepository repository,
            EntityUpdater<FuncionarioEntity, FuncionarioDTO> entityUpdater) {
        this.repository = repository;
        this.entityUpdater = entityUpdater;
    }

    public FuncionarioEntity cadastrarFuncionario(FuncionarioEntity funcionario) {
        funcionario.setId(null);
        repository.save(funcionario);
        return funcionario;
    }

    public FuncionarioEntity atualizarFuncionario(Integer id, FuncionarioDTO dto) {
        FuncionarioEntity funcionario = getFuncionarioById(id);

        // Delega para abstração especializada
        entityUpdater.updateEntity(funcionario, dto);

        return repository.save(funcionario);
    }

    public FuncionarioEntity getFuncionarioById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado com ID: " + id));
    }

    public List<FuncionarioEntity> listarTodosFuncionarios() {
        return repository.findAll();
    }

    public void deletarFuncionarioById(Integer id) {
        FuncionarioEntity funcionario = getFuncionarioById(id);
        repository.delete(funcionario);
    }

    public List<FuncionarioEntity> getFuncionariosByNome(String nome) {
        return repository.findByNomeContaining(nome);
    }

    public List<FuncionarioEntity> getMaioresSalarios() {
        return repository.findFuncionariosComMaiorSalario();
    }
}
