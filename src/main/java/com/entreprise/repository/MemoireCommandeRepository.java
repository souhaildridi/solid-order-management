package com.entreprise.repository;

import com.entreprise.model.Commande;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Implémentation en mémoire (aucun système réel requis pour les tests). */
public class MemoireCommandeRepository implements CommandeRepository {
    private final Map<Long, Commande> stockage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public void enregistrer(Commande commande) {
        if (commande == null) {
            throw new PersistanceException("Commande nulle");
        }
        long id = sequence.incrementAndGet();
        commande.attribuerIdentifiant(id);
        stockage.put(id, commande);
    }

    public Optional<Commande> trouverParId(long id) { return Optional.ofNullable(stockage.get(id)); }

    public int taille() { return stockage.size(); }
}
