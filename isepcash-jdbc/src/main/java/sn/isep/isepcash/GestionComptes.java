package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class GestionComptes {

    private final ConnexionBD bd;

    public GestionComptes(ConnexionBD bd) {
        this.bd = bd;
    }

    // 1. Méthode privée qui sert à toutes les autres
    private int executer(String sql) throws Exception {
        try (Connection cx = bd.ouvrir();
                Statement st = cx.createStatement()) {
            return st.executeUpdate(sql);
        }
    }

    // 2. Créer la table
   public void creerTable() throws Exception {
    executer("DROP TABLE IF EXISTS compte");

    executer("""
        CREATE TABLE compte (
            numero VARCHAR(9) PRIMARY KEY,
            titulaire VARCHAR(80) NOT NULL,
            type CHAR(3) NOT NULL,
            solde BIGINT NOT NULL DEFAULT 0
        )
    """);

    System.out.println("Table compte créée !");
}
    

    // 3. Lister les colonnes
   public List<String> colonnes() throws Exception {
    List<String> liste = new ArrayList<>();

    try (Connection cx = bd.ouvrir();
         Statement st = cx.createStatement();
         ResultSet rs = st.executeQuery("SHOW COLUMNS FROM compte")) {

        while (rs.next()) {
            liste.add(
                rs.getString("Field") + " " +
                rs.getString("Type")
            );
        }
    }

    return liste;
}
public Compte trouver(String numero) throws Exception {
        try (Connection cx = bd.ouvrir();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM compte WHERE numero = '" + numero + "'")) {
            if (rs.next()) {
                return new Compte(
                    rs.getString("numero"),
                    rs.getString("titulaire"),
                    rs.getString("type"),
                    rs.getLong("solde"));
            }
            return null;
        }
    }

    public boolean ajouter(Compte c) throws Exception {
        if (trouver(c.getNumero()) != null) {
            return false;
        }
        String sql = "INSERT INTO compte (numero, titulaire, type, solde) VALUES ('"
                + c.getNumero() + "', '"
                + c.getTitulaire() + "', '"
                + c.getType() + "', "
                + c.getSolde() + ")";
        return executer(sql) == 1;
    }
}