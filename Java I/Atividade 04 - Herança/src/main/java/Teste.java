public class Teste {
    public static void main(String[] args) {
        Passeio[] passeios = new Passeio[5];
        Carga[] cargas = new Carga[5];

        passeios[0] = new Passeio();
        passeios[0].setPlaca("ABC-1234");
        passeios[0].setMarca("Fiat");
        passeios[0].setModelo("Uno");
        passeios[0].setCor("Branco");
        passeios[0].setVelocMax(100);
        passeios[0].setQtdRodas(4);
        passeios[0].getMotor().setQtdPist(4);
        passeios[0].getMotor().setPotencia(100);
        passeios[0].setQtdPassageiros(5);

        System.out.println("Veículo Passeio 0: ");
        System.out.println("Placa: " + passeios[0].getPlaca());
        System.out.println("Marca: " + passeios[0].getMarca());
        System.out.println("Modelo: " + passeios[0].getModelo());
        System.out.println("Cor: " + passeios[0].getCor());
        System.out.println("Velocidade Máxima: " + passeios[0].getVelocMax());
        System.out.println("Quantidade de Rodas: " + passeios[0].getQtdRodas());
        System.out.println("Quantidade de Pistões Motor: " + passeios[0].getMotor().getQtdPist());
        System.out.println("Potência Motor: " + passeios[0].getMotor().getPotencia());
        System.out.println("Quantidade de Passageiros: " + passeios[0].getQtdPassageiros());
        System.out.println("Velocidade de Passeio m/h: " + passeios[0].calcVel(passeios[0].getVelocMax()) + " m/h");
        System.out.println("********************************************");

        for(int i = 1; i < 5; i++) {
            passeios[i] = new Passeio();
            passeios[i].setPlaca("XYZ-000" + i);
            passeios[i].setMarca("Passeio " + i);
            passeios[i].setModelo("Passeio " + i);
            passeios[i].setCor("Passeio " + i);
            passeios[i].setVelocMax(100 + i);
            passeios[i].setQtdRodas(4);
            passeios[i].getMotor().setQtdPist(4);
            passeios[i].getMotor().setPotencia(100 + i);
            passeios[i].setQtdPassageiros(2 + i);

            System.out.println("Veículo Passeio " + i + ": ");
            System.out.println("Placa: " + passeios[i].getPlaca());
            System.out.println("Marca: " + passeios[i].getMarca());
            System.out.println("Modelo: " + passeios[i].getModelo());
            System.out.println("Cor: " + passeios[i].getCor());
            System.out.println("Velocidade Máxima: " + passeios[i].getVelocMax());
            System.out.println("Quantidade de Rodas: " + passeios[i].getQtdRodas());
            System.out.println("Quantidade de Pistões Motor: " + passeios[i].getMotor().getQtdPist());
            System.out.println("Potência Motor: " + passeios[i].getMotor().getPotencia());
            System.out.println("Quantidade de Passageiros: " + passeios[i].getQtdPassageiros());
            System.out.println("Velocidade de Passeio m/h: " + passeios[i].calcVel(passeios[i].getVelocMax()) + " m/h");
            System.out.println("********************************************");
        }
        System.out.println();

        cargas[0] = new Carga();
        cargas[0].setPlaca("DEF-5678");
        cargas[0].setMarca("Scania");
        cargas[0].setModelo("Linha P");
        cargas[0].setCor("Amarelo");
        cargas[0].setVelocMax(110);
        cargas[0].setQtdRodas(8);
        cargas[0].getMotor().setQtdPist(6);
        cargas[0].getMotor().setPotencia(300);
        cargas[0].setCargaMax(15000);
        cargas[0].setTara(5000);

        System.out.println("Veículo Carga 0: ");
        System.out.println("Placa: " + cargas[0].getPlaca());
        System.out.println("Marca: " + cargas[0].getMarca());
        System.out.println("Modelo: " + cargas[0].getModelo());
        System.out.println("Cor: " + cargas[0].getCor());
        System.out.println("Velocidade Máxima: " + cargas[0].getVelocMax());
        System.out.println("Quantidade de Rodas: " + cargas[0].getQtdRodas());
        System.out.println("Quantidade de Pistões Motor: " + cargas[0].getMotor().getQtdPist());
        System.out.println("Potência Motor: " + cargas[0].getMotor().getPotencia());
        System.out.println("Carga Máxima: " + cargas[0].getCargaMax());
        System.out.println("Tara: " + cargas[0].getTara());
        System.out.println("Velocidade de Carga cm/h: " + cargas[0].calcVel(cargas[0].getVelocMax()) + " cm/h");
        System.out.println("********************************************");

        for (int i = 1; i < 5; i++) {
            cargas[i] = new Carga();
            cargas[i].setPlaca("JKL-000" + i);
            cargas[i].setMarca("Carga" + i);
            cargas[i].setModelo("Carga" + i);
            cargas[i].setCor("Carga" + i);
            cargas[i].setVelocMax(85 + i);
            cargas[i].setQtdRodas(6 + i);
            cargas[i].getMotor().setQtdPist(6);
            cargas[i].getMotor().setPotencia(200 + i);
            cargas[i].setCargaMax(10000 + i);
            cargas[i].setTara(4000 + i);

            System.out.println("Veículo Carga " + i + ": ");
            System.out.println("Placa: " + cargas[i].getPlaca());
            System.out.println("Marca: " + cargas[i].getMarca());
            System.out.println("Modelo: " + cargas[i].getModelo());
            System.out.println("Cor: " + cargas[i].getCor());
            System.out.println("Velocidade Máxima: " + cargas[i].getVelocMax());
            System.out.println("Quantidade de Rodas: " + cargas[i].getQtdRodas());
            System.out.println("Quantidade de Pistões Motor: " + cargas[i].getMotor().getQtdPist());
            System.out.println("Potência Motor: " + cargas[i].getMotor().getPotencia());
            System.out.println("Carga Máxima: " + cargas[i].getCargaMax());
            System.out.println("Tara: " + cargas[i].getTara());
            System.out.println("Velocidade de Carga cm/h: " + cargas[i].calcVel(cargas[i].getVelocMax()) + " cm/h");
            System.out.println("********************************************");
        }
    }
}
