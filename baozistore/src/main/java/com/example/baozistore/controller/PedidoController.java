package com.example.baozistore.controller;

import com.example.baozistore.entity.Pedido;
import com.example.baozistore.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	@Autowired
	private PedidoService pedidoService;

	@PostMapping
	public ResponseEntity<Pedido> criar(@RequestBody @Valid Pedido pedido) {
		Pedido salvo = pedidoService.cadastrar(pedido);
		return ResponseEntity.status(201).body(salvo);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Pedido> consultarId(@PathVariable Long id) {
		Pedido pedido = pedidoService.buscarPorId(id);
		return ResponseEntity.ok(pedido);
	}

	@GetMapping
	public ResponseEntity<List<Pedido>> listarTodos() {
		List<Pedido> pedidos = pedidoService.listarTodos();
		return ResponseEntity.ok(pedidos);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		pedidoService.apagar(id);
		return ResponseEntity.noContent().build();
	}

}
