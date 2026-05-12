package com.example.baozistore.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "PEDIDO")
public class Pedido extends AbstractEntity<Long> {

	@NotNull(message = "Cliente é obrigatório")
	@Column(name = "cliente_id", nullable = false)
	private Long clienteId;

	@NotNull(message = "Produto é obrigatório")
	@Column(name = "produto_id", nullable = false)
	private Long produtoId;

	@NotNull(message = "Quantidade é obrigatória")
	@Min(value = 1, message = "Quantidade deve ser pelo menos 1")
	@Column(name = "quantidade", nullable = false)
	private Integer quantidade;

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public Long getProdutoId() {
		return produtoId;
	}

	public void setProdutoId(Long produtoId) {
		this.produtoId = produtoId;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

}
