package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class GestaoVeiculoGUI {
    private JFrame janela;
    private JButton btnPasseio, btnCarga, btnSair;

    public GestaoVeiculoGUI() {
        janela = new JFrame("Gestão de Veículos");
        janela.setSize(300, 150);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new FlowLayout());
        janela.setLocationRelativeTo(null);

        btnPasseio = new JButton("Passeio");
        btnCarga = new JButton("Carga");
        btnSair = new JButton("Sair");

        janela.add(btnPasseio);
        janela.add(btnCarga);
        janela.add(btnSair);

        btnPasseio.addActionListener((ActionEvent e) -> {
            new MenuPasseioGUI(janela);
            janela.setVisible(false);
        });

        btnCarga.addActionListener((ActionEvent e) -> {
            new MenuCargaGUI(janela);
            janela.setVisible(false);
        });

        btnSair.addActionListener((ActionEvent e) -> {
            janela.dispose();
        });

        janela.setVisible(true);
    }
}
