package com.project.demo.entity;


public class OffreComparaisonDTO {
    private Long fournisseurId;
    private String fournisseurNom;
    private Double prixMoyen;
    private Double delaiLivraisonMoyen;
    private Double noteFournisseur;
    private String qualiteService;
    private Double scoreGlobal;
    
    // Constructeur par défaut
    public OffreComparaisonDTO() {}
    
    // Constructeur avec tous les paramètres (utilise Double partout)
    public OffreComparaisonDTO(Long fournisseurId, String fournisseurNom, 
                               Double prixMoyen, Double delaiLivraisonMoyen, 
                               Double noteFournisseur, String qualiteService, 
                               Double scoreGlobal) {
        this.fournisseurId = fournisseurId;
        this.fournisseurNom = fournisseurNom;
        this.prixMoyen = prixMoyen;
        this.delaiLivraisonMoyen = delaiLivraisonMoyen;
        this.noteFournisseur = noteFournisseur;
        this.qualiteService = qualiteService;
        this.scoreGlobal = scoreGlobal;
    }
    
    // Getters et Setters (obligatoires)
    public Long getFournisseurId() {
        return fournisseurId;
    }
    
    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }
    
    public String getFournisseurNom() {
        return fournisseurNom;
    }
    
    public void setFournisseurNom(String fournisseurNom) {
        this.fournisseurNom = fournisseurNom;
    }
    
    public Double getPrixMoyen() {
        return prixMoyen;
    }
    
    public void setPrixMoyen(Double prixMoyen) {
        this.prixMoyen = prixMoyen;
    }
    
    public Double getDelaiLivraisonMoyen() {
        return delaiLivraisonMoyen;
    }
    
    public void setDelaiLivraisonMoyen(Double delaiLivraisonMoyen) {
        this.delaiLivraisonMoyen = delaiLivraisonMoyen;
    }
    
    public Double getNoteFournisseur() {
        return noteFournisseur;
    }
    
    public void setNoteFournisseur(Double noteFournisseur) {
        this.noteFournisseur = noteFournisseur;
    }
    
    public String getQualiteService() {
        return qualiteService;
    }
    
    public void setQualiteService(String qualiteService) {
        this.qualiteService = qualiteService;
    }
    
    public Double getScoreGlobal() {
        return scoreGlobal;
    }
    
    public void setScoreGlobal(Double scoreGlobal) {
        this.scoreGlobal = scoreGlobal;
    }
}