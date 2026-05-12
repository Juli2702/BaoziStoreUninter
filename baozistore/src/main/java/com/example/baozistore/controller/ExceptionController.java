package com.example.baozistore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class ExceptionController {

	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<Map<String, String>> handleNotFound(NoSuchElementException ex) {
		Map<String, String> erro = new LinkedHashMap<>();
		erro.put("erro", ex.getMessage());
		return ResponseEntity.status(404).body(erro);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidacao(MethodArgumentNotValidException ex) {
		List<String> mensagens = ex.getBindingResult().getFieldErrors()
				.stream()
				.map(f -> f.getField() + ": " + f.getDefaultMessage())
				.toList();
		Map<String, Object> erro = new LinkedHashMap<>();
		erro.put("erro", "Dados inválidos");
		erro.put("detalhes", mensagens);
		return ResponseEntity.status(400).body(erro);
	}

}
