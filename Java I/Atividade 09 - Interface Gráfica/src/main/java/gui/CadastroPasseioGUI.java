package gui;

import data.BDVeiculos;
import exception.VeicExistException;
import exception.VelocException;
import model.Passeio;

import javax.swing.*;
import java.awt.*;

public class CadastroPasseioGUI {
    private JFrame janPasseio;

    private JFrame janela;
    private JTextField[] campos;
    private String[] rotulos = {
            "Qtd. Passageiros:", "Placa:", "Marca:", "Modelo:", "Cor:",
            "Qtd. Rodas:", "Velocidade Máx.:", "Qtd. Pistões:", "Potência:"
    };
    private JButton btnCadastrar, btnLimpar, btnNovo, btnSair;
    private BDVeiculos bd;

    public CadastroPasseioGUI(JFrame janPasseio) {
        this.janPasseio = janPasseio;
        this.bd = BDVeiculos.getInstance();

        janela = new JFrame("Cadastro de Passeio");
        janela.setSize(400, 400);
        janela.setLayout(new GridLayout(11, 2, 5, 5));
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janela.setLocationRelativeTo(null);

        campos = new JTextField[rotulos.length];

        for (int i = 0; i < rotulos.length; i++) {
            janela.add(new JLabel(rotulos[i]));
            campos[i] = new JTextField(20);
            janela.add(campos[i]);
        }

        btnCadastrar = new JButton("Cadastrar");
        btnLimpar = new JButton("Limpar");
        btnNovo = new JButton("Novo");
        btnSair = new JButton("Sair");

        janela.add(btnCadastrar);
        janela.add(btnLimpar);
        janela.add(btnNovo);
        janela.add(btnSair);

        btnCadastrar.addActionListener(e -> {
            try {
                String placa = campos[1].getText().trim();

                boolean placaDuplicada = bd.getListaPasseio().stream()
                        .anyMatch(p -> p.getPlaca().equalsIgnoreCase(placa))
                        || bd.getListaCarga().stream()
                        .anyMatch(c -> c.getPlaca().equalsIgnoreCase(placa));

                if (placaDuplicada) {
                    throw new VeicExistException();
                }

                Passeio p = new Passeio();
                p.setQtdPassageiros(Integer.parseInt(campos[0].getText()));
                p.setPlaca(placa);
                p.setMarca(campos[2].getText());
                p.setModelo(campos[3].getText());
                p.setCor(campos[4].getText());
                p.setQtdRodas(Integer.parseInt(campos[5].getText()));

                float velocidade = Float.parseFloat(campos[6].getText());
                if (velocidade < 80 || velocidade > 110) {
                    throw new VelocException();
                }
                p.setVelocMax(velocidade);

                p.getMotor().setQtdPist(Integer.parseInt(campos[7].getText()));
                p.getMotor().setPotencia(Integer.parseInt(campos[8].getText()));

                bd.adicionarPasseio(p);
                JOptionPane.showMessageDialog(null, "Veículo cadastrado com sucesso!");

                for (JTextField campo : campos) {
                    campo.setEnabled(false);
                }

            } catch (VeicExistException ve) {
                JOptionPane.showMessageDialog(null, ve.getMessage(), "Erro de Cadastro", JOptionPane.ERROR_MESSAGE);
            } catch (VelocException ve) {
                JOptionPane.showMessageDialog(null,
                        ve.getMessage() + "\nA velocidade será ajustada para 100 km/h.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                try {
                    Passeio p = new Passeio();
                    p.setQtdPassageiros(Integer.parseInt(campos[0].getText()));
                    p.setPlaca(campos[1].getText());
                    p.setMarca(campos[2].getText());
                    p.setModelo(campos[3].getText());
                    p.setCor(campos[4].getText());
                    p.setQtdRodas(Integer.parseInt(campos[5].getText()));
                    p.setVelocMax(100);
                    p.getMotor().setQtdPist(Integer.parseInt(campos[7].getText()));
                    p.getMotor().setPotencia(Integer.parseInt(campos[8].getText()));

                    bd.adicionarPasseio(p);
                    for (JTextField campo : campos) campo.setEnabled(false);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao cadastrar após ajuste de velocidade");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Erro: Verifique os valores numéricos.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + ex.getMessage());
            }
        });

        btnLimpar.addActionListener(e -> {
            for (JTextField campo : campos) {
                campo.setText("");
            }
        });

        btnNovo.addActionListener(e -> {
            for (JTextField campo : campos) {
                campo.setText("");
                campo.setEnabled(true);
            }
        });

        btnSair.addActionListener(e -> {
            janPasseio.setVisible(true);
            janela.dispose();
        });

        janela.setVisible(true);
    }
}
