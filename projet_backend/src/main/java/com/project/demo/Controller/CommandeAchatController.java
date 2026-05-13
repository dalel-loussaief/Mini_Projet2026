package com.project.demo.Controller;

import com.project.demo.entity.CommandeAchat;
import com.project.demo.entity.LigneCommandeAchat;
import com.project.demo.entity.Fournisseur;
import com.project.demo.service.CommandeAchatService;
import com.project.demo.service.FournisseurService;
import com.project.demo.repo.LigneCommandeAchatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/commandes-achat")
@CrossOrigin(origins = "*")
public class CommandeAchatController {

    @Autowired
    private CommandeAchatService commandeAchatService;

    @Autowired
    private FournisseurService fournisseurService;

    @Autowired
    private LigneCommandeAchatRepository ligneCommandeAchatRepository;

    // Créer une nouvelle commande d'achat
/*    @PostMapping
    public ResponseEntity<CommandeAchat> createCommandeAchat(@RequestBody CommandeAchat commandeAchat) {
        try {
            // Vérifier et associer le fournisseur
            if (commandeAchat.getFournisseur() != null && commandeAchat.getFournisseur().getId() != null) {
                Fournisseur fournisseur = fournisseurService.getFournisseur(commandeAchat.getFournisseur().getId());
                if (fournisseur == null) {
                    return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                }
                commandeAchat.setFournisseur(fournisseur);
            }
            
            // Définir la date si non fournie
            if (commandeAchat.getDate() == null) {
                commandeAchat.setDate(LocalDate.now());
            }
            
            // Initialiser le montant à 0 si non défini
            if (commandeAchat.getMontant() == null) {
                commandeAchat.setMontant(0.0);
            }
            
            CommandeAchat savedCommande = commandeAchatService.saveCommandeAchat(commandeAchat);
            return new ResponseEntity<>(savedCommande, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }*/
    @PostMapping
    public ResponseEntity<CommandeAchat> createCommandeAchat(@RequestBody CommandeAchat commandeAchat) {
        try {

            if (commandeAchat.getFournisseur() != null &&
                commandeAchat.getFournisseur().getId() != null) {

                Fournisseur fournisseur = fournisseurService.getFournisseur(
                    commandeAchat.getFournisseur().getId()
                );

                if (fournisseur == null) {
                    return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
                }

                commandeAchat.setFournisseur(fournisseur);
            }

            if (commandeAchat.getDate() == null) {
                commandeAchat.setDate(LocalDate.now());
            }

            if (commandeAchat.getMontant() == null) {
                commandeAchat.setMontant(0.0);
            }

            CommandeAchat saved = commandeAchatService.saveCommandeAchat(commandeAchat);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 IMPORTANT
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    // Récupérer toutes les commandes d'achat
    @GetMapping
    public ResponseEntity<List<CommandeAchat>> getAllCommandesAchat() {
        try {
            List<CommandeAchat> commandes = commandeAchatService.getAllCommandeAchat();
            if (commandes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(commandes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer une commande d'achat par son ID
    @GetMapping("/{id}")
    public ResponseEntity<CommandeAchat> getCommandeAchatById(@PathVariable("id") Long id) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(id);
            if (commande != null) {
                return new ResponseEntity<>(commande, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Mettre à jour une commande d'achat
    @PutMapping("/{id}")
    public ResponseEntity<CommandeAchat> updateCommandeAchat(@PathVariable("id") Long id, @RequestBody CommandeAchat commandeAchat) {
        try {
            CommandeAchat existingCommande = commandeAchatService.getCommandeAchat(id);
            if (existingCommande != null) {
                commandeAchat.setId(id);
                
                // Vérifier le fournisseur si modifié
                if (commandeAchat.getFournisseur() != null && commandeAchat.getFournisseur().getId() != null) {
                    Fournisseur fournisseur = fournisseurService.getFournisseur(commandeAchat.getFournisseur().getId());
                    if (fournisseur == null) {
                        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
                    }
                    commandeAchat.setFournisseur(fournisseur);
                }
                
                CommandeAchat updatedCommande = commandeAchatService.updateCommandeAchat(commandeAchat);
                return new ResponseEntity<>(updatedCommande, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer une commande d'achat
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteCommandeAchat(@PathVariable("id") Long id) {
        try {
            CommandeAchat existingCommande = commandeAchatService.getCommandeAchat(id);
            if (existingCommande != null) {
                commandeAchatService.deleteCommandeAchatById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer toutes les commandes
    @DeleteMapping
    public ResponseEntity<HttpStatus> deleteAllCommandes() {
        try {
            List<CommandeAchat> commandes = commandeAchatService.getAllCommandeAchat();
            for (CommandeAchat commande : commandes) {
                commandeAchatService.deleteCommandeAchat(commande);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer les commandes par fournisseur
    @GetMapping("/fournisseur/{fournisseurId}")
    public ResponseEntity<List<CommandeAchat>> getCommandesByFournisseur(@PathVariable("fournisseurId") Long fournisseurId) {
        try {
            Fournisseur fournisseur = fournisseurService.getFournisseur(fournisseurId);
            if (fournisseur == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            List<CommandeAchat> commandes = commandeAchatService.getAllCommandeAchat()
                    .stream()
                    .filter(c -> c.getFournisseur() != null && c.getFournisseur().getId().equals(fournisseurId))
                    .toList();
            
            if (commandes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(commandes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer les commandes par statut
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<CommandeAchat>> getCommandesByStatut(@PathVariable("statut") String statut) {
        try {
            List<CommandeAchat> commandes = commandeAchatService.getAllCommandeAchat()
                    .stream()
                    .filter(c -> c.getStatut() != null && c.getStatut().equalsIgnoreCase(statut))
                    .toList();
            
            if (commandes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(commandes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer les commandes entre deux dates
    @GetMapping("/periode")
    public ResponseEntity<List<CommandeAchat>> getCommandesBetweenDates(
            @RequestParam("debut") String debut,
            @RequestParam("fin") String fin) {
        try {
            LocalDate dateDebut = LocalDate.parse(debut);
            LocalDate dateFin = LocalDate.parse(fin);
            
            List<CommandeAchat> commandes = commandeAchatService.getAllCommandeAchat()
                    .stream()
                    .filter(c -> c.getDate() != null 
                            && !c.getDate().isBefore(dateDebut) 
                            && !c.getDate().isAfter(dateFin))
                    .toList();
            
            if (commandes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(commandes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Mettre à jour le statut d'une commande
    @PatchMapping("/{id}/statut")
    public ResponseEntity<CommandeAchat> updateStatutCommande(
            @PathVariable("id") Long id, 
            @RequestParam("statut") String statut) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(id);
            if (commande != null) {
                commande.setStatut(statut);
                CommandeAchat updatedCommande = commandeAchatService.updateCommandeAchat(commande);
                return new ResponseEntity<>(updatedCommande, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ========== ENDPOINTS POUR LES LIGNES DE COMMANDE ==========

    // Ajouter une ligne à une commande
    @PostMapping("/{commandeId}/lignes")
    public ResponseEntity<LigneCommandeAchat> addLigneToCommande(
            @PathVariable("commandeId") Long commandeId,
            @RequestBody LigneCommandeAchat ligne) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(commandeId);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            ligne.setCommande(commande);
            LigneCommandeAchat savedLigne = ligneCommandeAchatRepository.save(ligne);
            
            // Mettre à jour le montant total de la commande
            updateMontantTotal(commande);
            
            return new ResponseEntity<>(savedLigne, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Ajouter plusieurs lignes à une commande
    @PostMapping("/{commandeId}/lignes/batch")
    public ResponseEntity<List<LigneCommandeAchat>> addLignesToCommande(
            @PathVariable("commandeId") Long commandeId,
            @RequestBody List<LigneCommandeAchat> lignes) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(commandeId);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            for (LigneCommandeAchat ligne : lignes) {
                ligne.setCommande(commande);
            }
            
            List<LigneCommandeAchat> savedLignes = ligneCommandeAchatRepository.saveAll(lignes);
            
            // Mettre à jour le montant total de la commande
            updateMontantTotal(commande);
            
            return new ResponseEntity<>(savedLignes, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer toutes les lignes d'une commande
    @GetMapping("/{commandeId}/lignes")
    public ResponseEntity<List<LigneCommandeAchat>> getLignesByCommande(@PathVariable("commandeId") Long commandeId) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(commandeId);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            List<LigneCommandeAchat> lignes = ligneCommandeAchatRepository.findAll()
                    .stream()
                    .filter(l -> l.getCommande() != null && l.getCommande().getId().equals(commandeId))
                    .toList();
            
            if (lignes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(lignes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Récupérer une ligne spécifique
    @GetMapping("/lignes/{ligneId}")
    public ResponseEntity<LigneCommandeAchat> getLigneById(@PathVariable("ligneId") Long ligneId) {
        try {
            LigneCommandeAchat ligne = ligneCommandeAchatRepository.findById(ligneId).orElse(null);
            if (ligne != null) {
                return new ResponseEntity<>(ligne, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Mettre à jour une ligne
    @PutMapping("/lignes/{ligneId}")
    public ResponseEntity<LigneCommandeAchat> updateLigne(
            @PathVariable("ligneId") Long ligneId,
            @RequestBody LigneCommandeAchat ligne) {
        try {
            LigneCommandeAchat existingLigne = ligneCommandeAchatRepository.findById(ligneId).orElse(null);
            if (existingLigne == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            ligne.setId(ligneId);
            ligne.setCommande(existingLigne.getCommande());
            LigneCommandeAchat updatedLigne = ligneCommandeAchatRepository.save(ligne);
            
            // Mettre à jour le montant total de la commande associée
            if (existingLigne.getCommande() != null) {
                updateMontantTotal(existingLigne.getCommande());
            }
            
            return new ResponseEntity<>(updatedLigne, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer une ligne
    @DeleteMapping("/lignes/{ligneId}")
    public ResponseEntity<HttpStatus> deleteLigne(@PathVariable("ligneId") Long ligneId) {
        try {
            LigneCommandeAchat ligne = ligneCommandeAchatRepository.findById(ligneId).orElse(null);
            if (ligne == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            CommandeAchat commande = ligne.getCommande();
            ligneCommandeAchatRepository.deleteById(ligneId);
            
            // Mettre à jour le montant total de la commande
            if (commande != null) {
                updateMontantTotal(commande);
            }
            
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Supprimer toutes les lignes d'une commande
    @DeleteMapping("/{commandeId}/lignes")
    public ResponseEntity<HttpStatus> deleteAllLignesByCommande(@PathVariable("commandeId") Long commandeId) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(commandeId);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            List<LigneCommandeAchat> lignes = ligneCommandeAchatRepository.findAll()
                    .stream()
                    .filter(l -> l.getCommande() != null && l.getCommande().getId().equals(commandeId))
                    .toList();
            
            for (LigneCommandeAchat ligne : lignes) {
                ligneCommandeAchatRepository.delete(ligne);
            }
            
            // Mettre à jour le montant total de la commande (à 0)
            commande.setMontant(0.0);
            commandeAchatService.updateCommandeAchat(commande);
            
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Méthode utilitaire pour mettre à jour le montant total d'une commande
    private void updateMontantTotal(CommandeAchat commande) {
        List<LigneCommandeAchat> lignes = ligneCommandeAchatRepository.findAll()
                .stream()
                .filter(l -> l.getCommande() != null && l.getCommande().getId().equals(commande.getId()))
                .toList();
        
        Double montantTotal = lignes.stream()
                .mapToDouble(l -> l.getQuantite() * l.getPrixUnitaire())
                .sum();
        
        commande.setMontant(montantTotal);
        commandeAchatService.updateCommandeAchat(commande);
    }

    // Obtenir le montant total d'une commande
    @GetMapping("/{id}/montant-total")
    public ResponseEntity<Double> getMontantTotalCommande(@PathVariable("id") Long id) {
        try {
            CommandeAchat commande = commandeAchatService.getCommandeAchat(id);
            if (commande == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            
            List<LigneCommandeAchat> lignes = ligneCommandeAchatRepository.findAll()
                    .stream()
                    .filter(l -> l.getCommande() != null && l.getCommande().getId().equals(id))
                    .toList();
            
            Double montantTotal = lignes.stream()
                    .mapToDouble(l -> l.getQuantite() * l.getPrixUnitaire())
                    .sum();
            
            return new ResponseEntity<>(montantTotal, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}