package com.entreprise.model;

import java.math.BigDecimal;

/** Produit physique : vendable, livrable et expédiable. */
public class ProduitPhysique extends Produit implements Vendable, Livrable, Expediable {
    private final BigDecimal fraisLivraison;

    public ProduitPhysique(String nom, BigDecimal prix, BigDecimal fraisLivraison) {
        super(nom, prix);
        if (fraisLivraison == null || fraisLivraison.signum() < 0) {
            throw new IllegalArgumentException("Les frais de livraison ne peuvent pas être négatifs");
        }
        this.fraisLivraison = fraisLivraison;
    }

    @Override
    public BigDecimal calculerFraisLivraison() { return fraisLivraison; }

    @Override
    public void vendre() { System.out.println("Vente du produit physique : " + getNom()); }

    @Override
    public void expedier() { System.out.println("Expédition du produit physique : " + getNom()); }
}
