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
        gestion.ajouter(new Compte("751112222","Khady Ba", "PRM", 0));

        System.out.println("Depot sur 761010101 : " + gestion.deposer("761010101", 50000) + " ligne(s)");
        System.out.println("Depot sur 700000000 : " + gestion.deposer("700000000", 50000) + " ligne(s)");
        System.out.println("Nouveau titulaire : " + gestion.changerTitulaire("701234500", "Fatou Sarr Diallo") + " ligne(s)");
        System.out.println("Bonus PRM : " + gestion.bonusParType("PRM", 1000) + " ligne(s)");

        for (Compte c : gestion.lister()) {
            System.out.println(c);
        }
    }
}