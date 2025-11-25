import java.rmi.Naming;
import java.util.Scanner;

public class ClientBanque {

    public static void main(String[] args) {
        try {
            CompteInterface compte = (CompteInterface)
                    Naming.lookup("rmi://localhost:1099/CompteBancaire");

            Scanner sc = new Scanner(System.in);
            int choix;
            float montant;

            do {
                System.out.println("\n=== Menu Banque RMI ===");
                System.out.println("1. Consulter solde");
                System.out.println("2. Verser");
                System.out.println("3. Retirer");
                System.out.println("4. Consulter découvert");
                System.out.println("5. Fixer découvert");
                System.out.println("0. Quitter");
                System.out.print("Votre choix : ");
                choix = sc.nextInt();

                switch (choix) {
                    case 1:
                        System.out.println("Solde = " + compte.getSolde() + " DH");
                        break;

                    case 2:
                        System.out.print("Montant à verser : ");
                        montant = sc.nextFloat();
                        compte.verser(montant);
                        break;

                    case 3:
                        System.out.print("Montant à retirer : ");
                        montant = sc.nextFloat();
                        try {
                            compte.retirer(montant);
                        } catch (Exception e) {
                            System.out.println("Erreur : " + e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.println("Découvert = " + compte.getDecouvert() + " DH");
                        break;

                    case 5:
                        System.out.print("Nouveau découvert : ");
                        montant = sc.nextFloat();
                        compte.setDecouvert(montant);
                        break;

                    case 0:
                        System.out.println("Au revoir !");
                        break;

                    default:
                        System.out.println("Choix invalide !");
                }

            } while (choix != 0);

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
