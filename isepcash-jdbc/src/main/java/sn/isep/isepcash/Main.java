package sn.isep.isepcash;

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

        for (Compte c : gestion.lister()) {
            System.out.println(c);
        }

        System.out.println("Recherche 781112233 : " + gestion.trouver("781112233"));
        System.out.println("Recherche 700000000 : " + gestion.trouver("700000000"));

        System.out.println("Comptes STD : ");
        for (Compte c : gestion.listerParType("STD")) {
            System.out.println(c);
        }

        System.out.println("Solde >= 100000");
        for (Compte c : gestion.soldeAuMoins(100000)) {
            System.out.println(c);
        }

        for (var e : gestion.statistiquesParType().entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue()[0] + " compte(s), " + e.getValue()[1] + " FCFA");
        }
    }
}