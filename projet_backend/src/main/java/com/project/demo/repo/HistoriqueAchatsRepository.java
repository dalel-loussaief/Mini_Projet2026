package com.project.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.demo.entity.HistoriqueAchats;


public interface HistoriqueAchatsRepository extends JpaRepository<HistoriqueAchats, Long>{
	 List<HistoriqueAchats> findByFournisseurId(Long fournisseurId);
	    List<HistoriqueAchats> findByProduit(String produit);
		List<HistoriqueAchats> findByFournisseurIdAndProduit(Long id, String produit);
}
