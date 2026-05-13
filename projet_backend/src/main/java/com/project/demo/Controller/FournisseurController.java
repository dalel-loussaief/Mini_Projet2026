package com.project.demo.Controller;




import com.project.demo.entity.Fournisseur;
import com.project.demo.service.FournisseurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fournisseurs")
@CrossOrigin(origins = "http://localhost:4200")
public class FournisseurController {

    @Autowired
    private FournisseurService fournisseurService;

    @PostMapping
    public ResponseEntity<Fournisseur> createFournisseur(@RequestBody Fournisseur fournisseur) {
        try {
            Fournisseur savedFournisseur = fournisseurService.saveFournisseur(fournisseur);
            return new ResponseEntity<>(savedFournisseur, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<Fournisseur>> getAllFournisseurs() {
        try {
            List<Fournisseur> fournisseurs = fournisseurService.getAllFournisseur();
            if (fournisseurs.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(fournisseurs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fournisseur> getFournisseurById(@PathVariable("id") Long id) {
        try {
            Fournisseur fournisseur = fournisseurService.getFournisseur(id);
            if (fournisseur != null) {
                return new ResponseEntity<>(fournisseur, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fournisseur> updateFournisseur(
            @PathVariable("id") Long id,
            @RequestBody Fournisseur fournisseur) {

        try {
            Fournisseur existingFournisseur = fournisseurService.getFournisseur(id);

            if (existingFournisseur != null) {

                // ✅ IMPORTANT : garder le même ID
                existingFournisseur.setNom(fournisseur.getNom());
                existingFournisseur.setContact(fournisseur.getContact());
                existingFournisseur.setQualiteService(fournisseur.getQualiteService());
                existingFournisseur.setNote(fournisseur.getNote());
                existingFournisseur.setCommandes(fournisseur.getCommandes());
                existingFournisseur.setHistoriques(fournisseur.getHistoriques());

                Fournisseur updatedFournisseur =
                        fournisseurService.updateFournisseur(existingFournisseur);

                return new ResponseEntity<>(updatedFournisseur, HttpStatus.OK);

            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteFournisseur(@PathVariable("id") Long id) {
        try {
            Fournisseur existingFournisseur = fournisseurService.getFournisseur(id);
            if (existingFournisseur != null) {
                fournisseurService.deleteFournisseurById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping
    public ResponseEntity<HttpStatus> deleteAllFournisseurs() {
        try {
            List<Fournisseur> fournisseurs = fournisseurService.getAllFournisseur();
            for (Fournisseur fournisseur : fournisseurs) {
                fournisseurService.deleteFournisseur(fournisseur);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Fournisseur>> searchFournisseursByNom(@RequestParam("nom") String nom) {
        try {
            List<Fournisseur> fournisseurs = fournisseurService.getAllFournisseur()
                    .stream()
                    .filter(f -> f.getNom().toLowerCase().contains(nom.toLowerCase()))
                    .toList();
            
            if (fournisseurs.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(fournisseurs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PatchMapping("/{id}/note")
    public ResponseEntity<Fournisseur> updateFournisseurNote(@PathVariable("id") Long id, @RequestParam("note") Double note) {
        try {
            Fournisseur fournisseur = fournisseurService.getFournisseur(id);
            if (fournisseur != null) {
                fournisseur.setNote(note);
                Fournisseur updatedFournisseur = fournisseurService.updateFournisseur(fournisseur);
                return new ResponseEntity<>(updatedFournisseur, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}