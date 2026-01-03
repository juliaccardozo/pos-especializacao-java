package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPasseioGUI {
    private JFrame janela;

    private static JFrame janPasseio = new JFrame("Veículos de Passeio");
    private static JLabel titulo = new JLabel("Veículos de Passeio");

    private static JButton btnCadastrar = new JButton("Cadastrar");
    private static JButton btnConsultarExcluir = new JButton("Consultar/Excluir pela Placa");
    private static JButton btnImprimirExcluirTodos = new JButton("Imprimir/Excluir todos");
    private static JButton btnSair = new JButton("Sair");

    public MenuPasseioGUI(JFrame janela) {
        this.janela =janela;

        int largura = 350, altura = 250;

        janPasseio.setSize(largura, altura);
        janPasseio.setLayout(new FlowLayout());
        janPasseio.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janPasseio.setLocationRelativeTo(null);

        janPasseio.add(titulo);
        janPasseio.add(btnCadastrar);
        janPasseio.add(btnConsultarExcluir);
        janPasseio.add(btnImprimirExcluirTodos);
        janPasseio.add(btnSair);

        btnCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CadastroPasseioGUI(janPasseio);
                janPasseio.setVisible(false);
            }
        });

        btnConsultarExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ConsultarExcluirPasseioGUI(janPasseio);
                janPasseio.setVisible(false);
            }
        });

        btnImprimirExcluirTodos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ImprimirExcluirPasseioGUI(janPasseio);
                janPasseio.setVisible(false);
            }
        });

        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                janela.setVisible(true);
                janPasseio.dispose();
            }
        });

        janPasseio.setVisible(true);
    }
}

