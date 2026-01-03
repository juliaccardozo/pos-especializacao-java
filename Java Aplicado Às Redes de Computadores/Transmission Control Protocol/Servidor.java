package local.redes;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Julia Cardozo Cavalcante
 */
public class Servidor {
    
    private static ServerSocket servidor;
    private static Socket conexao;
    private static DataInputStream entrada;
    private static DataOutputStream saida;
    
    public static void main(String[] args) {
        try {
            servidor = new ServerSocket(50000);
            conexao = servidor.accept();
            
            String text;
            entrada = new DataInputStream(conexao.getInputStream());
            String cpf = entrada.readUTF();
            System.out.println("CPF recebido: " + cpf);
            
            String resposta;
            if (validarCPF(cpf)) {
                resposta = "Este CPF é válido";
            } else {
                resposta = "Este CPF é inválido";
            }

            saida = new DataOutputStream(conexao.getOutputStream());
            saida.writeUTF(resposta);
            
            conexao.close();
        } catch (IOException ex) {
            Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public static boolean validarCPF(String cpf) {
        cpf = cpf.replaceAll("[^0-9]", "");

        if (cpf.length() != 11) return false;

        if (cpf.matches("(\\d)\\1{10}")) return false;

        try {
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * (10 - i);
            }
            int resto = soma % 11;
            int digito1 = (resto < 2) ? 0 : 11 - resto;
            
            soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * (11 - i);
            }
            soma += digito1 * 2;
            resto = soma % 11;
            int digito2 = (resto < 2) ? 0 : 11 - resto;

            return (digito1 == (cpf.charAt(9) - '0') && digito2 == (cpf.charAt(10) - '0'));
        } catch (Exception e) {
            return false;
        }
    }

}
