package com.project.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.project.demo.entity.LigneCommandeAchat;

public interface LigneCommandeAchatRepository extends JpaRepository< LigneCommandeAchat, Long>{

	List<LigneCommandeAchat> findByProduit(String produit);

}
