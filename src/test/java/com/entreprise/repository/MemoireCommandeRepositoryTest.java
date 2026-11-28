package com.entreprise.repository;

import com.entreprise.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MemoireCommandeRepositoryTest {

    private static Commande uneCommande() {
        return new Commande(List.of(new LigneCommande(
                new ProduitNumerique("Cours", new BigDecimal("10.00")), 1)));
    }

    @Test
    void identifiantsSontUniquesEtCroissants() {
        MemoireCommandeRepository repo = new MemoireCommandeRepository();
        Commande a = uneCommande();
        Commande b = uneCommande();
        repo.enregistrer(a);
        repo.enregistrer(b);
        assertEquals(1L, a.getId());
        assertEquals(2L, b.getId());
        assertEquals(2, repo.taille());
    }

    @Test
    void commandeNulleRejetee() {
        assertThrows(PersistanceException.class, () -> new MemoireCommandeRepository().enregistrer(null));
    }
}
