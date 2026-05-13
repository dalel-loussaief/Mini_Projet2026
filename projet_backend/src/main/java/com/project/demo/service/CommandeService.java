package com.project.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.demo.entity.CommandeAchat;
import com.project.demo.entity.HistoriqueAchats;
import com.project.demo.entity.LigneCommandeAchat;
import com.project.demo.repo.CommandeAchatRepository;
import com.project.demo.repo.HistoriqueAchatsRepository;

import jakarta.transaction.Transactional;

@Service
public class CommandeService {
    @Autowired private CommandeAchatRepository commandeRepository;
    @Autowired private HistoriqueAchatsRepository historiqueRepository;
    
    @Transactional
    public void mettreAJourStatut(Long commandeId, String nouveauStatut) {
        CommandeAchat cmd = commandeRepository.findById(commandeId).orElseThrow();
        cmd.setStatut(nouveauStatut);
        
        if ("LIVREE".equals(nouveauStatut)) {
            // Ajouter à l'historique
            for (LigneCommandeAchat ligne : cmd.getLignes()) {
                HistoriqueAchats histo = new HistoriqueAchats();
                histo.setFournisseur(cmd.getFournisseur());
                histo.setProduit(ligne.getProduit());
                histo.setQuantite(ligne.getQuantite());
                histo.getDelaiLivraison(/* calculer délai */);
                historiqueRepository.save(histo);
            }
        }
        commandeRepository.save(cmd);
    }
}