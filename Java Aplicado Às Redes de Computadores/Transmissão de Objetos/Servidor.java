package local.redes;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

// @author Júlia Cardozo Cavalcante
public class Servidor {
    private static ServerSocket servidor;
    private static Socket conexao;
    private static ObjectInputStream entrada;
    private static DataOutputStream saida;

    public static void main(String[] args) {
        try {
            servidor = new ServerSocket(50000);
            System.out.println("Aguardando conexão...");
            conexao = servidor.accept();

            entrada = new ObjectInputStream(conexao.getInputStream());
            Pessoa pessoa = (Pessoa) entrada.readObject();
            System.out.println("Dados recebidos: " + pessoa.toString());

            saida = new DataOutputStream(conexao.getOutputStream());
            saida.writeUTF("Dados recebidos corretamente!");

            conexao.close();
        } catch (IOException | ClassNotFoundException ex) {
            Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
