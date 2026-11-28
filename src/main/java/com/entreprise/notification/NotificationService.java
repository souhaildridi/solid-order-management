package com.entreprise.notification;

/** Abstraction de la notification client (DIP). */
public interface NotificationService {
    void envoyer(String message);
}
