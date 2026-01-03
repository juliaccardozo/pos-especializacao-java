import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        Passeio[] passeios = new Passeio[5];
        Carga[] cargas = new Carga[5];
        int numPasseio = 0;
        int numCarga = 0;
        int opcao;
        Leitura l = new Leitura();

        do {
            System.out.println("Sistema de Gestão de Veículos - Menu Inicial");
            System.out.println("1. Cadastrar Veículo de Passeio");
            System.out.println("2. Cadastrar Veículo de Carga");
            System.out.println("3. Imprimir Todos os Veículos de Passeio");
            System.out.println("4. Imprimir Todos os Veículos de Carga");
            System.out.println("5. Imprimir Veículo de Passeio pela Placa");
            System.out.println("6. Imprimir Veículo de Carga pela Placa");
            System.out.println("7. Sair do Sistema");
            opcao = Integer.parseInt(l.entDados("Entrada de dados, selecione um:"));

            switch (opcao) {
                case 1:
                    while (numPasseio < 5) {
                        Passeio p = new Passeio();

                        String placa = l.entDados("Placa:");
                        boolean isPlacaPasseioDuplicada = false;
                        for (Passeio carroDePasseio : passeios) {
                            if (carroDePasseio != null && carroDePasseio.getPlaca().equals(placa)) {
                                isPlacaPasseioDuplicada = true;
                                break;
                            }
                        }
                        for (Carga carroDeCarga : cargas) {
                            if (carroDeCarga != null && carroDeCarga.getPlaca().equals(placa)) {
                                isPlacaPasseioDuplicada = true;
                                break;
                            }
                        }

                        if (isPlacaPasseioDuplicada) {
                            System.out.println("Veículo com essa placa já cadastrado!");
                            break;
                        }

                        p.setPlaca(placa);
                        p.setMarca(l.entDados("Marca:"));
                        p.setModelo(l.entDados("Modelo:"));
                        p.setCor(l.entDados("Cor:"));
                        p.setVelocMax(Float.parseFloat(l.entDados("Velocidade Máxima:")));
                        p.setQtdRodas(Integer.parseInt(l.entDados("Quantidade de Rodas:")));
                        p.getMotor().setQtdPist(Integer.parseInt(l.entDados("Quantidade de Pistões:")));
                        p.getMotor().setPotencia(Integer.parseInt(l.entDados("Potência do Motor:")));
                        p.setQtdPassageiros(Integer.parseInt(l.entDados("Quantidade de Passageiros:")));

                        passeios[numPasseio++] = p;
                        String continuar = l.entDados("Deseja cadastrar outro veículo de passeio? (SIM/NÃO):");
                        if (!continuar.equalsIgnoreCase("SIM")) {
                            break;
                        }
                    }
                    break;
                case 2:
                    while (numCarga < 5) {
                        Carga c = new Carga();

                        String placa = l.entDados("Placa:");
                        boolean isPlacaCargaDuplicada = false;
                        for (Carga carroDeCarga : cargas) {
                            if (carroDeCarga != null && carroDeCarga.getPlaca().equals(placa)) {
                                isPlacaCargaDuplicada = true;
                                break;
                            }
                        }
                        for (Passeio carroDePasseio : passeios) {
                            if (carroDePasseio != null && carroDePasseio.getPlaca().equals(placa)) {
                                isPlacaCargaDuplicada = true;
                                break;
                            }
                        }

                        if (isPlacaCargaDuplicada) {
                            System.out.println("Veículo com essa placa já cadastrado!");
                            break;
                        }

                        c.setPlaca(placa);
                        c.setMarca(l.entDados("Marca:"));
                        c.setModelo(l.entDados("Modelo:"));
                        c.setCor(l.entDados("Cor:"));
                        c.setVelocMax(Float.parseFloat(l.entDados("Velocidade Máxima:")));
                        c.setQtdRodas(Integer.parseInt(l.entDados("Quantidade de Rodas:")));
                        c.getMotor().setQtdPist(Integer.parseInt(l.entDados("Quantidade de Pistões:")));
                        c.getMotor().setPotencia(Integer.parseInt(l.entDados("Potência do Motor:")));
                        c.setCargaMax(Integer.parseInt(l.entDados("Carga Máxima:")));
                        c.setTara(Integer.parseInt(l.entDados("Tara:")));

                        cargas[numCarga++] = c;
                        String continuar = l.entDados("Deseja cadastrar outro veículo de carga? (SIM/NÃO):");
                        if (!continuar.equalsIgnoreCase("SIM")) {
                            break;
                        }
                    }
                    break;
                case 3:
                    for (Passeio carroDePasseio : passeios) {
                        if (carroDePasseio != null) {
                            carroDePasseio.toString();
                            System.out.println("------------------------------------------------");
                        }
                    }
                    break;
                case 4:
                    for (Carga carroDeCarga : cargas) {
                        if (carroDeCarga != null) {
                            carroDeCarga.toString();
                            System.out.println("------------------------------------------------");
                        }
                    }
                    break;
                case 5:
                    boolean encontrouVeiculoPasseio = false;
                    String placaPasseio = l.entDados("Digite a placa:");
                    for (Passeio carroDePasseio : passeios) {
                        if (carroDePasseio != null && carroDePasseio.getPlaca().equalsIgnoreCase(placaPasseio)) {
                            carroDePasseio.toString();
                            System.out.println("------------------------------------------------");
                            encontrouVeiculoPasseio = true;
                            break;
                        }
                    }

                    if (!encontrouVeiculoPasseio) {
                        System.out.println("Veículo não encontrado.");
                    }
                    break;
                case 6:
                    boolean encontrouVeiculoCarga = false;
                    String placaCarga = l.entDados("Digite a placa:");
                    for (Carga carroDeCarga : cargas) {
                        if (carroDeCarga != null && carroDeCarga.getPlaca().equalsIgnoreCase(placaCarga)) {
                            carroDeCarga.toString();
                            System.out.println("------------------------------------------------");
                            encontrouVeiculoCarga = true;
                            break;
                        }
                    }

                    if (!encontrouVeiculoCarga) {
                        System.out.println("Veículo não encontrado.");
                    }
                    break;
                case 7: System.out.println("Encerrando, obrigada!"); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 7);
    }
}
