package com.senai.cadastroaluno.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.cadastroaluno.entities.Aluno;
import com.senai.cadastroaluno.repositories.AlunoRepository;

@Service
public class AlunoService {
	
	@Autowired
	private AlunoRepository repository;
	
	public List<Aluno> listarTodos(){
		return repository.findAll();
	}
	
	public Aluno SalvarAluno(Aluno aluno) {
		return repository.save(aluno);
	}
	
	public Aluno buscarPorId(Long id) {
		Aluno aluno = repository.findById(id).orElse(null);
		return aluno;
	}
	
	public void deletarAluno(Long id) {
		Aluno aluno = buscarPorId(id);
		repository.delete(aluno);
		
	}
	
	public Aluno atualizarAluno(Long id, Aluno novosDados) {
		Aluno existente = repository.findById(id).orElse(null);
		existente.setNomeAluno(novosDados.getNomeAluno());
		existente.setTurma(novosDados.getTurma());
		existente.setRa(novosDados.getRa());
		return repository.save(existente);
	}
	
	
	

}
