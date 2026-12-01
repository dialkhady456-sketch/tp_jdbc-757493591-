package sn.isep.isepcash;

public class Main {
    public static void main(String[] args) throws Exception {

        ConnexionBD bd =
            ConnexionBD.depuisFichier("db.properties");

        GestionComptes gestion = new GestionComptes(bd);

        gestion.creerTable();

        System.out.println(gestion.colonnes());
    }
}