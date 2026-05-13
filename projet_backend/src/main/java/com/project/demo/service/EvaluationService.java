package com.project.demo.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.demo.entity.Fournisseur;
import com.project.demo.entity.HistoriqueAchats;
import com.project.demo.entity.LigneCommandeAchat;
import com.project.demo.entity.OffreComparaisonDTO;
import com.project.demo.repo.FournisseurRepository;
import com.project.demo.repo.HistoriqueAchatsRepository;
import com.project.demo.repo.LigneCommandeAchatRepository;

@Service
public class EvaluationService {

    @Autowired
    private FournisseurRepository fournisseurRepository;

 

    @Autowired
    private LigneCommandeAchatRepository ligneCommandeRepository;

    public Double calculerEfficacite(Long fournisseurId) {
        return 8.5;
    }

    public List<OffreComparaisonDTO> comparerFournisseursParMontant() {

        // Récupérer toutes les lignes de commande
        List<LigneCommandeAchat> lignes =
                ligneCommandeRepository.findAll();

        // Grouper par fournisseur
        Map<Fournisseur, List<LigneCommandeAchat>> grouped =
                lignes.stream()
                        .collect(Collectors.groupingBy(
                                ligne -> ligne.getCommande().getFournisseur()
                        ));

        List<OffreComparaisonDTO> resultats = new ArrayList<>();

        for (Map.Entry<Fournisseur, List<LigneCommandeAchat>> entry
                : grouped.entrySet()) {

            Fournisseur fournisseur = entry.getKey();

            List<LigneCommandeAchat> lignesFournisseur =
                    entry.getValue();

            // Calcul du montant total
            double montantTotal = lignesFournisseur.stream()
                    .mapToDouble(l ->
                            l.getPrixUnitaire() * l.getQuantite()
                    )
                    .sum();

            OffreComparaisonDTO dto = new OffreComparaisonDTO();

            dto.setFournisseurId(fournisseur.getId());

            // ici on utilise scoreGlobal pour stocker le montant
            dto.setScoreGlobal(montantTotal);

            resultats.add(dto);
        }

        // Trier par montant décroissant
        resultats.sort(
                Comparator.comparing(
                        OffreComparaisonDTO::getScoreGlobal
                ).reversed()
        );

        return resultats;
    }

   
}