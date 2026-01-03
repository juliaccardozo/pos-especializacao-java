package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuCargaGUI {
    private JFrame janela;

    private static JFrame janCarga = new JFrame("Veículos de Carga");
    private static JLabel titulo = new JLabel("Veículos de Carga");

    private static JButton btCadastrar = new JButton("Cadastrar");
    private static JButton btConsultarExcluir = new JButton("Consultar/Excluir pela Placa");
    private static JButton btImprimirExcluirTodos = new JButton("Imprimir/Excluir todos");
    private static JButton btSair = new JButton("Sair");

    public MenuCargaGUI(JFrame janela) {
        this.janela = janela;

        int largura = 350, altura = 250;

        janCarga.setSize(largura, altura);
        janCarga.setLayout(new FlowLayout());
        janCarga.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janCarga.setLocationRelativeTo(null);

        titulo.setFont(new Font("Arial", Font.BOLD, 16));

        janCarga.add(titulo);
        janCarga.add(btCadastrar);
        janCarga.add(btConsultarExcluir);
        janCarga.add(btImprimirExcluirTodos);
        janCarga.add(btSair);

        btCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CadastroCargaGUI(janCarga);
                janCarga.setVisible(false);
            }
        });

        btConsultarExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ConsultarExcluirCargaGUI(janCarga);
                janCarga.setVisible(false);
            }
        });

        btImprimirExcluirTodos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ImprimirExcluirCargaGUI(janCarga);
                janCarga.setVisible(false);
            }
        });

        btSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                janela.setVisible(true);
                janCarga.dispose();
            }
        });

        janCarga.setVisible(true);
    }
}

