package com.entreprise.service;

import com.entreprise.discount.*;
import com.entreprise.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculateurCommandeTest {

    private static Commande commandeNumerique200() {
        return new Commande(List.of(new LigneCommande(
                new ProduitNumerique("Cours", new BigDecimal("100.00")), 2)));
    }

    private static void assertMontant(String attendu, BigDecimal reel) {
        assertEquals(0, new BigDecimal(attendu).compareTo(reel), "Attendu " + attendu + " mais " + reel);
    }

    @Test
    void sousTotalEstPrixFoisQuantite() {
        assertMontant("200.00", new CalculateurCommande(new RemiseStandard()).calculerSousTotal(commandeNumerique200()));
    }

    @Test
    void totalStandard() {
        assertMontant("200.00", new CalculateurCommande(new RemiseStandard()).calculerTotal(commandeNumerique200()));
    }

    @Test
    void totalVIP() {
        assertMontant("180.00", new CalculateurCommande(new RemiseVIP()).calculerTotal(commandeNumerique200()));
    }

    @Test
    void totalPremium() {
        assertMontant("160.00", new CalculateurCommande(new RemisePremium()).calculerTotal(commandeNumerique200()));
    }

    @Test
    void totalPromotionnelle() {
        assertMontant("170.00", new CalculateurCommande(new RemisePromotionnelle()).calculerTotal(commandeNumerique200()));
    }

    @Test
    void produitNumeriqueSansFraisDeLivraison() {
        assertMontant("0", new CalculateurCommande(new RemiseStandard()).calculerFraisLivraison(commandeNumerique200()));
    }

    @Test
    void produitPhysiqueAjouteFraisDeLivraison() {
        Commande c = new Commande(List.of(new LigneCommande(
                new ProduitPhysique("Livre", new BigDecimal("100.00"), new BigDecimal("7.00")), 2)));
        assertMontant("207.00", new CalculateurCommande(new RemiseStandard()).calculerTotal(c));
    }

    @Test
    void nouvelleStrategieSansModifierLeCalculateur() {
        StrategieRemise blackFriday = montant -> montant.multiply(new BigDecimal("0.50"));
        assertMontant("100.00", new CalculateurCommande(blackFriday).calculerTotal(commandeNumerique200()));
    }
}
