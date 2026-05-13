package com.project.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.demo.entity.HistoriqueAchats;
import com.project.demo.entity.Fournisseur;
import com.project.demo.repo.HistoriqueAchatsRepository;
import com.project.demo.repo.FournisseurRepository;

@Service
public class HistoriqueAchatsServiceImpl implements HistoriqueAchatsService {

    @Autowired
    private HistoriqueAchatsRepository historiqueAchatsRepository;
    
    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Override
    public HistoriqueAchats saveHistoriqueAchats(HistoriqueAchats historique) {
        // Vérifier que le fournisseur existe
        if (historique.getFournisseur() != null && historique.getFournisseur().getId() != null) {
            Fournisseur fournisseur = fournisseurRepository.findById(historique.getFournisseur().getId())
                    .orElseThrow(() -> new RuntimeException("Fournisseur non trouvé avec l'ID : " + historique.getFournisseur().getId()));
            historique.setFournisseur(fournisseur);
        }
        return historiqueAchatsRepository.save(historique);
    }

    @Override
    public HistoriqueAchats updateHistoriqueAchats(HistoriqueAchats historique) {
        // Vérifier que l'historique existe
        HistoriqueAchats existingHistorique = getHistoriqueAchats(historique.getId());
        if (existingHistorique == null) {
            throw new RuntimeException("Historique non trouvé avec l'ID : " + historique.getId());
        }
        
        // Vérifier le fournisseur si modifié
        if (historique.getFournisseur() != null && historique.getFournisseur().getId() != null) {
            Fournisseur fournisseur = fournisseurRepository.findById(historique.getFournisseur().getId())
                    .orElseThrow(() -> new RuntimeException("Fournisseur non trouvé avec l'ID : " + historique.getFournisseur().getId()));
            historique.setFournisseur(fournisseur);
        }
        
        return historiqueAchatsRepository.save(historique);
    }

    @Override
    public void deleteHistoriqueAchats(HistoriqueAchats historique) {
        historiqueAchatsRepository.delete(historique);
    }

    @Override
    public void deleteHistoriqueAchatsById(Long id) {
        historiqueAchatsRepository.deleteById(id);
    }

    @Override
    public HistoriqueAchats getHistoriqueAchats(Long id) {
        return historiqueAchatsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historique non trouvé avec l'ID : " + id));
    }

    @Override
    public List<HistoriqueAchats> getAllHistoriqueAchats() {
        return historiqueAchatsRepository.findAll();
    }

    @Override
    public List<HistoriqueAchats> getHistoriqueByFournisseur(Long fournisseurId) {
        return historiqueAchatsRepository.findAll()
                .stream()
                .filter(h -> h.getFournisseur() != null && h.getFournisseur().getId().equals(fournisseurId))
                .collect(Collectors.toList());
    }

    @Override
    public List<HistoriqueAchats> getHistoriqueByProduit(String produit) {
        return historiqueAchatsRepository.findAll()
                .stream()
                .filter(h -> h.getProduit() != null && h.getProduit().toLowerCase().contains(produit.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<HistoriqueAchats> getHistoriqueByFournisseurAndProduit(Long fournisseurId, String produit) {
        return historiqueAchatsRepository.findAll()
                .stream()
                .filter(h -> h.getFournisseur() != null && h.getFournisseur().getId().equals(fournisseurId))
                .filter(h -> h.getProduit() != null && h.getProduit().toLowerCase().contains(produit.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public Double getMoyenneDelaiLivraisonByFournisseur(Long fournisseurId) {
        List<HistoriqueAchats> historiques = getHistoriqueByFournisseur(fournisseurId);
        
        if (historiques.isEmpty()) {
            return 0.0;
        }
        
        return historiques.stream()
                .filter(h -> h.getDelaiLivraison() != null)
                .mapToInt(HistoriqueAchats::getDelaiLivraison)
                .average()
                .orElse(0.0);
    }

    @Override
    public Integer getQuantiteTotaleAcheteeByProduit(String produit) {
        return getHistoriqueByProduit(produit)
                .stream()
                .filter(h -> h.getQuantite() != null)
                .mapToInt(HistoriqueAchats::getQuantite)
                .sum();
    }
}