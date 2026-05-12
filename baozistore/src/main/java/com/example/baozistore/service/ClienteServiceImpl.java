package com.example.baozistore.service;

import com.example.baozistore.entity.Cliente;
import com.example.baozistore.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = false)
public class ClienteServiceImpl implements ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;

	@Override
	public Cliente cadastrar(Cliente cliente) {
		return clienteRepository.save(cliente);
	}

	@Override
	@Transactional(readOnly = true)
	public Cliente buscarPorId(Long id) {
		return clienteRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Cliente não encontrado com id: " + id));
	}

	@Override
	@Transactional(readOnly = true)
	public List<Cliente> listarTodos() {
		return clienteRepository.findAll();
	}

	@Override
	public void apagar(Long id) {
		buscarPorId(id);
		clienteRepository.deleteById(id);
	}

}
