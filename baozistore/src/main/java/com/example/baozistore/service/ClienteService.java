package com.example.baozistore.service;

import com.example.baozistore.entity.Cliente;
import java.util.List;

public interface ClienteService {

	Cliente cadastrar(Cliente cliente);

	Cliente buscarPorId(Long id);

	List<Cliente> listarTodos();

	void apagar(Long id);

}
