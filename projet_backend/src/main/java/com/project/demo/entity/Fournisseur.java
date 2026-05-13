package com.project.demo.entity;



import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Fournisseur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String contact;

    private Double qualiteService;

    private Double note;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public Double getQualiteService() {
		return qualiteService;
	}

	public void setQualiteService(Double qualiteService) {
		this.qualiteService = qualiteService;
	}

	public Double getNote() {
		return note;
	}

	public void setNote(Double note) {
		this.note = note;
	}

	public List<CommandeAchat> getCommandes() {
		return commandes;
	}

	public void setCommandes(List<CommandeAchat> commandes) {
		this.commandes = commandes;
	}

	public List<HistoriqueAchats> getHistoriques() {
		return historiques;
	}

	public void setHistoriques(List<HistoriqueAchats> historiques) {
		this.historiques = historiques;
	}

	// Un fournisseur peut avoir plusieurs commandes
    @OneToMany(mappedBy = "fournisseur", cascade = CascadeType.ALL)
    @JsonIgnore  
    private List<CommandeAchat> commandes;

    // Historique des achats
    @OneToMany(mappedBy = "fournisseur", cascade = CascadeType.ALL)
    @JsonIgnore  
    private List<HistoriqueAchats> historiques;
}
