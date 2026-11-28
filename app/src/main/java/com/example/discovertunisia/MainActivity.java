package com.example.discovertunisia;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.discovertunisia.activities.FavoritesActivity;
import com.example.discovertunisia.activities.ItineraryActivity;
import com.example.discovertunisia.adapters.SiteAdapter;
import com.example.discovertunisia.models.Site;
import com.example.discovertunisia.utils.SiteRepository;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ListView listSites;
    private EditText edtSearch;

    private Button btnOpenFavorites;
    private Button btnOpenItinerary;

    private TextView catAll;
    private TextView catHistory;
    private TextView catNature;
    private TextView catVillage;

    private ArrayList<Site> allSites;
    private ArrayList<Site> displayedSites;

    private SiteAdapter adapter;

    private String selectedCategory = "Tous";
    private String searchText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des composants
        listSites = findViewById(R.id.listSites);
        edtSearch = findViewById(R.id.edtSearch);

        btnOpenFavorites = findViewById(R.id.btnOpenFavorites);
        btnOpenItinerary = findViewById(R.id.btnOpenItinerary);

        catAll = findViewById(R.id.catAll);
        catHistory = findViewById(R.id.catHistory);
        catNature = findViewById(R.id.catNature);
        catVillage = findViewById(R.id.catVillage);

        // Ouvrir les favoris
        btnOpenFavorites.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    FavoritesActivity.class
            );

            startActivity(intent);
        });

        // Ouvrir mon itinéraire
        btnOpenItinerary.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    ItineraryActivity.class
            );

            startActivity(intent);
        });

        // Charger les lieux touristiques
        allSites = SiteRepository.getSites();
        displayedSites = new ArrayList<>(allSites);

        adapter = new SiteAdapter(this, displayedSites);
        listSites.setAdapter(adapter);

        // Recherche
        edtSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                searchText = s.toString();
                filterSites();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Catégories
        catAll.setOnClickListener(v -> selectCategory("Tous"));
        catHistory.setOnClickListener(v -> selectCategory("Histoire"));
        catNature.setOnClickListener(v -> selectCategory("Nature"));
        catVillage.setOnClickListener(v -> selectCategory("Villages"));

        updateCategoryDesign();
    }

    private void selectCategory(String category) {

        selectedCategory = category;

        updateCategoryDesign();
        filterSites();
    }

    private void updateCategoryDesign() {

        TextView[] categories = {
                catAll, catHistory, catNature, catVillage
        };

        String[] names = {
                "Tous", "Histoire", "Nature", "Villages"
        };

        for (int i = 0; i < categories.length; i++) {

            if (names[i].equals(selectedCategory)) {

                categories[i].setBackgroundResource(
                        R.drawable.bg_category_selected
                );

                categories[i].setTextColor(
                        getResources().getColor(R.color.text_white)
                );

            } else {

                categories[i].setBackgroundResource(
                        R.drawable.bg_category
                );

                categories[i].setTextColor(
                        getResources().getColor(R.color.primary)
                );
            }
        }
    }

    private void filterSites() {

        displayedSites.clear();

        for (Site site : allSites) {

            String nom = site.getNom().toLowerCase(Locale.ROOT);

            String gouvernorat = site.getGouvernorat()
                    .toLowerCase(Locale.ROOT);

            String categorie = site.getCategorie()
                    .toLowerCase(Locale.ROOT);

            String description = site.getDescription()
                    .toLowerCase(Locale.ROOT);

            String recherche = searchText.toLowerCase(Locale.ROOT);

            boolean matchesSearch =
                    nom.contains(recherche)
                            || gouvernorat.contains(recherche)
                            || categorie.contains(recherche)
                            || description.contains(recherche);

            boolean matchesCategory = true;

            if (selectedCategory.equals("Histoire")) {

                matchesCategory = categorie.contains("historique");

            } else if (selectedCategory.equals("Nature")) {

                matchesCategory = categorie.contains("nature");

            } else if (selectedCategory.equals("Villages")) {

                matchesCategory = categorie.contains("village");
            }

            if (matchesSearch && matchesCategory) {
                displayedSites.add(site);
            }
        }

        adapter.notifyDataSetChanged();
    }
}
