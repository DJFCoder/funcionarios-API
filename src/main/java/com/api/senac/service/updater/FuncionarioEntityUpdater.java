package com.api.senac.service.updater;

import java.util.function.Consumer;

import org.springframework.stereotype.Component;

import com.api.senac.data.FuncionarioEntity;
import com.api.senac.dto.FuncionarioDTO;
import com.api.senac.service.validator.FieldValidator;
import com.api.senac.service.validator.SalarioValidator;
import com.api.senac.service.validator.StringFieldValidator;

@Component
public class FuncionarioEntityUpdater implements EntityUpdater<FuncionarioEntity, FuncionarioDTO> {

    private final FieldValidator<String> stringValidator;
    private final FieldValidator<Double> salarioValidator;

    public FuncionarioEntityUpdater(StringFieldValidator stringValidator,
            SalarioValidator salarioValidator) {
        this.stringValidator = stringValidator;
        this.salarioValidator = salarioValidator;
    }

    @Override
    public void updateEntity(FuncionarioEntity entity, FuncionarioDTO dto) {
        updateField(dto.nome(), entity::setNome, stringValidator);
        updateField(dto.cpf(), entity::setCpf, stringValidator);
        updateField(dto.telefone(), entity::setTelefone, stringValidator);
        updateField(dto.email(), entity::setEmail, stringValidator);
        updateField(dto.salario(), entity::setSalario, salarioValidator);
    }

    private <T> void updateField(T value, Consumer<T> setter, FieldValidator<T> validator) {
        if (validator.isValid(value)) {
            setter.accept(value);
        }
    }
}
