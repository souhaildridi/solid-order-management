package com.entreprise.notification;

/** Notification par SMS (simulée). */
public class SmsNotification implements NotificationService {
    @Override
    public void envoyer(String message) { System.out.println("[SMS] " + message); }
}
