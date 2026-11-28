package com.entreprise.model;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Produit numérique : vendable, téléchargeable, licenciable.
 * N'implémente PAS {@link Livrable} : aucune livraison physique (R8).
 */
public class ProduitNumerique extends Produit implements Vendable, Telechargeable, Licenciable {

    public ProduitNumerique(String nom, BigDecimal prix) {
        super(nom, prix);
    }

    @Override
    public void vendre() { System.out.println("Vente du produit numérique : " + getNom()); }

    @Override
    public void telecharger() { System.out.println("Téléchargement de : " + getNom()); }

    @Override
    public String genererLicence() { return UUID.randomUUID().toString(); }
}
