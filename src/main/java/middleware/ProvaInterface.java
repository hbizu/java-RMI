package middleware;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ProvaInterface extends Remote {
    int corrigirProva(String nomeArquivo, String nomeUsuario) throws RemoteException;

    int corrigirProvaComConteudo(String conteudo, String nomeUsuario) throws RemoteException;
}
