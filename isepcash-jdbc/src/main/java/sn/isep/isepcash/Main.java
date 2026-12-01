package sn.isep.isepcash;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {
        ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
        GestionComptes gestion = new GestionComptes(bd);

        gestion.creerTable();
        gestion.ajouter(new Compte("771234567", "Awa Diop", "STD", 200000));
        gestion.ajouter(new Compte("781112233", "Moussa Fall", "PRM", 300000));
        gestion.ajouter(new Compte("701234500", "Fatou Sarr", "MAR", 15000));
        gestion.ajouter(new Compte("761010101", "Ibrahima Ndiaye", "STD", 0));
        gestion.ajouter(new Compte("751112222", "Khady Ba", "PRM", 0));

        // Partie 6
        gestion.deposer("761010101", 50000);
        gestion.changerTitulaire("701234500", "Fatou Sarr Diallo");
        gestion.bonusParType("PRM", 1000);

        // Partie 7
        gestion.supprimer("751112222");
        gestion.deposer("701234500", -15000);
        gestion.supprimerSoldesNuls();

        // Partie 8
        gestion.ajouterColonne("email VARCHAR(100)");
        gestion.ajouterColonne("ville VARCHAR(40) NOT NULL DEFAULT 'Dakar'");
        gestion.modifierColonne("titulaire VARCHAR(120) NOT NULL");
        gestion.renommerColonne("email", "courriel");

        for (String c : gestion.colonnes()) {
            System.out.println(c);
        }

        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement()) {
            st.executeUpdate("UPDATE compte SET courriel = 'awa.diop@isep.sn', ville = 'Thiès' WHERE numero = '771234567'");
            try (ResultSet rs = st.executeQuery("SELECT numero, titulaire, ville, courriel FROM compte ORDER BY numero")) {
                while (rs.next()) {
                    System.out.println(rs.getString("numero") + " " + rs.getString("titulaire") + " " + rs.getString("ville") + " " + rs.getString("courriel"));
                }
            }
        }

        gestion.supprimerColonne("courriel");
        System.out.println("Après DROP COLUMN courriel");
        for (String c : gestion.colonnes()) {
            System.out.println(c);
        }
        for (Compte c : gestion.lister()) {
            System.out.println(c);
        }
    }
}