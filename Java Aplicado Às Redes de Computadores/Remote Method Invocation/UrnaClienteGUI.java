package local.redes;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.rmi.Naming;

// @author Júlia Cardozo
public class UrnaClienteGUI extends JFrame {
    private JComboBox<String> comboCandidatos;
    private JTextField campoVotos;
    private JButton botaoEnviar;
    private JButton botaoEncerrar;
    private JLabel labelStatus;
    private IUrna urna;

    public UrnaClienteGUI() {
        setTitle("Urna Eletrônica");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Urna Java");
        titulo.setBounds(140, 20, 250, 40);
        add(titulo);
        JLabel labelCandidato = new JLabel("Selecione o Candidato");
        labelCandidato.setBounds(40, 90, 200, 25);
        add(labelCandidato);

        comboCandidatos = new JComboBox<>(new String[]{
                "10 - João",
                "20 - Maria",
                "30 - Ana",
        });
        comboCandidatos.setBounds(40, 115, 180, 25);
        add(comboCandidatos);

        JLabel labelVotos = new JLabel("Quantidade de votos");
        labelVotos.setBounds(250, 90, 150, 25);
        add(labelVotos);
        campoVotos = new JTextField();
        campoVotos.setBounds(250, 115, 120, 25);
        add(campoVotos);
        botaoEnviar = new JButton("Enviar ao Servidor Central");
        botaoEnviar.setBounds(120, 170, 200, 35);
        botaoEnviar.addActionListener((ActionEvent e) -> enviarVotos());
        add(botaoEnviar);

        labelStatus = new JLabel("");
        labelStatus.setHorizontalAlignment(SwingConstants.CENTER);
        labelStatus.setBounds(60, 220, 320, 25);
        add(labelStatus);
        botaoEncerrar = new JButton("Encerrar esta Urna");
        botaoEncerrar.setBounds(140, 260, 180, 35);
        botaoEncerrar.addActionListener((ActionEvent e) -> System.exit(0));
        add(botaoEncerrar);
        try {
            urna = (IUrna) Naming.lookup("rmi://localhost:1099/Urna");
            labelStatus.setText("Conectado ao servidor com sucesso!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao conectar ao servidor: " + ex.getMessage());
            System.exit(1);
        }
    }

    private void enviarVotos() {
        String candidatoSelecionado = (String) comboCandidatos.getSelectedItem();
        String stringQuantidade = campoVotos.getText().trim();
        if (stringQuantidade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite a quantidade de votos!");
            return;
        }
        try {
            int quantidade = Integer.parseInt(stringQuantidade);
            String nome = candidatoSelecionado.split("-")[1].trim();
            urna.registrarVotos(nome, quantidade);
            labelStatus.setText("Dados enviados com sucesso!");
            campoVotos.setText("");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantidade inválida!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao enviar votos: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UrnaClienteGUI().setVisible(true));
    }
}
