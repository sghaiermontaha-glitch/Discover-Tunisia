package com.example.discovertunisia.utils;

import com.example.discovertunisia.models.Site;
import java.util.ArrayList;

public class SiteRepository {

    public static ArrayList<Site> getSites() {

        ArrayList<Site> sites = new ArrayList<>();

        // Site 1 : Carthage
        sites.add(new Site(
                "1",
                "Carthage",
                "Un site historique célèbre qui témoigne de la civilisation carthaginoise.",
                "Tunis",
                "Culture",
                0,
                36.8529,
                10.3233
        ));


        sites.add(new Site(
                "2",
                "Amphithéâtre d'El Jem",
                "Un magnifique monument romain situé dans la ville d'El Jem.",
                "Mahdia",
                "Histoire",
                0,
                35.2964,
                10.7069
        ));

        sites.add(new Site(
                "3",
                "Sidi Bou Said",
                "Un village célèbre pour ses maisons blanches et ses portes bleues.",
                "Tunis",
                "Village",
                0,
                36.8700,
                10.3470
        ));

        return sites;
    }
}