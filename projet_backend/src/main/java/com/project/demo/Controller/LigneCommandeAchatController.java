package com.project.demo.Controller;

import com.project.demo.entity.LigneCommandeAchat;
import com.project.demo.entity.LigneCommandeAchatDTO;
import com.project.demo.entity.CommandeAchat;
import com.project.demo.service.LigneCommandeAchatService;
import com.project.demo.service.CommandeAchatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lignes-commande")
@CrossOrigin(origins = "*")
public class LigneCommandeAchatController {

    @Autowired
    private LigneCommandeAchatService ligneCommandeAchatService;

    @Autowired
    private CommandeAchatService commandeAchatService;

    // ========== ENDPOINTS CRUD STANDARD ==========

    // Créer une nouvelle ligne de commande
    @PostMapping
    public ResponseEntity<LigneCommandeAchat> createLigneCommandeAchat(@RequestBody LigneCommandeAchat ligne) {
        try {
            // Vérifier que la commande existe
            if (ligne.getCommande() != null && ligne.getCommande().getId() != null) {
                CommandeAchat commande = commandeAchatService.getCommandeAchat(ligne.getCommande().getId());
                if (commande == null) {
                    return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
                ligne.setCommande(commande);
            } else {
                return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
            }
            
            LigneCommandeAchat savedLigne = ligneCommandeAchatService.saveLigneCommandeAchat(ligne);
            return new ResponseEntity<>(savedLigne, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Créer plusieurs lignes pour une commande
    @PostMapping("/batch")
    public ResponseEntity<List<LigneCommandeAchat>> createMultipleLignes(
            @RequestParam("commandeId") Long commandeId,
            @RequestBody List<LigneCommandeAchat> lignes) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(commandeId);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            for (LigneCommandeAchat ligne : lignes) {
                ligne.setCommande(commande);
                ligneCommandeAchatService.saveLigneCommandeAchat(ligne);
            }
            
            return new ResponseEntity<>(lignes, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer toutes les lignes
 // Dans LigneCommandeAchatController.java
    @GetMapping
    public ResponseEntity<List<LigneCommandeAchatDTO>> getAllLignes() {
        try {
            List<LigneCommandeAchat> lignes = ligneCommandeAchatService.getAllLigneCommandeAchat();
            if (lignes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            
            // Convertir en DTO
            List<LigneCommandeAchatDTO> dtos = lignes.stream()
                .map(l -> new LigneCommandeAchatDTO(
                    l.getId(),
                    l.getProduit(),
                    l.getQuantite(),
                    l.getPrixUnitaire(),
                    l.getCommande() != null ? l.getCommande().getId() : null
                ))
                .collect(Collectors.toList());
                
            return new ResponseEntity<>(dtos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer une ligne par son ID
    @GetMapping("/{id}")
    public ResponseEntity<LigneCommandeAchat> getLigneById(@PathVariable("id") Long id) {
        try {
            LigneCommandeAchat ligne = ligneCommandeAchatService.getLigneCommandeAchat(id);
            return new ResponseEntity<>(ligne, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Mettre à jour une ligne
    @PutMapping("/{id}")
    public ResponseEntity<LigneCommandeAchat> updateLigne(
            @PathVariable("id") Long id,
            @RequestBody LigneCommandeAchat ligne) {
        try {
            // Vérifier que la ligne existe
            ligneCommandeAchatService.getLigneCommandeAchat(id);
            
            ligne.setId(id);
            
            // Vérifier la commande si modifiée
            if (ligne.getCommande() != null && ligne.getCommande().getId() != null) {
                CommandeAchat commande = commandeAchatService.getCommandeAchat(ligne.getCommande().getId());
                if (commande == null) {
                    return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
                ligne.setCommande(commande);
            }
            
            LigneCommandeAchat updatedLigne = ligneCommandeAchatService.updateLigneCommandeAchat(ligne);
            return new ResponseEntity<>(updatedLigne, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer une ligne
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteLigne(@PathVariable("id") Long id) {
        try {
            ligneCommandeAchatService.getLigneCommandeAchat(id);
            ligneCommandeAchatService.deleteLigneCommandeAchatById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer toutes les lignes
    @DeleteMapping
    public ResponseEntity<HttpStatus> deleteAllLignes() {
        try {
            List<LigneCommandeAchat> lignes = ligneCommandeAchatService.getAllLigneCommandeAchat();
            for (LigneCommandeAchat ligne : lignes) {
                ligneCommandeAchatService.deleteLigneCommandeAchat(ligne);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== ENDPOINTS SPÉCIFIQUES ==========

    // Récupérer les lignes d'une commande spécifique
    @GetMapping("/commande/{commandeId}")
    public ResponseEntity<List<LigneCommandeAchat>> getLignesByCommande(@PathVariable("commandeId") Long commandeId) {
        try {
            // Vérifier que la commande existe
            CommandeAchat commande = commandeAchatService.getCommandeAchat(commandeId);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            List<LigneCommandeAchat> lignes = ligneCommandeAchatService.getLignesByCommande(commandeId);
            if (lignes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(lignes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer les lignes par produit
    @GetMapping("/produit/{produit}")
    public ResponseEntity<List<LigneCommandeAchat>> getLignesByProduit(@PathVariable("produit") String produit) {
        try {
            List<LigneCommandeAchat> lignes = ligneCommandeAchatService.getLignesByProduit(produit);
            if (lignes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(lignes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer les lignes par commande et produit
    @GetMapping("/recherche")
    public ResponseEntity<List<LigneCommandeAchat>> getLignesByCommandeAndProduit(
            @RequestParam(value = "commandeId", required = false) Long commandeId,
            @RequestParam(value = "produit", required = false) String produit) {
        try {
            List<LigneCommandeAchat> lignes = ligneCommandeAchatService.getAllLigneCommandeAchat();
            
            if (commandeId != null) {
                lignes = lignes.stream()
                        .filter(l -> l.getCommande() != null && l.getCommande().getId().equals(commandeId))
                        .toList();
            }
            
            if (produit != null && !produit.isEmpty()) {
                lignes = lignes.stream()
                        .filter(l -> l.getProduit() != null && l.getProduit().toLowerCase().contains(produit.toLowerCase()))
                        .toList();
            }
            
            if (lignes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(lignes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== ENDPOINTS DE CALCUL ==========

    // Calculer le montant total d'une ligne
    @GetMapping("/{id}/montant")
    public ResponseEntity<Map<String, Object>> getMontantLigne(@PathVariable("id") Long id) {
        try {
            LigneCommandeAchat ligne = ligneCommandeAchatService.getLigneCommandeAchat(id);
            Double montant = ligne.getQuantite() * ligne.getPrixUnitaire();
            
            Map<String, Object> response = Map.of(
                "ligneId", id,
                "produit", ligne.getProduit(),
                "quantite", ligne.getQuantite(),
                "prixUnitaire", ligne.getPrixUnitaire(),
                "montantTotal", montant
            );
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Calculer le montant total d'une commande
    @GetMapping("/commande/{commandeId}/montant-total")
    public ResponseEntity<Map<String, Object>> getMontantTotalCommande(@PathVariable("commandeId") Long commandeId) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(commandeId);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            Double montantTotal = ligneCommandeAchatService.getMontantTotalByCommande(commandeId);
            List<LigneCommandeAchat> lignes = ligneCommandeAchatService.getLignesByCommande(commandeId);
            
            Map<String, Object> response = Map.of(
                "commandeId", commandeId,
                "dateCommande", commande.getDate(),
                "fournisseur", commande.getFournisseur() != null ? commande.getFournisseur().getNom() : "Non spécifié",
                "nombreLignes", lignes.size(),
                "montantTotal", montantTotal
            );
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== ENDPOINTS STATISTIQUES ==========

    // Statistiques par produit
    @GetMapping("/statistiques/produit")
    public ResponseEntity<List<Map<String, Object>>> getStatistiquesParProduit() {
        try {
            List<Object[]> stats = ligneCommandeAchatService.getStatistiquesParProduit();
            
            List<Map<String, Object>> result = stats.stream()
                    .map(stat -> Map.of(
                        "produit", stat[0],
                        "quantiteTotale", stat[1],
                        "prixMoyen", stat[2],
                        "montantTotal", stat[3],
                        "nombreCommandes", stat[4]
                    ))
                    .toList();
            
            if (result.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Statistiques globales
    @GetMapping("/statistiques/globales")
    public ResponseEntity<Map<String, Object>> getStatistiquesGlobales() {
        try {
            List<LigneCommandeAchat> toutesLignes = ligneCommandeAchatService.getAllLigneCommandeAchat();
            
            if (toutesLignes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            
            int nombreTotalLignes = toutesLignes.size();
            long produitsDistincts = toutesLignes.stream()
                    .map(LigneCommandeAchat::getProduit)
                    .distinct()
                    .count();
            
            int quantiteTotale = toutesLignes.stream()
                    .mapToInt(LigneCommandeAchat::getQuantite)
                    .sum();
            
            double montantTotalGlobal = toutesLignes.stream()
                    .mapToDouble(l -> l.getQuantite() * l.getPrixUnitaire())
                    .sum();
            
            double prixMoyenGlobal = toutesLignes.stream()
                    .mapToDouble(LigneCommandeAchat::getPrixUnitaire)
                    .average()
                    .orElse(0.0);
            
            Map<String, Object> response = Map.of(
                "nombreTotalLignes", nombreTotalLignes,
                "produitsDistincts", produitsDistincts,
                "quantiteTotale", quantiteTotale,
                "montantTotalGlobal", montantTotalGlobal,
                "prixMoyenGlobal", prixMoyenGlobal
            );
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Moyenne des prix par produit
    @GetMapping("/produit/{produit}/moyenne-prix")
    public ResponseEntity<Map<String, Object>> getMoyennePrixByProduit(@PathVariable("produit") String produit) {
        try {
            Double moyenne = ligneCommandeAchatService.getMoyennePrixUnitaireByProduit(produit);
            Integer quantiteTotale = ligneCommandeAchatService.getQuantiteTotaleByProduit(produit);
            List<LigneCommandeAchat> lignes = ligneCommandeAchatService.getLignesByProduit(produit);
            
            Map<String, Object> response = Map.of(
                "produit", produit,
                "prixMoyen", moyenne,
                "quantiteTotale", quantiteTotale,
                "nombreAchats", lignes.size(),
                "fournisseursDistincts", lignes.stream()
                        .map(l -> l.getCommande().getFournisseur() != null ? 
                                l.getCommande().getFournisseur().getNom() : "Inconnu")
                        .distinct()
                        .count()
            );
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== ENDPOINTS DE MISE À JOUR PARTIELLE ==========

    // Mettre à jour uniquement la quantité
    @PatchMapping("/{id}/quantite")
    public ResponseEntity<LigneCommandeAchat> updateQuantite(
            @PathVariable("id") Long id,
            @RequestParam("quantite") Integer quantite) {
        try {
            LigneCommandeAchat ligne = ligneCommandeAchatService.getLigneCommandeAchat(id);
            ligne.setQuantite(quantite);
            LigneCommandeAchat updated = ligneCommandeAchatService.updateLigneCommandeAchat(ligne);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Mettre à jour uniquement le prix unitaire
    @PatchMapping("/{id}/prix")
    public ResponseEntity<LigneCommandeAchat> updatePrixUnitaire(
            @PathVariable("id") Long id,
            @RequestParam("prix") Double prix) {
        try {
            LigneCommandeAchat ligne = ligneCommandeAchatService.getLigneCommandeAchat(id);
            ligne.setPrixUnitaire(prix);
            LigneCommandeAchat updated = ligneCommandeAchatService.updateLigneCommandeAchat(ligne);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}