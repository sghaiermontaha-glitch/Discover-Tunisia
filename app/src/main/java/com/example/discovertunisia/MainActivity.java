package com.example.discovertunisia;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.discovertunisia.adapters.SiteAdapter;
import com.example.discovertunisia.models.Site;
import com.example.discovertunisia.utils.SiteRepository;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ListView listSites;
    private EditText edtSearch;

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

        // Récupération des composants
        listSites = findViewById(R.id.listSites);
        edtSearch = findViewById(R.id.edtSearch);

        catAll = findViewById(R.id.catAll);
        catHistory = findViewById(R.id.catHistory);
        catNature = findViewById(R.id.catNature);
        catVillage = findViewById(R.id.catVillage);

        // Chargement des sites
        allSites = SiteRepository.getSites();
        displayedSites = new ArrayList<>(allSites);

        // Création de l'adapter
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

    // Sélection d'une catégorie
    private void selectCategory(String category) {
        selectedCategory = category;
        updateCategoryDesign();
        filterSites();
    }

    // Mise à jour du design des catégories
    private void updateCategoryDesign() {

        TextView[] categories = {
                catAll, catHistory, catNature, catVillage
        };

        String[] names = {
                "Tous", "Histoire", "Nature", "Villages"
        };

        for (int i = 0; i < categories.length; i++) {

            if (names[i].equals(selectedCategory)) {
                categories[i].setBackgroundColor(0xFF159A9C);
                categories[i].setTextColor(0xFFFFFFFF);
            } else {
                categories[i].setBackgroundColor(0xFFDCEFED);
                categories[i].setTextColor(0xFF183B56);
            }
        }
    }

    // Recherche et filtrage
    private void filterSites() {

        displayedSites.clear();

        for (Site site : allSites) {

            String nom = site.getNom().toLowerCase(Locale.ROOT);
            String gouvernorat =
                    site.getGouvernorat().toLowerCase(Locale.ROOT);
            String categorie =
                    site.getCategorie().toLowerCase(Locale.ROOT);
            String description =
                    site.getDescription().toLowerCase(Locale.ROOT);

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
