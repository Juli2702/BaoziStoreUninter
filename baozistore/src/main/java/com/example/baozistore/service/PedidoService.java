package com.example.baozistore.service;

import com.example.baozistore.entity.Pedido;
import java.util.List;

public interface PedidoService {

	Pedido cadastrar(Pedido pedido);

	Pedido buscarPorId(Long id);

	List<Pedido> listarTodos();

	void apagar(Long id);

}
