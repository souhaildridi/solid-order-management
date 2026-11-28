package com.entreprise.model;

import java.math.BigDecimal;

/** Capacité : un article est livré physiquement et génère des frais de livraison. */
public interface Livrable {
    BigDecimal calculerFraisLivraison();
}
