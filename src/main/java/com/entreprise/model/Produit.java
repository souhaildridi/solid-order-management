package com.entreprise.model;

import java.math.BigDecimal;

/**
 * Contrat de base d'un produit : un nom et un prix unitaire strictement positif (R1).
 * Ne promet PLUS de frais de livraison (correction LSP) : cette capacité
 * est portée par l'interface {@link Livrable}.
 */
public abstract class Produit {
    private final String nom;
    private final BigDecimal prix;

    protected Produit(String nom, BigDecimal prix) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire");
        }
        if (prix == null || prix.signum() <= 0) {
            throw new IllegalArgumentException("Le prix unitaire doit être strictement positif");
        }
        this.nom = nom;
        this.prix = prix;
    }

    public String getNom() { return nom; }

    public BigDecimal getPrix() { return prix; }
}
