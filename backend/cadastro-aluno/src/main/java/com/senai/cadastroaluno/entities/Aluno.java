package com.senai.cadastroaluno.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "tb_aluno")
public class Aluno {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O nome é obrigatório")
	private String nomeAluno;
	
	@NotBlank(message = "A inserção de turma é obrigatória")
	private String turma;
	
	@NotBlank(message = "O ra é obrigatório")
	private String ra;
	
	
	//Constructors
	public Aluno() {
		
	}
	
	public Aluno (Long id, String nomeAluno, String turma, String ra) {
		this.id = id;
		this.nomeAluno = nomeAluno;
		this.turma = turma;
		this.ra = ra;
	}

	//Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomeAluno() {
		return nomeAluno;
	}

	public void setNomeAluno(String nomeAluno) {
		this.nomeAluno = nomeAluno;
	}

	public String getTurma() {
		return turma;
	}

	public void setTurma(String turma) {
		this.turma = turma;
	}

	public String getRa() {
		return ra;
	}

	public void setRa(String ra) {
		this.ra = ra;
	}
	
	
	
}




