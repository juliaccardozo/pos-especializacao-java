package local.redes;

import javax.swing.*;
import java.io.DataInputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

// @author Júlia Cardozo Cavalcante
public class FormCliente extends JFrame {

    private JTextField txtNome;
    private JTextField txtIdade;
    private JButton btnEnviar;
    private JTextArea txtResposta;

    private static Socket conexao;
    private static ObjectOutputStream saida;
    private static DataInputStream entrada;

    public FormCliente() {
        setTitle("Atividade 3");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 20, 80, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(100, 20, 200, 25);
        add(txtNome);

        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setBounds(20, 60, 80, 25);
        add(lblIdade);

        txtIdade = new JTextField();
        txtIdade.setBounds(100, 60, 100, 25);
        add(txtIdade);

        btnEnviar = new JButton("Enviar");
        btnEnviar.setBounds(100, 100, 100, 30);
        add(btnEnviar);
        btnEnviar.addActionListener(e -> {
            try {
                conexao = new Socket("127.0.0.1", 50000);

                String nome = txtNome.getText();
                int idade = Integer.parseInt(txtIdade.getText());
                Pessoa pessoa = new Pessoa(nome, idade);

                saida = new ObjectOutputStream(conexao.getOutputStream());
                saida.writeObject(pessoa);

                entrada = new DataInputStream(conexao.getInputStream());
                String resposta = entrada.readUTF();

                System.out.println("Recebeu do servidor: \n" + resposta);
                txtResposta.append("Recebeu do servidor: \n" + resposta);

                conexao.close();
            } catch (Exception ex) {
                txtResposta.append("Erro: " + ex.getMessage() + "\n");
                Logger.getLogger(FormCliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        });


        txtResposta = new JTextArea();
        JScrollPane scroll = new JScrollPane(txtResposta);
        scroll.setBounds(20, 150, 340, 100);
        add(scroll);
    }

    public static void main(String[] args) {
        new FormCliente().setVisible(true);
    }
}
