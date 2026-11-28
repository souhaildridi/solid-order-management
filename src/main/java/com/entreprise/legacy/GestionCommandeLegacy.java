package com.entreprise.legacy;

/**
 * Code initial (AVANT refactorisation), conservé uniquement pour l'audit SOLID.
 * Violations : SRP (calcul + remise + persistance + notification),
 * OCP (if/else à modifier pour chaque nouveau type de client),
 * DIP (dépendance directe à System.out), usage de double pour l'argent.
 *
 * @deprecated remplacé par {@code GestionCommandeService} et {@code CalculateurCommande}.
 */
@Deprecated
public class GestionCommandeLegacy {
    public double traiterCommande(double prix, int quantite, String typeClient) {
        double total = prix * quantite;
        if (typeClient.equals("VIP")) total *= 0.90;
        else if (typeClient.equals("PREMIUM")) total *= 0.80;
        System.out.println("Enregistrement : " + total);
        System.out.println("Email : commande confirmée");
        return total;
    }
}
