package com.project.demo.entity;


public class LigneCommandeAchatDTO {
    private Long id;
    private String produit;
    private Integer quantite;
    private Double prixUnitaire;
    private Long commandeId;  // Ajoutez ce champ
    
    // Constructeurs
    public LigneCommandeAchatDTO() {}
    
    public LigneCommandeAchatDTO(Long id, String produit, Integer quantite, Double prixUnitaire, Long commandeId) {
        this.id = id;
        this.produit = produit;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
        this.commandeId = commandeId;
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getProduit() { return produit; }
    public void setProduit(String produit) { this.produit = produit; }
    
    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }
    
    public Double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(Double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
    
    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }
}