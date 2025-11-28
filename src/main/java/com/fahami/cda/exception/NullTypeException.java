package com.fahami.cda.exception;

public class NullTypeException extends Exception  {
    // Création de deux constructeurs (l'un est vide et l'autre plein avec message personnalisé)
    public NullTypeException(){
        super(); // hériter du constructeur de la classe parente
    }

    public NullTypeException(String message){
        super(message);
    }
}
