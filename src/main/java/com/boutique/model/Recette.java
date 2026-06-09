package com.boutique.model;

public class Recette {
    private String referenceProduit;
    private int quantite;
    private double montantTotal;
    private String message;

    public Recette(String referenceProduit, int quantite, double montantTotal, String message) {
        this.referenceProduit = referenceProduit;
        this.quantite = quantite;
        this.montantTotal = montantTotal;
        this.message = message;
    }

    public String getReferenceProduit() { return referenceProduit; }
    public int getQuantite() { return quantite; }
    public double getMontantTotal() { return montantTotal; }
    public String getMessage() { return message; }
}