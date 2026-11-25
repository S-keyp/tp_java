package com.example.tp3.exceptions;

public class VilleInsertionException extends Exception {
    public VilleInsertionException() {
        super("Les villes créées doivent avoir au moin 10 habs et 2 lettres");
    }
}
