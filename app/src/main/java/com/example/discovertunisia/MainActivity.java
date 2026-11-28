package com.example.discovertunisia;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.discovertunisia.adapters.SiteAdapter;
import com.example.discovertunisia.models.Site;
import com.example.discovertunisia.utils.SiteRepository;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listSites;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Récupération de la liste
        listSites = findViewById(R.id.listSites);

        // Récupération des sites touristiques
        ArrayList<Site> sites = SiteRepository.getSites();

        // Création de l'adapter
        SiteAdapter adapter = new SiteAdapter(this, sites);

        // Affichage des sites
        listSites.setAdapter(adapter);
    }
}