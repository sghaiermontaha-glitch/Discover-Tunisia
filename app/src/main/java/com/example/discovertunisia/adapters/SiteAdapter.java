
package com.example.discovertunisia.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.ImageView;

import com.example.discovertunisia.R;
import com.example.discovertunisia.models.Site;

import java.util.ArrayList;

public class SiteAdapter extends ArrayAdapter<Site> {

    private Context context;
    private ArrayList<Site> sites;

    public SiteAdapter(Context context, ArrayList<Site> sites) {
        super(context, 0, sites);

        this.context = context;
        this.sites = sites;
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

        imgSite.setImageResource(site.getImageResId());

        txtNom.setText(site.getNom());
        txtGouvernorat.setText("📍 " + site.getGouvernorat());
        txtCategorie.setText("✦ " + site.getCategorie());
        txtDescription.setText(site.getDescription());

        return convertView;
    }
}
