package com.example.discovertunisia.activities;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.discovertunisia.R;
import com.example.discovertunisia.adapters.SiteAdapter;
import com.example.discovertunisia.models.Site;
import com.example.discovertunisia.utils.SiteRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class FavoritesActivity extends AppCompatActivity {

    private ListView listFavorites;
    private TextView txtEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        listFavorites = findViewById(R.id.listFavorites);

        loadFavorites();
    }

    private void loadFavorites() {

        Set<String> favoriteIds = getSharedPreferences(
                "DiscoverTunisiaPrefs", MODE_PRIVATE
        ).getStringSet("favorite_sites", new HashSet<>());

        ArrayList<Site> allSites = SiteRepository.getSites();
        ArrayList<Site> favoriteSites = new ArrayList<>();

        for (Site site : allSites) {
            if (favoriteIds.contains(site.getId())) {
                favoriteSites.add(site);
            }
        }

        SiteAdapter adapter = new SiteAdapter(
                this,
                favoriteSites
        );

        listFavorites.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (listFavorites != null) {
            loadFavorites();
        }
    }
}
