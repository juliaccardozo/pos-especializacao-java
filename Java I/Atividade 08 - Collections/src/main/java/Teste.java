public class Teste {
    public static void main(String[] args) throws VeicExistException {
        int opcao;
        BDVeiculos banco = new BDVeiculos();
        Leitura l = new Leitura();

        do {
            System.out.println("Sistema de Gestão de Veículos - Menu Inicial");
            System.out.println("1. Cadastrar Veículo de Passeio");
            System.out.println("2. Cadastrar Veículo de Carga");
            System.out.println("3. Imprimir Todos os Veículos de Passeio");
            System.out.println("4. Imprimir Todos os Veículos de Carga");
            System.out.println("5. Imprimir Veículo de Passeio pela Placa");
            System.out.println("6. Imprimir Veículo de Carga pela Placa");
            System.out.println("7. Excluir Veículo de Passeio pela Placa");
            System.out.println("8. Excluir Veículo de Carga pela Placa");
            System.out.println("9. Sair do Sistema");
            opcao = Integer.parseInt(l.entDados("Entrada de dados, selecione um:"));

            switch (opcao) {
                case 1:
                    while (true) {
                        Passeio p = new Passeio();

                        String placa = l.entDados("Placa:");
                        boolean isPlacaPasseioDuplicada = false;
                        for (Passeio carroDePasseio : banco.getListaPasseio()) {
                            try {
                                if (carroDePasseio != null && carroDePasseio.getPlaca().equalsIgnoreCase(placa)) {
                                    isPlacaPasseioDuplicada = true;
                                    throw new VeicExistException();
                                }
                            } catch (VeicExistException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        for (Carga carroDeCarga : banco.getListaCarga()) {
                            try {

                                if (carroDeCarga != null && carroDeCarga.getPlaca().equalsIgnoreCase(placa)) {
                                    isPlacaPasseioDuplicada = true;
                                    throw new VeicExistException();
                                }
                            } catch (VeicExistException e) {
                                System.out.println(e.getMessage());
                            }
                        }

                        if (isPlacaPasseioDuplicada) {
                            break;
                        }

                        p.setPlaca(placa);
                        p.setMarca(l.entDados("Marca:"));
                        p.setModelo(l.entDados("Modelo:"));
                        p.setCor(l.entDados("Cor:"));
                        p.setVelocMax(Float.parseFloat(l.entDados("Velocidade Máxima:")));
                        try {
                            if (p.getVelocMax() < 80 || p.getVelocMax() > 110) {
                                throw new  VelocException();
                            }
                        } catch (VelocException e) {
                            System.out.println(e.getMessage());
                            p.setVelocMax(100);
                        }
                        p.setQtdRodas(Integer.parseInt(l.entDados("Quantidade de Rodas:")));
                        p.getMotor().setQtdPist(Integer.parseInt(l.entDados("Quantidade de Pistões:")));
                        p.getMotor().setPotencia(Integer.parseInt(l.entDados("Potência do Motor:")));
                        p.setQtdPassageiros(Integer.parseInt(l.entDados("Quantidade de Passageiros:")));

                        banco.adicionarPasseio(p);
                        String continuar = l.entDados("Deseja cadastrar outro veículo de passeio? (SIM/NÃO):");
                        if (!continuar.equalsIgnoreCase("SIM")) {
                            break;
                        }
                    }
                    break;
                case 2:
                    while (true) {
                        Carga c = new Carga();

                        String placa = l.entDados("Placa:");
                        boolean isPlacaCargaDuplicada = false;
                        for (Carga carroDeCarga : banco.getListaCarga()) {
                            try {
                                if (carroDeCarga != null && carroDeCarga.getPlaca().equalsIgnoreCase(placa)) {
                                    isPlacaCargaDuplicada = true;
                                    throw new VeicExistException();
                                }
                            } catch (VeicExistException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                        for (Passeio carroDePasseio : banco.getListaPasseio()) {
                            try {
                                if (carroDePasseio != null && carroDePasseio.getPlaca().equalsIgnoreCase(placa)) {
                                    isPlacaCargaDuplicada = true;
                                    throw new VeicExistException();
                                }
                            } catch (VeicExistException e) {
                                System.out.println(e.getMessage());
                            }
                        }

                        if (isPlacaCargaDuplicada) {
                            break;
                        }

                        c.setPlaca(placa);
                        c.setMarca(l.entDados("Marca:"));
                        c.setModelo(l.entDados("Modelo:"));
                        c.setCor(l.entDados("Cor:"));
                        c.setVelocMax(Float.parseFloat(l.entDados("Velocidade Máxima:")));
                        try {
                            if (c.getVelocMax() < 80 || c.getVelocMax() > 110) {
                                throw new  VelocException();
                            }
                        } catch (VelocException e) {
                            System.out.println(e.getMessage());
                            c.setVelocMax(90);
                        }
                        c.setQtdRodas(Integer.parseInt(l.entDados("Quantidade de Rodas:")));
                        c.getMotor().setQtdPist(Integer.parseInt(l.entDados("Quantidade de Pistões:")));
                        c.getMotor().setPotencia(Integer.parseInt(l.entDados("Potência do Motor:")));
                        c.setCargaMax(Integer.parseInt(l.entDados("Carga Máxima:")));
                        c.setTara(Integer.parseInt(l.entDados("Tara:")));

                        banco.adicionarCarga(c);
                        String continuar = l.entDados("Deseja cadastrar outro veículo de carga? (SIM/NÃO):");
                        if (!continuar.equalsIgnoreCase("SIM")) {
                            break;
                        }
                    }
                    break;
                case 3:
                    banco.imprimirVeiculosDePasseio();
                    break;
                case 4:
                    banco.imprimirVeiculosDeCarga();
                    break;
                case 5:
                    String placaPasseio = l.entDados("Digite a placa:");
                    banco.buscarVeiculoPasseioPorPlaca(placaPasseio);
                    break;
                case 6:
                    String placaCarga = l.entDados("Digite a placa:");
                    banco.buscarVeiculoCargaPorPlaca(placaCarga);
                    break;
                case 7:
                    String placaP = l.entDados("Digite a placa:");
                    banco.excluirVeiculoPasseioPorPlaca(placaP);
                    break;
                case 8:
                    String placaC = l.entDados("Digite a placa:");
                    banco.excluirVeiculoCargaPorPlaca(placaC);
                    break;
                case 9: System.out.println("Encerrando, obrigada!"); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 9);
    }
}
