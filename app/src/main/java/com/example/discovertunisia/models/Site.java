package com.example.discovertunisia.models;

public class Site {


    private String id;
    private String nom;
    private String description;
    private String gouvernorat;
    private String categorie;

    private int imageResId;


    private double latitude;
    private double longitude;


    public Site(String id, String nom, String description,
                String gouvernorat, String categorie,
                int imageResId, double latitude, double longitude) {

        this.id = id;
        this.nom = nom;
        this.description = description;
        this.gouvernorat = gouvernorat;
        this.categorie = categorie;
        this.imageResId = imageResId;
        this.latitude = latitude;
        this.longitude = longitude;
    }


    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public String getGouvernorat() {
        return gouvernorat;
    }

    public String getCategorie() {
        return categorie;
    }

    public int getImageResId() {
        return imageResId;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}