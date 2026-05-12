package com.example.baozistore.controller;

import com.example.baozistore.entity.Produto;
import com.example.baozistore.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	@Autowired
	private ProdutoService produtoService;

	@PostMapping
	public ResponseEntity<Produto> criar(@RequestBody @Valid Produto produto) {
		Produto salvo = produtoService.cadastrar(produto);
		return ResponseEntity.status(201).body(salvo);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produto> consultarId(@PathVariable Long id) {
		Produto produto = produtoService.buscarPorId(id);
		return ResponseEntity.ok(produto);
	}

	@GetMapping
	public ResponseEntity<List<Produto>> listarTodos() {
		List<Produto> produtos = produtoService.listarTodos();
		return ResponseEntity.ok(produtos);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		produtoService.apagar(id);
		return ResponseEntity.noContent().build();
	}

}
