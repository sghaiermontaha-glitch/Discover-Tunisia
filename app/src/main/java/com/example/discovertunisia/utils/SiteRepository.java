package com.example.discovertunisia.utils;

import com.example.discovertunisia.R;
import com.example.discovertunisia.models.Site;
import java.util.ArrayList;

public class SiteRepository {

    public static ArrayList<Site> getSites() {

        ArrayList<Site> sites = new ArrayList<>();

        sites.add(new Site(
                "1",
                "Carthage",
                "Découvrez les vestiges de l'ancienne civilisation carthaginoise.",
                "Tunis",
                "Site historique",
                R.drawable.carthage,
                36.8529,
                10.3233
        ));

        sites.add(new Site(
                "2",
                "Amphithéâtre d'El Jem",
                "Un magnifique monument romain classé au patrimoine mondial.",
                "Mahdia",
                "Monument historique",
                R.drawable.el_jem,
                35.2964,
                10.7069
        ));

        sites.add(new Site(
                "3",
                "Sidi Bou Said",
                "Un village célèbre pour ses maisons blanches et ses portes bleues.",
                "Tunis",
                "Village touristique",
                R.drawable.sidi_bou_said,
                36.8700,
                10.3470
        ));

        sites.add(new Site(
                "4",
                "Parc National d'Ichkeul",
                "Un magnifique parc naturel avec un lac, des montagnes et une grande richesse écologique.",
                "Bizerte",
                "Nature",
                R.drawable.ichkeul,
                37.16,
                9.67
        ));

        sites.add(new Site(
                "5",
                "Grande Mosquée de Kairouan",
                "Un monument historique remarquable et un symbole majeur du patrimoine islamique en Tunisie.",
                "Kairouan",
                "Site historique",
                R.drawable.kairouan,
                35.6814,
                10.1042
        ));

        return sites;
    }
}
