package gui;

import data.BDVeiculos;
import model.Passeio;

import javax.swing.*;
import java.awt.*;

public class ConsultarExcluirPasseioGUI {
    private JFrame janPasseio;

    private JFrame janela;
    private JTextField[] campos;
    private String[] rotulos = {
            "Informe a Placa:", "Qtd. Passageiros:", "Marca:", "Modelo:", "Cor:",
            "Qtd. Rodas:", "Velocidade Máx.:", "Qtd. Pistões:", "Potência:"
    };
    private JButton btnConsultar, btnExcluir, btnSair;

    private BDVeiculos bd;

    public ConsultarExcluirPasseioGUI(JFrame janPasseio) {
        this.janPasseio = janPasseio;
        this.bd = BDVeiculos.getInstance();

        janela = new JFrame("Consultar / Excluir pela placa");
        janela.setSize(400, 400);
        janela.setLayout(new GridLayout(11, 2, 5, 5));
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        campos = new JTextField[rotulos.length];

        for (int i = 0; i < rotulos.length; i++) {
            JLabel label = new JLabel(rotulos[i]);
            if (i == 0) label.setForeground(Color.RED);
            janela.add(label);

            campos[i] = new JTextField(20);
            if (i != 0) campos[i].setEnabled(false);
            janela.add(campos[i]);
        }

        btnConsultar = new JButton("Consultar");
        btnExcluir = new JButton("Excluir");
        btnSair = new JButton("Sair");

        janela.add(btnConsultar);
        janela.add(btnExcluir);
        janela.add(btnSair);

        btnConsultar.addActionListener(e -> {
            String placa = campos[0].getText().trim();
            Passeio p = bd.getPasseioPorPlaca(placa);
            if (p != null) {
                campos[1].setText(String.valueOf(p.getQtdPassageiros()));
                campos[2].setText(p.getMarca());
                campos[3].setText(p.getModelo());
                campos[4].setText(p.getCor());
                campos[5].setText(String.valueOf(p.getQtdRodas()));
                campos[6].setText(String.valueOf(p.getVelocMax()));
                campos[7].setText(String.valueOf(p.getMotor().getQtdPist()));
                campos[8].setText(String.valueOf(p.getMotor().getPotencia()));
            } else {
                JOptionPane.showMessageDialog(null, "Veículo não encontrado.");
                limparCampos();
            }
        });

        btnExcluir.addActionListener(e -> {
            String placa = campos[0].getText().trim();
            Passeio p = bd.getPasseioPorPlaca(placa);
            if (p != null) {
                int confirm = JOptionPane.showConfirmDialog(null, "Deseja excluir este veículo?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    bd.getListaPasseio().remove(p);
                    JOptionPane.showMessageDialog(null, "Veículo excluído com sucesso.");
                    limparCampos();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Veículo não encontrado.");
            }
        });

        btnSair.addActionListener(e -> {
            janPasseio.setVisible(true);
            janela.dispose();
        });

        janela.setVisible(true);
    }

    private void limparCampos() {
        for (int i = 0; i < campos.length; i++) {
            campos[i].setText("");
            if (i != 0) campos[i].setEnabled(false);
        }
    }
}
