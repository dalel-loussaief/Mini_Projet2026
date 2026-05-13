package com.project.demo.service;

import java.util.List;

import com.project.demo.entity.HistoriqueAchats;

public interface HistoriqueAchatsService {
    HistoriqueAchats saveHistoriqueAchats(HistoriqueAchats historique);
    HistoriqueAchats updateHistoriqueAchats(HistoriqueAchats historique);
    void deleteHistoriqueAchats(HistoriqueAchats historique);
    void deleteHistoriqueAchatsById(Long id);
    HistoriqueAchats getHistoriqueAchats(Long id);
    List<HistoriqueAchats> getAllHistoriqueAchats();
    
    // Méthodes supplémentaires
    List<HistoriqueAchats> getHistoriqueByFournisseur(Long fournisseurId);
    List<HistoriqueAchats> getHistoriqueByProduit(String produit);
    List<HistoriqueAchats> getHistoriqueByFournisseurAndProduit(Long fournisseurId, String produit);
    Double getMoyenneDelaiLivraisonByFournisseur(Long fournisseurId);
    Integer getQuantiteTotaleAcheteeByProduit(String produit);
}