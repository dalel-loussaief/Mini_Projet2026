package com.project.demo.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.demo.entity.OffreComparaisonDTO;
import com.project.demo.service.CommandeService;
import com.project.demo.service.EvaluationService;

@RestController
@RequestMapping("/api/evaluation")
public class EvaluationController {
    
    @Autowired
    private EvaluationService evaluationService;  
    
    @Autowired
    private CommandeService commandeService;
    
    @GetMapping("/efficacite/{fournisseurId}")
    public ResponseEntity<Double> getEfficacite(@PathVariable Long fournisseurId) {
        return ResponseEntity.ok(evaluationService.calculerEfficacite(fournisseurId));
    }
    
    @GetMapping("/comparaison/montants")
    public List<OffreComparaisonDTO> comparerMontants() {
        return evaluationService.comparerFournisseursParMontant();
    }
}