package com.senai.cadastroaluno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.cadastroaluno.entities.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno,Long> {
	

}
