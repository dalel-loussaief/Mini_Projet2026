package com.project.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.demo.entity.Fournisseur;
import com.project.demo.repo.FournisseurRepository;

@Service 
public class FournisseurServiceImpl  implements FournisseurService {
	@Autowired 
	 FournisseurRepository fournisseurRepository;

	@Override
	public Fournisseur saveFournisseur(Fournisseur f) {
		return fournisseurRepository.save(f); 
	}

	@Override
	public Fournisseur updateFournisseur(Fournisseur f) {
		return fournisseurRepository.save(f); 
	}

	@Override
	public void deleteFournisseur(Fournisseur f) {
		fournisseurRepository.delete(f);
		
	}

	@Override
	public void deleteFournisseurById(Long id) {
		fournisseurRepository.deleteById(id);
		
	}

	@Override
	public Fournisseur getFournisseur(Long id) {
		return  fournisseurRepository.findById(id).get();
	}
	@Override
	public List<Fournisseur> getAllFournisseur() {
		return fournisseurRepository.findAll();
	}

	@Override
	public Fournisseur findByUsername(String username) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
}
