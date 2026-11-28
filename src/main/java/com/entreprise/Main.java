package com.entreprise;

import com.entreprise.discount.RemisePremium;
import com.entreprise.discount.RemisePromotionnelle;
import com.entreprise.discount.RemiseVIP;
import com.entreprise.model.*;
import com.entreprise.notification.EmailNotification;
import com.entreprise.notification.NotificationService;
import com.entreprise.notification.SmsNotification;
import com.entreprise.repository.MemoireCommandeRepository;
import com.entreprise.service.CalculateurCommande;
import com.entreprise.service.GestionCommandeService;

import java.math.BigDecimal;
import java.util.List;

/** Racine de composition : c'est ici (et seulement ici) que les implémentations concrètes sont choisies. */
public class Main {
    public static void main(String[] args) {
        MemoireCommandeRepository repository = new MemoireCommandeRepository();

        Produit livre = new ProduitPhysique("Livre", new BigDecimal("100.00"), new BigDecimal("7.00"));
        Produit ebook = new ProduitNumerique("E-book", new BigDecimal("50.00"));
        Commande commande = new Commande(List.of(new LigneCommande(livre, 1), new LigneCommande(ebook, 2)));

        System.out.println("=== Totaux selon la stratégie (sous-total = 200 DT + 7 DT de livraison) ===");
        System.out.println("VIP            : " + new CalculateurCommande(new RemiseVIP()).calculerTotal(commande) + " DT");
        System.out.println("Premium        : " + new CalculateurCommande(new RemisePremium()).calculerTotal(commande) + " DT");
        System.out.println("Promotionnelle : " + new CalculateurCommande(new RemisePromotionnelle()).calculerTotal(commande) + " DT");

        // Notification par e-mail
        NotificationService email = new EmailNotification();
        new GestionCommandeService(repository, email).confirmer(commande);

        // Remplacement par SMS : GestionCommandeService n'est pas modifié
        Commande commande2 = new Commande(List.of(new LigneCommande(ebook, 1)));
        NotificationService sms = new SmsNotification();
        new GestionCommandeService(repository, sms).confirmer(commande2);
    }
}
