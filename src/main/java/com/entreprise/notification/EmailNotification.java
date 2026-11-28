package com.entreprise.notification;

/** Notification par e-mail (simulée). */
public class EmailNotification implements NotificationService {
    @Override
    public void envoyer(String message) { System.out.println("[EMAIL] " + message); }
}
