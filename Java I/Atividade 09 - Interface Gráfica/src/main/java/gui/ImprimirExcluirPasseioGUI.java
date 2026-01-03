package gui;

import data.BDVeiculos;
import model.Passeio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ImprimirExcluirPasseioGUI {
    private JFrame janPasseio;

    private JFrame janela;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private BDVeiculos bd;

    public ImprimirExcluirPasseioGUI(JFrame janPasseio) {
        this.janPasseio = janPasseio;
        this.bd = BDVeiculos.getInstance();

        janela = new JFrame("Imprimir / Excluir todos");
        janela.setSize(900, 300);
        janela.setLayout(new BorderLayout());
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        String[] colunas = {
                "Placa", "Marca", "Modelo", "Cor", "Qtd. Rodas",
                "Veloc Máx", "Qtd. Pist", "Potênc", "Qtd. Passag"
        };

        modeloTabela = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabela);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new FlowLayout());

        JButton btnImprimir = new JButton("Imprimir Todos");
        JButton btnExcluir = new JButton("Excluir Todos");
        JButton btnSair = new JButton("Sair");

        painelBotoes.add(btnImprimir);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnSair);

        btnImprimir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                preencherTabela();
            }
        });

        btnExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(null, "Deseja realmente excluir todos os veículos?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    bd.getListaPasseio().clear();
                    modeloTabela.setRowCount(0);
                    JOptionPane.showMessageDialog(null, "Todos os veículos foram excluídos.");
                }
            }
        });

        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new MenuPasseioGUI(janela);
                janela.dispose();
            }
        });

        janela.add(new JLabel("Imprimir / Excluir todos", SwingConstants.CENTER), BorderLayout.NORTH);
        janela.add(scrollPane, BorderLayout.CENTER);
        janela.add(painelBotoes, BorderLayout.SOUTH);

        janela.setVisible(true);
    }

    private void preencherTabela() {
        modeloTabela.setRowCount(0);
        List<Passeio> lista = bd.getListaPasseio();
        for (Passeio p : lista) {
            Object[] linha = {
                    p.getPlaca(),
                    p.getMarca(),
                    p.getModelo(),
                    p.getCor(),
                    p.getQtdRodas(),
                    p.getVelocMax(),
                    p.getMotor().getQtdPist(),
                    p.getMotor().getPotencia(),
                    p.getQtdPassageiros()
            };
            modeloTabela.addRow(linha);
        }
    }
}
