package com.entreprise.model;

import java.math.BigDecimal;

/** Une ligne de commande : un produit et une quantité strictement positive (R2). */
public class LigneCommande {
    private final Produit produit;
    private final int quantite;

    public LigneCommande(Produit produit, int quantite) {
        if (produit == null) {
            throw new IllegalArgumentException("Le produit est obligatoire");
        }
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être strictement positive");
        }
        this.produit = produit;
        this.quantite = quantite;
    }

    public Produit getProduit() { return produit; }

    public int getQuantite() { return quantite; }

    public BigDecimal getSousTotal() {
        return produit.getPrix().multiply(BigDecimal.valueOf(quantite));
    }
}
