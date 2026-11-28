package com.entreprise.service;

import com.entreprise.model.Commande;
import com.entreprise.notification.NotificationService;
import com.entreprise.repository.CommandeRepository;

import java.util.Objects;

/**
 * Orchestre la confirmation d'une commande. Dépend uniquement d'abstractions (DIP).
 * La notification n'est envoyée QU'APRÈS un enregistrement réussi (R7).
 */
public class GestionCommandeService {
    private final CommandeRepository repository;
    private final NotificationService notification;

    public GestionCommandeService(CommandeRepository repository, NotificationService notification) {
        this.repository = Objects.requireNonNull(repository, "repository");
        this.notification = Objects.requireNonNull(notification, "notification");
    }

    public void confirmer(Commande commande) {
        Objects.requireNonNull(commande, "commande");
        repository.enregistrer(commande);   // si exception : aucune notification
        notification.envoyer("Commande n°" + commande.getId() + " confirmée");
    }
}
