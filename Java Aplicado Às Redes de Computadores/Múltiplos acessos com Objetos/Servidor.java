package local.redes;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

// @author Júlia Cardozo Cavalcante
public class Servidor extends Thread {
    private Socket conexao;

    public Servidor() {
    }

    public Servidor(Socket c) {
        this.conexao = c;
    }

    @Override
    public void run() {
        try {
            ObjectInputStream entrada = new ObjectInputStream(conexao.getInputStream());
            Pessoa pessoa = (Pessoa) entrada.readObject();
            System.out.println("Dados recebidos: " + pessoa.toString());

            DataOutputStream saida = new DataOutputStream(conexao.getOutputStream());
            saida.writeUTF("Dados recebidos corretamente!");
            System.out.println("Conexão encerrada com o cliente: " + pessoa.getNome());

            conexao.close();
        } catch (IOException | ClassNotFoundException ex) {
            Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public static void main(String[] args) {
        try {
            ServerSocket servidor = new ServerSocket(50000);
            System.out.println("Servidor iniciado na porta 50000...");
            while (true) {
                System.out.println("Aguardando conexão...");
                Socket conexao = servidor.accept();
                Servidor tServidor = new Servidor(conexao);
                tServidor.start();
            }
        } catch (IOException ex) {
            Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
