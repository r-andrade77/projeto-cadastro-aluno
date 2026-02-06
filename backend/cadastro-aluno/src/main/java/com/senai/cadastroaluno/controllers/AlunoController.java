package com.senai.cadastroaluno.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.cadastroaluno.entities.Aluno;
import com.senai.cadastroaluno.services.AlunoService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/alunos")
@CrossOrigin(origins="*")
public class AlunoController {
	
	@Autowired
	private AlunoService service;
	
	@PostMapping
	public Aluno aluno(@Valid @RequestBody Aluno aluno) {
		return service.SalvarAluno(aluno);
	}
	
	@GetMapping
	public List<Aluno> listarTodos(){
		return service.listarTodos();
	}
	
	
	@DeleteMapping("/{id}")
	public void deletarAluno(@PathVariable Long id) {
		service.deletarAluno(id);
	}
	
	@PutMapping("/{id}")
	public Aluno editarAluno(@PathVariable Long id, @RequestBody Aluno aluno) {
		return service.atualizarAluno(id, aluno);
	}
	
	

}
