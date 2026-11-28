package com.entreprise.repository;

import com.entreprise.model.Commande;

/** Abstraction de la persistance (DIP). Doit attribuer un identifiant à la commande (R6). */
public interface CommandeRepository {
    /** @throws PersistanceException si l'enregistrement échoue. */
    void enregistrer(Commande commande);
}
