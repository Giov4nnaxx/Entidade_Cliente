package br.com.senai.Entidade_Cliente.cliente;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosDetalhamentoCliente(
        Long id,
        String nome,
        String email,
        String cpf,
        String telefone
) {
    public DadosDetalhamentoCliente(Cliente cliente){
        this(cliente.getId(),
             cliente.getNome(),
             cliente.getEmail(),
             cliente.getCpf(),
             cliente.getTelefone());
    }
}
