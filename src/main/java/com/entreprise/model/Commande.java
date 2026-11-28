package com.entreprise.model;

import java.util.List;

/** Commande : liste non vide de lignes ; l'identifiant est attribué à l'enregistrement (R6). */
public class Commande {
    private final List<LigneCommande> lignes;
    private Long id;

    public Commande(List<LigneCommande> lignes) {
        if (lignes == null || lignes.isEmpty()) {
            throw new IllegalArgumentException("Une commande doit contenir au moins une ligne");
        }
        this.lignes = List.copyOf(lignes);
    }

    public List<LigneCommande> getLignes() { return lignes; }

    public Long getId() { return id; }

    public boolean estEnregistree() { return id != null; }

    /** Attribue l'identifiant (une seule fois). */
    public void attribuerIdentifiant(long id) {
        if (this.id != null) {
            throw new IllegalStateException("La commande possède déjà l'identifiant " + this.id);
        }
        this.id = id;
    }
}
