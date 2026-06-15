package com.helo.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.helo.br.entities.Setor;
import com.helo.br.repositories.SetorRepository;

@Service
public class SetorService {

	private final SetorRepository setorRepository;

	@Autowired
	public SetorService(SetorRepository setorRepository) {
		this.setorRepository = setorRepository;
	}

	public Setor saveSetor(Setor setor) {
		return setorRepository.save(setor);
	}

	public Setor getSetorById(Long id) {
		return setorRepository.findById(id).orElse(null);
	}

	public List<Setor> getAllSetores() {
		return setorRepository.findAll();
	}

	public void deleteSetor(Long id) {
		setorRepository.deleteById(id);
	}
}
