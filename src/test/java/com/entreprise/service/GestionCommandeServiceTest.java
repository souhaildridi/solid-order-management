package com.entreprise.service;

import com.entreprise.model.*;
import com.entreprise.notification.NotificationService;
import com.entreprise.repository.CommandeRepository;
import com.entreprise.repository.MemoireCommandeRepository;
import com.entreprise.repository.PersistanceException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GestionCommandeServiceTest {

    /** Implémentation de test (spy) : mémorise les messages envoyés. */
    static class NotificationSpy implements NotificationService {
        final List<String> messages = new ArrayList<>();
        @Override public void envoyer(String message) { messages.add(message); }
    }

    private static Commande uneCommande() {
        return new Commande(List.of(new LigneCommande(
                new ProduitNumerique("Cours", new BigDecimal("10.00")), 1)));
    }

    @Test
    void commandeEstEnregistreeAvecIdentifiant() {
        MemoireCommandeRepository repo = new MemoireCommandeRepository();
        Commande commande = uneCommande();

        new GestionCommandeService(repo, new NotificationSpy()).confirmer(commande);

        assertNotNull(commande.getId());
        assertEquals(1, repo.taille());
        assertTrue(repo.trouverParId(commande.getId()).isPresent());
    }

    @Test
    void notificationEnvoyeeApresEnregistrementReussi() {
        MemoireCommandeRepository repo = new MemoireCommandeRepository();
        NotificationSpy spy = new NotificationSpy();
        Commande commande = uneCommande();

        new GestionCommandeService(repo, spy).confirmer(commande);

        assertEquals(1, spy.messages.size());
        assertTrue(spy.messages.get(0).contains("confirmée"));
        assertTrue(spy.messages.get(0).contains(String.valueOf(commande.getId())));
    }

    @Test
    void echecPersistanceAucuneConfirmationDeSucces() {
        CommandeRepository repoEnPanne = commande -> { throw new PersistanceException("Base indisponible"); };
        NotificationSpy spy = new NotificationSpy();
        GestionCommandeService service = new GestionCommandeService(repoEnPanne, spy);

        assertThrows(PersistanceException.class, () -> service.confirmer(uneCommande()));
        assertTrue(spy.messages.isEmpty(), "Aucune notification ne doit être envoyée");
    }

    @Test
    void dependancesNullesRejetees() {
        assertThrows(NullPointerException.class, () -> new GestionCommandeService(null, new NotificationSpy()));
        assertThrows(NullPointerException.class, () -> new GestionCommandeService(new MemoireCommandeRepository(), null));
    }
}
