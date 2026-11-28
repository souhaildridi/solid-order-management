package com.entreprise.repository;

/** Échec de la persistance d'une commande. */
public class PersistanceException extends RuntimeException {
    public PersistanceException(String message) { super(message); }

    public PersistanceException(String message, Throwable cause) { super(message, cause); }
}
