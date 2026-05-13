package com.project.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.demo.entity.LigneCommandeAchat;
import com.project.demo.entity.CommandeAchat;
import com.project.demo.repo.LigneCommandeAchatRepository;
import com.project.demo.repo.CommandeAchatRepository;

@Service
public class LigneCommandeAchatServiceImpl implements LigneCommandeAchatService {

    @Autowired
    private LigneCommandeAchatRepository ligneCommandeAchatRepository;
    
    @Autowired
    private CommandeAchatRepository commandeAchatRepository;

    @Override
    public LigneCommandeAchat saveLigneCommandeAchat(LigneCommandeAchat ligne) {
        // Vérifier que la commande existe
        if (ligne.getCommande() != null && ligne.getCommande().getId() != null) {
            CommandeAchat commande = commandeAchatRepository.findById(ligne.getCommande().getId())
                    .orElseThrow(() -> new RuntimeException("Commande non trouvée avec l'ID : " + ligne.getCommande().getId()));
            ligne.setCommande(commande);
        }
        
        // Valider les données
        if (ligne.getQuantite() == null || ligne.getQuantite() <= 0) {
            throw new RuntimeException("La quantité doit être supérieure à 0");
        }
        if (ligne.getPrixUnitaire() == null || ligne.getPrixUnitaire() <= 0) {
            throw new RuntimeException("Le prix unitaire doit être supérieur à 0");
        }
        
        LigneCommandeAchat savedLigne = ligneCommandeAchatRepository.save(ligne);
        
        // Mettre à jour le montant total de la commande
        updateMontantTotalCommande(savedLigne.getCommande().getId());
        
        return savedLigne;
    }

    @Override
    public LigneCommandeAchat updateLigneCommandeAchat(LigneCommandeAchat ligne) {
        // Vérifier que la ligne existe
        LigneCommandeAchat existingLigne = getLigneCommandeAchat(ligne.getId());
        
        // Vérifier la commande si modifiée
        if (ligne.getCommande() != null && ligne.getCommande().getId() != null) {
            if (!ligne.getCommande().getId().equals(existingLigne.getCommande().getId())) {
                CommandeAchat commande = commandeAchatRepository.findById(ligne.getCommande().getId())
                        .orElseThrow(() -> new RuntimeException("Commande non trouvée avec l'ID : " + ligne.getCommande().getId()));
                ligne.setCommande(commande);
            }
        } else {
            ligne.setCommande(existingLigne.getCommande());
        }
        
        // Valider les données
        if (ligne.getQuantite() != null && ligne.getQuantite() <= 0) {
            throw new RuntimeException("La quantité doit être supérieure à 0");
        }
        if (ligne.getPrixUnitaire() != null && ligne.getPrixUnitaire() <= 0) {
            throw new RuntimeException("Le prix unitaire doit être supérieur à 0");
        }
        
        LigneCommandeAchat updatedLigne = ligneCommandeAchatRepository.save(ligne);
        
        // Mettre à jour le montant total de la commande
        updateMontantTotalCommande(updatedLigne.getCommande().getId());
        
        return updatedLigne;
    }

    @Override
    public void deleteLigneCommandeAchat(LigneCommandeAchat ligne) {
        Long commandeId = ligne.getCommande().getId();
        ligneCommandeAchatRepository.delete(ligne);
        
        // Mettre à jour le montant total de la commande
        updateMontantTotalCommande(commandeId);
    }

    @Override
    public void deleteLigneCommandeAchatById(Long id) {
        LigneCommandeAchat ligne = getLigneCommandeAchat(id);
        deleteLigneCommandeAchat(ligne);
    }

    @Override
    public LigneCommandeAchat getLigneCommandeAchat(Long id) {
        return ligneCommandeAchatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ligne de commande non trouvée avec l'ID : " + id));
    }

    @Override
    public List<LigneCommandeAchat> getAllLigneCommandeAchat() {
        return ligneCommandeAchatRepository.findAll();
    }

    @Override
    public List<LigneCommandeAchat> getLignesByCommande(Long commandeId) {
        return ligneCommandeAchatRepository.findAll()
                .stream()
                .filter(l -> l.getCommande() != null && l.getCommande().getId().equals(commandeId))
                .collect(Collectors.toList());
    }

    @Override
    public List<LigneCommandeAchat> getLignesByProduit(String produit) {
        return ligneCommandeAchatRepository.findAll()
                .stream()
                .filter(l -> l.getProduit() != null && l.getProduit().toLowerCase().contains(produit.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public Double getMontantTotalByCommande(Long commandeId) {
        return getLignesByCommande(commandeId)
                .stream()
                .mapToDouble(l -> l.getQuantite() * l.getPrixUnitaire())
                .sum();
    }

    @Override
    public Double getMoyennePrixUnitaireByProduit(String produit) {
        List<LigneCommandeAchat> lignes = getLignesByProduit(produit);
        
        if (lignes.isEmpty()) {
            return 0.0;
        }
        
        return lignes.stream()
                .mapToDouble(LigneCommandeAchat::getPrixUnitaire)
                .average()
                .orElse(0.0);
    }

    @Override
    public Integer getQuantiteTotaleByProduit(String produit) {
        return getLignesByProduit(produit)
                .stream()
                .mapToInt(LigneCommandeAchat::getQuantite)
                .sum();
    }

    @Override
    public List<Object[]> getStatistiquesParProduit() {
        return getAllLigneCommandeAchat()
                .stream()
                .collect(Collectors.groupingBy(
                    LigneCommandeAchat::getProduit,
                    Collectors.collectingAndThen(
                        Collectors.toList(),
                        lignes -> {
                            int quantiteTotale = lignes.stream().mapToInt(LigneCommandeAchat::getQuantite).sum();
                            double prixMoyen = lignes.stream().mapToDouble(LigneCommandeAchat::getPrixUnitaire).average().orElse(0.0);
                            double montantTotal = lignes.stream().mapToDouble(l -> l.getQuantite() * l.getPrixUnitaire()).sum();
                            return new Object[]{
                                lignes.get(0).getProduit(),
                                quantiteTotale,
                                prixMoyen,
                                montantTotal,
                                lignes.size()
                            };
                        }
                    )
                ))
                .values()
                .stream()
                .toList();
    }
    
    // Méthode privée pour mettre à jour le montant total d'une commande
    private void updateMontantTotalCommande(Long commandeId) {
        CommandeAchat commande = commandeAchatRepository.findById(commandeId)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée avec l'ID : " + commandeId));
        
        Double montantTotal = getMontantTotalByCommande(commandeId);
        commande.setMontant(montantTotal);
        commandeAchatRepository.save(commande);
    }
}