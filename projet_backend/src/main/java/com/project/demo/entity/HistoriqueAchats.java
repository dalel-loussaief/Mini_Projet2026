package com.project.demo.entity;



import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class HistoriqueAchats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String produit;

    private Integer quantite;

    private Integer delaiLivraison; // en jours

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProduit() {
		return produit;
	}

	public void setProduit(String produit) {
		this.produit = produit;
	}

	public Integer getQuantite() {
		return quantite;
	}

	public void setQuantite(Integer quantite) {
		this.quantite = quantite;
	}

	public Integer getDelaiLivraison() {
		return delaiLivraison;
	}

	public void setDelaiLivraison(Integer delaiLivraison) {
		this.delaiLivraison = delaiLivraison;
	}

	public Fournisseur getFournisseur() {
		return fournisseur;
	}

	public void setFournisseur(Fournisseur fournisseur) {
		this.fournisseur = fournisseur;
	}

	// Relation avec Fournisseur
    @ManyToOne
    @JoinColumn(name = "fournisseur_id")
  
    private Fournisseur fournisseur;
}
