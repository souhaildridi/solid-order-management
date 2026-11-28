package com.entreprise.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidationTest {

    @Test
    void prixPositifEstAccepte() {
        assertDoesNotThrow(() -> new ProduitNumerique("Cours", new BigDecimal("10.00")));
    }

    @Test
    void prixNegatifEstRejete() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProduitNumerique("Cours", new BigDecimal("-1")));
    }

    @Test
    void prixZeroEstRejete() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProduitNumerique("Cours", BigDecimal.ZERO));
    }

    @Test
    void quantiteZeroEstRejetee() {
        Produit p = new ProduitNumerique("Cours", new BigDecimal("10"));
        assertThrows(IllegalArgumentException.class, () -> new LigneCommande(p, 0));
    }

    @Test
    void commandeVideEstRejetee() {
        assertThrows(IllegalArgumentException.class, () -> new Commande(List.of()));
    }

    @Test
    void produitNumeriqueNEstPasLivrable() {
        Produit numerique = new ProduitNumerique("Cours", new BigDecimal("10"));
        assertFalse(numerique instanceof Livrable);
    }

    @Test
    void produitPhysiqueEstLivrable() {
        Produit physique = new ProduitPhysique("Livre", new BigDecimal("10"), new BigDecimal("5"));
        assertTrue(physique instanceof Livrable);
        assertFalse(physique instanceof Telechargeable);
    }

    @Test
    void identifiantNeSAttribueQuUneFois() {
        Commande c = new Commande(List.of(new LigneCommande(
                new ProduitNumerique("Cours", new BigDecimal("10")), 1)));
        c.attribuerIdentifiant(1);
        assertThrows(IllegalStateException.class, () -> c.attribuerIdentifiant(2));
    }
}
