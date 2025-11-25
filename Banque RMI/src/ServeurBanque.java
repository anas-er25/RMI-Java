import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurBanque {

    public static void main(String[] args) {
        try {
            // Registry registry = LocateRegistry.createRegistry(1099);
          LocateRegistry.createRegistry(1099);

            CompteInterface compte = new CompteImpl();
            // registry.rebind("ServeurBanque", compte);
           Naming.rebind("rmi://localhost:1099/CompteBancaire", compte);

            System.out.println("Serveur Banque démarré...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
