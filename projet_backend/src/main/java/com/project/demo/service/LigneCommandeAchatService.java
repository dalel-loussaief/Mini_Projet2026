package com.project.demo.service;

import java.util.List;

import com.project.demo.entity.LigneCommandeAchat;

public interface LigneCommandeAchatService {
    LigneCommandeAchat saveLigneCommandeAchat(LigneCommandeAchat ligne);
    LigneCommandeAchat updateLigneCommandeAchat(LigneCommandeAchat ligne);
    void deleteLigneCommandeAchat(LigneCommandeAchat ligne);
    void deleteLigneCommandeAchatById(Long id);
    LigneCommandeAchat getLigneCommandeAchat(Long id);
    List<LigneCommandeAchat> getAllLigneCommandeAchat();
    
    // Méthodes spécifiques
    List<LigneCommandeAchat> getLignesByCommande(Long commandeId);
    List<LigneCommandeAchat> getLignesByProduit(String produit);
    Double getMontantTotalByCommande(Long commandeId);
    Double getMoyennePrixUnitaireByProduit(String produit);
    Integer getQuantiteTotaleByProduit(String produit);
    List<Object[]> getStatistiquesParProduit();
}