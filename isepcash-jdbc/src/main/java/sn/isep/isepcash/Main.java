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

        // Partie 6
        gestion.deposer("761010101", 50000);
        gestion.changerTitulaire("701234500", "Fatou Sarr Diallo");
        gestion.bonusParType("PRM", 1000);

        // Partie 7
        System.out.println("Suppression 751112222 : " + gestion.supprimer("751112222") + " ligne(s)");
        System.out.println("Suppression 751112222 : " + gestion.supprimer("751112222") + " ligne(s)");
        gestion.deposer("701234500", -15000);
        System.out.println("Soldes nuls supprimés : " + gestion.supprimerSoldesNuls());

        for (Compte c : gestion.lister()) {
            System.out.println(c);
        }
    }
}