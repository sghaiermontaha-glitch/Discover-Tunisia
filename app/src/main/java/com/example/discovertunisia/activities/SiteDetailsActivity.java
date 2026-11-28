package com.example.discovertunisia.activities;

import android.content.SharedPreferences;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.discovertunisia.R;

import java.util.HashSet;
import java.util.Set;

public class SiteDetailsActivity extends AppCompatActivity {

    private ImageView imgDetail;
    private TextView txtDetailNom;
    private TextView txtDetailGouvernorat;
    private TextView txtDetailCategorie;
    private TextView txtDetailDescription;

    private Button btnDetailFavorite;
    private Button btnOpenMap;

    private SharedPreferences preferences;

    private String siteId;
    private double latitude;
    private double longitude;
    private Button btnAddItinerary;
    private static final String FAVORITES_KEY = "favorite_sites";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_details);


        imgDetail = findViewById(R.id.imgDetail);
        txtDetailNom = findViewById(R.id.txtDetailNom);
        txtDetailGouvernorat = findViewById(R.id.txtDetailGouvernorat);
        txtDetailCategorie = findViewById(R.id.txtDetailCategorie);
        txtDetailDescription = findViewById(R.id.txtDetailDescription);

        btnDetailFavorite = findViewById(R.id.btnDetailFavorite);
        btnOpenMap = findViewById(R.id.btnOpenMap);
        btnAddItinerary = findViewById(R.id.btnAddItinerary);
        Intent intent = getIntent();

        siteId = intent.getStringExtra("siteId");

        String nom = intent.getStringExtra("nom");
        String gouvernorat = intent.getStringExtra("gouvernorat");
        String categorie = intent.getStringExtra("categorie");
        String description = intent.getStringExtra("description");

        int imageResId = intent.getIntExtra("imageResId", 0);

        latitude = intent.getDoubleExtra("latitude", 0);
        longitude = intent.getDoubleExtra("longitude", 0);

        txtDetailNom.setText(nom);
        txtDetailGouvernorat.setText("📍 " + gouvernorat);
        txtDetailCategorie.setText("✦ " + categorie);
        txtDetailDescription.setText(description);

        if (imageResId != 0) {
            imgDetail.setImageResource(imageResId);
        }

        // Préférences des favoris
        preferences = getSharedPreferences(
                "DiscoverTunisiaPrefs",
                MODE_PRIVATE
        );

        updateFavoriteButton();

        // Bouton favoris
        btnDetailFavorite.setOnClickListener(v -> toggleFavorite());

        // Bouton Google Maps
        btnOpenMap.setOnClickListener(v -> openMap());
        btnAddItinerary.setOnClickListener(v -> addToItinerary());
    }

    private void updateFavoriteButton() {

        Set<String> favorites = preferences.getStringSet(
                FAVORITES_KEY,
                new HashSet<>()
        );

        if (favorites.contains(siteId)) {
            btnDetailFavorite.setText("Ajouté aux favoris ❤️");
            btnDetailFavorite.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            getResources().getColor(R.color.accent)
                    )
            );
        } else {
            btnDetailFavorite.setText("Ajouter aux favoris ♡");
            btnDetailFavorite.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            getResources().getColor(R.color.primary)
                    )
            );
        }
    }

    private void toggleFavorite() {

        Set<String> favorites = new HashSet<>(
                preferences.getStringSet(
                        FAVORITES_KEY,
                        new HashSet<>()
                )
        );

        if (favorites.contains(siteId)) {
            favorites.remove(siteId);
            Toast.makeText(this, "Supprimé des favoris", Toast.LENGTH_SHORT).show();
        } else {
            favorites.add(siteId);
            Toast.makeText(this, "Ajouté aux favoris ❤️", Toast.LENGTH_SHORT).show();
        }

        preferences.edit()
                .putStringSet(FAVORITES_KEY, favorites)
                .apply();

        updateFavoriteButton();
    }


    private void openMap() {

        if (latitude == 0 || longitude == 0) {
            Toast.makeText(
                    this,
                    "Coordonnées du lieu indisponibles",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        String mapUrl = "https://www.google.com/maps/search/?api=1&query="
                + latitude + "," + longitude;

        Intent mapIntent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(mapUrl)
        );

        try {
            startActivity(mapIntent);
        } catch (Exception e) {
            Toast.makeText(
                    this,
                    "Impossible d'ouvrir Google Maps",
                    Toast.LENGTH_LONG
            ).show();
        }
    }
    private void addToItinerary() {

        Set<String> itinerary = new HashSet<>(
                preferences.getStringSet(
                        "itinerary_sites",
                        new HashSet<>()
                )
        );

        if (itinerary.contains(siteId)) {

            Toast.makeText(
                    this,
                    "Ce lieu existe déjà dans votre itinéraire",
                    Toast.LENGTH_SHORT
            ).show();

        } else {

            itinerary.add(siteId);

            preferences.edit()
                    .putStringSet("itinerary_sites", itinerary)
                    .apply();

            Toast.makeText(
                    this,
                    "Lieu ajouté à votre itinéraire ❤️",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
