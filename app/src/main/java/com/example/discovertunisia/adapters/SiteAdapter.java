package com.example.discovertunisia.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Button;
import android.content.Intent;
import android.widget.AdapterView;

import com.example.discovertunisia.activities.SiteDetailsActivity;
import com.example.discovertunisia.R;
import com.example.discovertunisia.models.Site;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class SiteAdapter extends ArrayAdapter<Site> {

    private Context context;
    private ArrayList<Site> sites;

    private SharedPreferences preferences;
    private static final String FAVORITES_KEY = "favorite_sites";

    public SiteAdapter(Context context, ArrayList<Site> sites) {
        super(context, 0, sites);

        this.context = context;
        this.sites = sites;

        preferences = context.getSharedPreferences(
                "DiscoverTunisiaPrefs",
                Context.MODE_PRIVATE
        );
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.row_site, parent, false);
        }

        Site site = sites.get(position);

        ImageView imgSite =
                convertView.findViewById(R.id.imgSite);

        TextView txtNom =
                convertView.findViewById(R.id.txtNom);

        TextView txtGouvernorat =
                convertView.findViewById(R.id.txtGouvernorat);

        TextView txtCategorie =
                convertView.findViewById(R.id.txtCategorie);

        TextView txtDescription =
                convertView.findViewById(R.id.txtDescription);

        Button btnFavorite =
                convertView.findViewById(R.id.btnFavorite);

        imgSite.setImageResource(site.getImageResId());

        txtNom.setText(site.getNom());
        txtGouvernorat.setText("📍 " + site.getGouvernorat());
        txtCategorie.setText("✦ " + site.getCategorie());
        txtDescription.setText(site.getDescription());

        updateFavoriteButton(btnFavorite, site.getId());

        convertView.setOnClickListener(v -> {

            Intent intent = new Intent(context, SiteDetailsActivity.class);

            intent.putExtra("siteId", site.getId());
            intent.putExtra("nom", site.getNom());
            intent.putExtra("gouvernorat", site.getGouvernorat());
            intent.putExtra("categorie", site.getCategorie());
            intent.putExtra("description", site.getDescription());
            intent.putExtra("imageResId", site.getImageResId());
            intent.putExtra("latitude", site.getLatitude());
            intent.putExtra("longitude", site.getLongitude());

            context.startActivity(intent);
        });

        btnFavorite.setOnClickListener(v -> {

            Set<String> favorites = new HashSet<>(
                    preferences.getStringSet(FAVORITES_KEY, new HashSet<>())
            );

            String siteId = site.getId();

            if (favorites.contains(siteId)) {
                favorites.remove(siteId);
            } else {
                favorites.add(siteId);
            }

            preferences.edit()
                    .putStringSet(FAVORITES_KEY, favorites)
                    .apply();

            updateFavoriteButton(btnFavorite, siteId);
        });

        return convertView;
    }


    private void updateFavoriteButton(Button button, String siteId) {

        Set<String> favorites = preferences.getStringSet(
                FAVORITES_KEY,
                new HashSet<>()
        );

        if (favorites.contains(siteId)) {

            button.setText("Ajouté aux favoris ❤️");

            button.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            context.getResources().getColor(R.color.accent)
                    )
            );

        } else {

            button.setText("Ajouter aux favoris ♡");

            button.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            context.getResources().getColor(R.color.primary)
                    )
            );
        }
    }

}

