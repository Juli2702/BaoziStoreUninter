package com.example.baozistore.service;

import com.example.baozistore.entity.Produto;
import java.util.List;

public interface ProdutoService {

	Produto cadastrar(Produto produto);

	Produto buscarPorId(Long id);

	List<Produto> listarTodos();

	void apagar(Long id);

}
