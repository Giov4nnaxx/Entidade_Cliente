package br.com.senai.Entidade_Cliente.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosAtualizarCliente(
        Long id,

        @NotBlank
        @Size(min=3, max=100)
        String nome,

        @NotBlank
        @Email
        String email,

        @Size(max=20)
        String telefone

) {
}
