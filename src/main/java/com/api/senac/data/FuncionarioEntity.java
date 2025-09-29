package com.api.senac.data;

import org.hibernate.validator.constraints.br.CPF;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "funcionario")
public class FuncionarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @CPF(message = "CPF inválido.")
    private String cpf;

    @Size(min = 2, message = "Informe ao menos 2 caracteres para o campo nome.")
    private String nome;

    @NotBlank(message = "Telefone obrigatório.")
    private String telefone;

    @NotBlank(message = "E-mail obrigatório.")
    @Email(message = "E-mail inválido")
    private String email;

    @NotNull(message = "Salário obrigatório.")
    private Double salario;
}
