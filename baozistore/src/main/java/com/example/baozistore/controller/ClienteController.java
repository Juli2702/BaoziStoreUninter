package com.example.baozistore.controller;

import com.example.baozistore.entity.Cliente;
import com.example.baozistore.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	@PostMapping
	public ResponseEntity<Cliente> criar(@RequestBody @Valid Cliente cliente) {
		Cliente salvo = clienteService.cadastrar(cliente);
		return ResponseEntity.status(201).body(salvo);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Cliente> consultarId(@PathVariable Long id) {
		Cliente cliente = clienteService.buscarPorId(id);
		return ResponseEntity.ok(cliente);
	}

	@GetMapping
	public ResponseEntity<List<Cliente>> listarTodos() {
		List<Cliente> clientes = clienteService.listarTodos();
		return ResponseEntity.ok(clientes);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		clienteService.apagar(id);
		return ResponseEntity.noContent().build();
	}

}
