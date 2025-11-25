import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CompteImpl extends UnicastRemoteObject implements CompteInterface {

    private float solde;
    private float decouvert;

    public CompteImpl() throws RemoteException {
        super();
        this.solde = 0;
        this.decouvert = 0;
    }

    public float getSolde() throws RemoteException {
        return solde;
    }

    public void verser(float mt) throws RemoteException {
        solde += mt;
        System.out.println("Versement effectué : " + mt);
    }

    public void retirer(float mt) throws RemoteException {
        if (solde - mt < -decouvert) {
            throw new RemoteException("Retrait impossible : dépasse le découvert autorisé !");
        }
        solde -= mt;
        System.out.println("Retrait effectué : " + mt);
    }

    public float getDecouvert() throws RemoteException {
        return decouvert;
    }

    public void setDecouvert(float dec) throws RemoteException {
        decouvert = dec;
        System.out.println("Découvert fixé à : " + dec);
    }
}
