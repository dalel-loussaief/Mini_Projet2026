package com.project.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.demo.entity.Fournisseur;

public interface FournisseurRepository  extends JpaRepository<Fournisseur, Long> {

}
