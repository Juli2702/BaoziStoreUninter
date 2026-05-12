package com.example.baozistore.service;

import com.example.baozistore.entity.Produto;
import com.example.baozistore.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = false)
public class ProdutoServiceImpl implements ProdutoService {

	@Autowired
	private ProdutoRepository produtoRepository;

	@Override
	public Produto cadastrar(Produto produto) {
		return produtoRepository.save(produto);
	}

	@Override
	@Transactional(readOnly = true)
	public Produto buscarPorId(Long id) {
		return produtoRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Produto não encontrado com id: " + id));
	}

	@Override
	@Transactional(readOnly = true)
	public List<Produto> listarTodos() {
		return produtoRepository.findAll();
	}

	@Override
	public void apagar(Long id) {
		buscarPorId(id);
		produtoRepository.deleteById(id);
	}

}
