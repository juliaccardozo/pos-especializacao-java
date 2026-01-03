package gui;

import data.BDVeiculos;
import exception.VeicExistException;
import exception.VelocException;
import model.Carga;

import javax.swing.*;
import java.awt.*;

public class CadastroCargaGUI {
    private JFrame janCarga;

    private JFrame janela;
    private JTextField[] campos;
    private String[] rotulos = {
            "Tara:", "Carga Máx:", "Placa: ", "Marca:", "Modelo:", "Cor:",
            "Qtd. Rodas:", "Velocidade Máx.:", "Qtd. Pistões:", "Potência:"
    };
    private JButton btnCadastrar, btnLimpar, btnNovo, btnSair;
    private BDVeiculos bd;

    public CadastroCargaGUI(JFrame janCarga) {
        this.janCarga = janCarga;

        this.bd = BDVeiculos.getInstance();
        janela = new JFrame("Cadastro de Carga");
        janela.setSize(400, 450);
        janela.setLayout(new GridLayout(12, 2, 5, 5));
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
                String placa = campos[2].getText().trim();

                boolean placaDuplicada = bd.getListaPasseio().stream()
                        .anyMatch(p -> p.getPlaca().equalsIgnoreCase(placa))
                        || bd.getListaCarga().stream()
                        .anyMatch(c -> c.getPlaca().equalsIgnoreCase(placa));

                if (placaDuplicada) {
                    throw new VeicExistException();
                }

                Carga c = new Carga();
                c.setTara(Integer.parseInt(campos[0].getText()));
                c.setCargaMax(Integer.parseInt(campos[1].getText()));
                c.setPlaca(placa);
                c.setMarca(campos[3].getText());
                c.setModelo(campos[4].getText());
                c.setCor(campos[5].getText());
                c.setQtdRodas(Integer.parseInt(campos[6].getText()));

                float velocidade = Float.parseFloat(campos[7].getText());
                if (velocidade < 80 || velocidade > 110) {
                    throw new VelocException();
                }
                c.setVelocMax(velocidade);

                c.getMotor().setQtdPist(Integer.parseInt(campos[8].getText()));
                c.getMotor().setPotencia(Integer.parseInt(campos[9].getText()));

                bd.adicionarCarga(c);
                JOptionPane.showMessageDialog(null, "Veículo cadastrado com sucesso!");

                for (JTextField campo : campos) {
                    campo.setEnabled(false);
                }

            } catch (VeicExistException ve) {
                JOptionPane.showMessageDialog(null, ve.getMessage(), "Erro de Cadastro", JOptionPane.ERROR_MESSAGE);
            } catch (VelocException ve) {
                JOptionPane.showMessageDialog(null,
                        ve.getMessage() + "\nA velocidade será ajustada para 90 km/h.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                try {
                    Carga c = new Carga();
                    c.setTara(Integer.parseInt(campos[0].getText()));
                    c.setCargaMax(Integer.parseInt(campos[1].getText()));
                    c.setPlaca(campos[2].getText());
                    c.setMarca(campos[3].getText());
                    c.setModelo(campos[4].getText());
                    c.setCor(campos[5].getText());
                    c.setQtdRodas(Integer.parseInt(campos[6].getText()));
                    c.setVelocMax(90);
                    c.getMotor().setQtdPist(Integer.parseInt(campos[8].getText()));
                    c.getMotor().setPotencia(Integer.parseInt(campos[9].getText()));

                    bd.adicionarCarga(c);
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
            janCarga.setVisible(true);
            janela.dispose();
        });

        janela.setVisible(true);
    }
}
