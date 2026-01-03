package local.redes;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Map;

// @author Júlia Cardozo
public interface IUrna extends Remote {
    public void registrarVotos(String nomeOuNumero, int quantidade) throws RemoteException;

    Map<String, Integer> obterApuracao() throws RemoteException;
}
