package com.boutique.model;

public class Commande {
    private String emailClient;
    private String referencesProduit;
    private int quantite;
    private TypeClient typeClient;

    public Commande(String emailClient, String referencesProduit, int quantite, TypeClient typeClient) {
        this.emailClient = emailClient;
        this.referencesProduit = referencesProduit;
        this.quantite = quantite;
        this.typeClient = typeClient;
    }

    public String getEmailClient() { return emailClient; }
    public String getReferencesProduit() { return referencesProduit; }
    public int getQuantite() { return quantite; }
    public TypeClient getTypeClient() { return typeClient; }
}