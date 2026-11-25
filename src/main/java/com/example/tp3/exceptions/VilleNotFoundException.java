package com.example.tp3.exceptions;

public class VilleNotFoundException extends Exception {
    public VilleNotFoundException(int id) {
        super("Aucune ville avec l'id: " + id + " n'a été trouvé");
    }
}
