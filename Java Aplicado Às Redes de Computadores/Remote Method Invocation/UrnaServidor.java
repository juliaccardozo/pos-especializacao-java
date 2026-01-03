package local.redes;


import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

// @author Júlia Cardozo
public class UrnaServidor extends UnicastRemoteObject implements IUrna {

    private Map<String, Candidato> candidatos;

    public UrnaServidor() throws RemoteException {
        super();
        candidatos = new HashMap<>();
        candidatos.put("10", new Candidato("João", 10));
        candidatos.put("20", new Candidato("Maria", 20));
        candidatos.put("30", new Candidato("Ana", 30));
    }

    @Override
    public synchronized void registrarVotos(String nomeOuNumero, int quantidade) throws RemoteException {
        Candidato candidato = candidatos.get(nomeOuNumero);
        if (candidato == null) {
            // Permite registrar por nome também
            for (Candidato c : candidatos.values()) {
                if (c.getNome().equalsIgnoreCase(nomeOuNumero)) {
                    candidato = c;
                    break;
                }
            }
        }

        if (candidato != null) {
            candidato.adicionarVotos(quantidade);
            System.out.println("Recebido: " + quantidade + " votos para " + candidato.getNome());
        } else {
            System.out.println("Candidato não encontrado: " + nomeOuNumero);
        }
    }

    @Override
    public synchronized Map<String, Integer> obterApuracao() throws RemoteException {
        Map<String, Integer> apuracao = new HashMap<>();
        for (Candidato c : candidatos.values()) {
            apuracao.put(c.getNome(), c.getVotos());
        }
        return apuracao;
    }

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            UrnaServidor servidor = new UrnaServidor();
            Naming.rebind("rmi://localhost:1099/Urna", servidor);
            System.out.println("Servidor RMI iniciado e aguardando votos...");
            System.out.println("\n Eleição");
            System.out.println("----------------------------");

            while (true) {
                Thread.sleep(5000);
                Map<String, Integer> apuracao = servidor.obterApuracao();
                System.out.println("\nVotos Apurados: \n");
                for (Map.Entry<String, Integer> entry : apuracao.entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue() + " votos");
                }
                System.out.println("----------------------------");
            }
        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}