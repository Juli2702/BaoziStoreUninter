package com.example.baozistore.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity
@Table(name = "CLIENTE")
public class Cliente extends AbstractEntity<Long> {

	@NotBlank(message = "Nome é obrigatório")
	@Size(min = 2, max = 100, message = "Nome deve ter entre {min} e {max} caracteres")
	@Column(name = "nome", nullable = false, length = 100)
	private String nome;

	@NotNull(message = "Data de cadastro é obrigatória")
	@Column(name = "cliente_desde", nullable = false, columnDefinition = "DATE")
	private LocalDate clienteDesde;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public LocalDate getClienteDesde() {
		return clienteDesde;
	}

	public void setClienteDesde(LocalDate clienteDesde) {
		this.clienteDesde = clienteDesde;
	}

}
