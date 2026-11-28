
package com.example.discovertunisia.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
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

public class ItineraryActivity extends AppCompatActivity {

    private ListView listItinerary;
    private TextView txtItineraryCount;
    private TextView txtEmptyItinerary;

    private SharedPreferences preferences;

    private ArrayList<Site> itinerarySites;
    private SiteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary);

        listItinerary = findViewById(R.id.listItinerary);
        txtItineraryCount = findViewById(R.id.txtItineraryCount);
        txtEmptyItinerary = findViewById(R.id.txtEmptyItinerary);

        preferences = getSharedPreferences(
                "DiscoverTunisiaPrefs",
                MODE_PRIVATE
        );

        itinerarySites = new ArrayList<>();

        loadItinerary();
    }

    private void loadItinerary() {

        Set<String> savedIds = preferences.getStringSet(
                "itinerary_sites",
                new HashSet<>()
        );

        itinerarySites.clear();

        ArrayList<Site> allSites = SiteRepository.getSites();

        for (Site site : allSites) {

            if (savedIds.contains(site.getId())) {
                itinerarySites.add(site);
            }
        }

        txtItineraryCount.setText(
                "Mes lieux sélectionnés (" + itinerarySites.size() + ")"
        );

        if (itinerarySites.isEmpty()) {

            txtEmptyItinerary.setVisibility(View.VISIBLE);
            listItinerary.setVisibility(View.GONE);

        } else {

            txtEmptyItinerary.setVisibility(View.GONE);
            listItinerary.setVisibility(View.VISIBLE);

            adapter = new SiteAdapter(
                    this,
                    itinerarySites
            );

            listItinerary.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (preferences != null) {
            loadItinerary();
        }
    }
}
