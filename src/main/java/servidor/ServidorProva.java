package servidor;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import middleware.ProvaInterface;

public class ServidorProva {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099); 
            ProvaInterface obj = new ProvaRemoto();
            Naming.rebind("rmi://localhost/ProvaService", obj);
            System.out.println("Servidor pronto...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
