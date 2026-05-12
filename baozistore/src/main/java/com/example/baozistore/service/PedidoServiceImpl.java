package com.example.baozistore.service;

import com.example.baozistore.entity.Pedido;
import com.example.baozistore.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = false)
public class PedidoServiceImpl implements PedidoService {

	@Autowired
	private PedidoRepository pedidoRepository;

	@Override
	public Pedido cadastrar(Pedido pedido) {
		return pedidoRepository.save(pedido);
	}

	@Override
	@Transactional(readOnly = true)
	public Pedido buscarPorId(Long id) {
		return pedidoRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Pedido não encontrado com id: " + id));
	}

	@Override
	@Transactional(readOnly = true)
	public List<Pedido> listarTodos() {
		return pedidoRepository.findAll();
	}

	@Override
	public void apagar(Long id) {
		buscarPorId(id);
		pedidoRepository.deleteById(id);
	}

}
