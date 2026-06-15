package com.helo.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.helo.br.entities.Funcionario;
import com.helo.br.entities.Setor;
import com.helo.br.repositories.FuncionarioRepository;
import com.helo.br.repositories.SetorRepository;

@Service
public class FuncionarioService {

	private final FuncionarioRepository funcionarioRepository;

	private final SetorRepository setorRepository;

	@Autowired
	public FuncionarioService(FuncionarioRepository funcionarioRepository, SetorRepository setorRepository) {
		this.funcionarioRepository = funcionarioRepository;
		this.setorRepository = setorRepository;
	}

	public Funcionario saveFuncionario(Funcionario funcionario) {

		Long setorId = funcionario.getSetor().getId();

		Setor setor = setorRepository.findById(setorId).orElseThrow(() -> new RuntimeException("setor não encontrado"));

		funcionario.setSetor(setor);

		return funcionarioRepository.save(funcionario);

	}

	public Funcionario getFuncionarioById(Long id) {
		return funcionarioRepository.findById(id).orElse(null);
	}

	public List<Funcionario> getAllFuncionarios() {
		return funcionarioRepository.findAll();
	}

	public void deleteFuncionario(Long id) {
		funcionarioRepository.deleteById(id);
	}
}
