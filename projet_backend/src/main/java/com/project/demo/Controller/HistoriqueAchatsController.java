package com.project.demo.Controller;

import com.project.demo.entity.HistoriqueAchats;
import com.project.demo.entity.Fournisseur;
import com.project.demo.service.HistoriqueAchatsService;
import com.project.demo.service.FournisseurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/historique-achats")
@CrossOrigin(origins = "*")
public class HistoriqueAchatsController {

    @Autowired
    private HistoriqueAchatsService historiqueAchatsService;

    @Autowired
    private FournisseurService fournisseurService;

    // ========== ENDPOINTS CRUD STANDARD ==========

    // Créer un nouvel historique d'achat
    @PostMapping
    public ResponseEntity<HistoriqueAchats> createHistoriqueAchats(@RequestBody HistoriqueAchats historique) {
        try {
            // Vérifier que le fournisseur existe
            if (historique.getFournisseur() != null && historique.getFournisseur().getId() != null) {
                Fournisseur fournisseur = fournisseurService.getFournisseur(historique.getFournisseur().getId());
                if (fournisseur == null) {
                    return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
                historique.setFournisseur(fournisseur);
            }
            
            HistoriqueAchats savedHistorique = historiqueAchatsService.saveHistoriqueAchats(historique);
            return new ResponseEntity<>(savedHistorique, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer tous les historiques
    @GetMapping
    public ResponseEntity<List<HistoriqueAchats>> getAllHistoriqueAchats() {
        try {
            List<HistoriqueAchats> historiques = historiqueAchatsService.getAllHistoriqueAchats();
            if (historiques.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(historiques, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer un historique par son ID
    @GetMapping("/{id}")
    public ResponseEntity<HistoriqueAchats> getHistoriqueAchatsById(@PathVariable("id") Long id) {
        try {
            HistoriqueAchats historique = historiqueAchatsService.getHistoriqueAchats(id);
            return new ResponseEntity<>(historique, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Mettre à jour un historique
    @PutMapping("/{id}")
    public ResponseEntity<HistoriqueAchats> updateHistoriqueAchats(
            @PathVariable("id") Long id, 
            @RequestBody HistoriqueAchats historique) {
        try {
            // Vérifier que l'historique existe
            historiqueAchatsService.getHistoriqueAchats(id);
            
            historique.setId(id);
            
            // Vérifier le fournisseur si modifié
            if (historique.getFournisseur() != null && historique.getFournisseur().getId() != null) {
                Fournisseur fournisseur = fournisseurService.getFournisseur(historique.getFournisseur().getId());
                if (fournisseur == null) {
                    return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
                historique.setFournisseur(fournisseur);
            }
            
            HistoriqueAchats updatedHistorique = historiqueAchatsService.updateHistoriqueAchats(historique);
            return new ResponseEntity<>(updatedHistorique, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer un historique
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteHistoriqueAchats(@PathVariable("id") Long id) {
        try {
            historiqueAchatsService.getHistoriqueAchats(id);
            historiqueAchatsService.deleteHistoriqueAchatsById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer tous les historiques
    @DeleteMapping
    public ResponseEntity<HttpStatus> deleteAllHistoriqueAchats() {
        try {
            List<HistoriqueAchats> historiques = historiqueAchatsService.getAllHistoriqueAchats();
            for (HistoriqueAchats historique : historiques) {
                historiqueAchatsService.deleteHistoriqueAchats(historique);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== ENDPOINTS DE RECHERCHE SPÉCIFIQUES ==========

    // Récupérer les historiques par fournisseur
    @GetMapping("/fournisseur/{fournisseurId}")
    public ResponseEntity<List<HistoriqueAchats>> getHistoriqueByFournisseur(@PathVariable("fournisseurId") Long fournisseurId) {
        try {
            // Vérifier que le fournisseur existe
            Fournisseur fournisseur = fournisseurService.getFournisseur(fournisseurId);
            if (fournisseur == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            List<HistoriqueAchats> historiques = historiqueAchatsService.getHistoriqueByFournisseur(fournisseurId);
            if (historiques.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(historiques, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer les historiques par produit
    @GetMapping("/produit/{produit}")
    public ResponseEntity<List<HistoriqueAchats>> getHistoriqueByProduit(@PathVariable("produit") String produit) {
        try {
            List<HistoriqueAchats> historiques = historiqueAchatsService.getHistoriqueByProduit(produit);
            if (historiques.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(historiques, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer les historiques par fournisseur ET produit
    @GetMapping("/recherche")
    public ResponseEntity<List<HistoriqueAchats>> getHistoriqueByFournisseurAndProduit(
            @RequestParam("fournisseurId") Long fournisseurId,
            @RequestParam("produit") String produit) {
        try {
            // Vérifier que le fournisseur existe
            Fournisseur fournisseur = fournisseurService.getFournisseur(fournisseurId);
            if (fournisseur == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            List<HistoriqueAchats> historiques = historiqueAchatsService.getHistoriqueByFournisseurAndProduit(fournisseurId, produit);
            if (historiques.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(historiques, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== ENDPOINTS STATISTIQUES ==========

    // Obtenir la moyenne des délais de livraison pour un fournisseur
    @GetMapping("/fournisseur/{fournisseurId}/moyenne-delai")
    public ResponseEntity<Map<String, Object>> getMoyenneDelaiByFournisseur(@PathVariable("fournisseurId") Long fournisseurId) {
        try {
            // Vérifier que le fournisseur existe
            Fournisseur fournisseur = fournisseurService.getFournisseur(fournisseurId);
            if (fournisseur == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            Double moyenne = historiqueAchatsService.getMoyenneDelaiLivraisonByFournisseur(fournisseurId);
            
            Map<String, Object> response = Map.of(
                "fournisseurId", fournisseurId,
                "nomFournisseur", fournisseur.getNom(),
                "moyenneDelaiLivraison", moyenne,
                "nombreAchats", historiqueAchatsService.getHistoriqueByFournisseur(fournisseurId).size()
            );
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Obtenir la quantité totale achetée pour un produit
    @GetMapping("/produit/{produit}/quantite-totale")
    public ResponseEntity<Map<String, Object>> getQuantiteTotaleByProduit(@PathVariable("produit") String produit) {
        try {
            Integer quantiteTotale = historiqueAchatsService.getQuantiteTotaleAcheteeByProduit(produit);
            List<HistoriqueAchats> historiques = historiqueAchatsService.getHistoriqueByProduit(produit);
            
            Map<String, Object> response = Map.of(
                "produit", produit,
                "quantiteTotaleAchetee", quantiteTotale,
                "nombreAchats", historiques.size(),
                "fournisseursDistincts", historiques.stream()
                        .map(h -> h.getFournisseur().getNom())
                        .distinct()
                        .count()
            );
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Statistiques globales
    @GetMapping("/statistiques")
    public ResponseEntity<Map<String, Object>> getStatistiquesGlobales() {
        try {
            List<HistoriqueAchats> tousHistoriques = historiqueAchatsService.getAllHistoriqueAchats();
            
            if (tousHistoriques.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            
            // Compter les produits distincts
            long produitsDistincts = tousHistoriques.stream()
                    .map(HistoriqueAchats::getProduit)
                    .distinct()
                    .count();
            
            // Quantité totale achetée
            int quantiteTotale = tousHistoriques.stream()
                    .filter(h -> h.getQuantite() != null)
                    .mapToInt(HistoriqueAchats::getQuantite)
                    .sum();
            
            // Délai moyen global
            double delaiMoyenGlobal = tousHistoriques.stream()
                    .filter(h -> h.getDelaiLivraison() != null)
                    .mapToInt(HistoriqueAchats::getDelaiLivraison)
                    .average()
                    .orElse(0.0);
            
            Map<String, Object> response = Map.of(
                "nombreTotalAchats", tousHistoriques.size(),
                "produitsDistincts", produitsDistincts,
                "quantiteTotaleAchetee", quantiteTotale,
                "delaiLivraisonMoyenGlobal", delaiMoyenGlobal,
                "fournisseursDistincts", tousHistoriques.stream()
                        .map(h -> h.getFournisseur().getId())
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
    public ResponseEntity<HistoriqueAchats> updateQuantite(
            @PathVariable("id") Long id,
            @RequestParam("quantite") Integer quantite) {
        try {
            HistoriqueAchats historique = historiqueAchatsService.getHistoriqueAchats(id);
            historique.setQuantite(quantite);
            HistoriqueAchats updated = historiqueAchatsService.updateHistoriqueAchats(historique);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Mettre à jour uniquement le délai de livraison
    @PatchMapping("/{id}/delai")
    public ResponseEntity<HistoriqueAchats> updateDelaiLivraison(
            @PathVariable("id") Long id,
            @RequestParam("delai") Integer delai) {
        try {
            HistoriqueAchats historique = historiqueAchatsService.getHistoriqueAchats(id);
            historique.setDelaiLivraison(delai);
            HistoriqueAchats updated = historiqueAchatsService.updateHistoriqueAchats(historique);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}