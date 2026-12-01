package sn.isep.isepcash;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
   public List<String>Supprimercolonnes() throws Exception {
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
    private List<Compte> selectionner(String sql) throws Exception {
    List<Compte> liste = new ArrayList<>();
    try (Connection cx = bd.ouvrir();
         Statement st = cx.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
            liste.add(new Compte(
                rs.getString("numero"),
                rs.getString("titulaire"),
                rs.getString("type"),
                rs.getLong("solde")));
        }
    }
    return liste;
}

public List<Compte> lister() throws Exception {
    return selectionner("SELECT * FROM compte ORDER BY numero");
}

public List<Compte> listerParType(String type) throws Exception {
    return selectionner("SELECT * FROM compte WHERE type = '" + type + "' ORDER BY solde DESC");
}

public List<Compte> soldeAuMoins(long seuil) throws Exception {
    return selectionner("SELECT * FROM compte WHERE solde >= " + seuil + " ORDER BY numero");
}

public Map<String, long[]> statistiquesParType() throws Exception {
    Map<String, long[]> map = new LinkedHashMap<>();
    try (Connection cx = bd.ouvrir();
         Statement st = cx.createStatement();
         ResultSet rs = st.executeQuery(
            "SELECT type, COUNT(*) AS nombre, SUM(solde) AS total FROM compte GROUP BY type ORDER BY type")) {
        while (rs.next()) {
            map.put(rs.getString("type"), new long[]{rs.getLong("nombre"), rs.getLong("total")});
        }
    }
    return map;
}
public int deposer(String numero, long montant) throws Exception {
    return executer("UPDATE compte SET solde = solde + " + montant + " WHERE numero = '" + numero + "'");
}

public int changerTitulaire(String numero, String titulaire) throws Exception {
    return executer("UPDATE compte SET titulaire = '" + titulaire + "' WHERE numero = '" + numero + "'");
}

public int bonusParType(String type, long bonus) throws Exception {
    return executer("UPDATE compte SET solde = solde + " + bonus + " WHERE type = '" + type + "'");
}
public int supprimer(String numero) throws Exception {
    return executer("DELETE FROM compte WHERE numero = '" + numero + "'");
}

public int supprimerSoldesNuls() throws Exception {
    return executer("DELETE FROM compte WHERE solde = 0");
}
public void ajouterColonne(String definition) throws Exception {
    executer("ALTER TABLE compte ADD COLUMN " + definition);
}

public void modifierColonne(String definition) throws Exception {
    executer("ALTER TABLE compte MODIFY COLUMN " + definition);
}

public void renommerColonne(String ancien, String nouveau) throws Exception {
    executer("ALTER TABLE compte RENAME COLUMN " + ancien + " TO " + nouveau);
}

public void supprimerColonne(String nom) throws Exception {
    executer("ALTER TABLE compte DROP COLUMN " + nom);
}

public List<String> colonnes() throws Exception {
    List<String> liste = new ArrayList<>();
    try (Connection cx = bd.ouvrir();
         Statement st = cx.createStatement();
         ResultSet rs = st.executeQuery("SHOW COLUMNS FROM compte")) {
        while (rs.next()) {
            liste.add(rs.getString("Field") + " " + rs.getString("Type"));
        }
    }
    return liste;
}
}