package com.entreprise.service;

import com.entreprise.discount.StrategieRemise;
import com.entreprise.model.Commande;
import com.entreprise.model.LigneCommande;
import com.entreprise.model.Livrable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Responsabilité unique : calculer les montants d'une commande.
 * Ouvert à l'extension (nouvelle StrategieRemise), fermé à la modification (OCP).
 * Ne connaît ni la persistance ni les notifications (SRP).
 */
public class CalculateurCommande {
    private final StrategieRemise strategieRemise;

    public CalculateurCommande(StrategieRemise strategieRemise) {
        this.strategieRemise = Objects.requireNonNull(strategieRemise, "strategieRemise");
    }

    public BigDecimal calculerSousTotal(Commande commande) {
        return commande.getLignes().stream()
                .map(LigneCommande::getSousTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calculerMontantRemise(Commande commande) {
        BigDecimal sousTotal = calculerSousTotal(commande);
        return sousTotal.subtract(strategieRemise.appliquer(sousTotal));
    }

    /** Frais dus uniquement par les produits {@link Livrable} (R8). */
    public BigDecimal calculerFraisLivraison(Commande commande) {
        BigDecimal frais = BigDecimal.ZERO;
        for (LigneCommande ligne : commande.getLignes()) {
            if (ligne.getProduit() instanceof Livrable livrable) {
                frais = frais.add(livrable.calculerFraisLivraison());
            }
        }
        return frais;
    }

    /** Total = sous-total remisé + frais de livraison. */
    public BigDecimal calculerTotal(Commande commande) {
        BigDecimal remise = strategieRemise.appliquer(calculerSousTotal(commande));
        return remise.add(calculerFraisLivraison(commande)).setScale(2, RoundingMode.HALF_UP);
    }
}
