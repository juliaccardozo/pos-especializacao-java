public class Teste {
    public static void main(String[] args) {
        Veiculo carro =  new Veiculo();
        carro.setPlaca("BRA1A01");
        carro.setMarca("Fiat");
        carro.setModelo("Uno");
        carro.setCor("Azul");
        carro.setVelocMax(100f);
        carro.setQtdRodas(4);
        carro.getMotor().setQtdPist(4);
        carro.getMotor().setPotencia(75);

        System.out.println("Veículo 1: ");
        carro.toString();

        Veiculo moto = new Veiculo("BRA2A02", "Honda", "CG 150", "Branca", 160.0f, 2, 1, 15);
        System.out.println("************************************************************");
        System.out.println("Veículo 2: ");
        System.out.println("Placa: " + moto.getPlaca());
        System.out.println("Marca: " + moto.getMarca());
        System.out.println("Modelo: " + moto.getModelo());
        System.out.println("Cor: " + moto.getCor());
        System.out.println("Velocidade Máxima: " + moto.getVelocMax());
        System.out.println("Quantidade de Rodas: " + moto.getQtdRodas());
        System.out.println("Quantidade de Pistões Motor: " + moto.getMotor().getQtdPist());
        System.out.println("Potência Motor: " + moto.getMotor().getPotencia());

        Veiculo moto2 = new Veiculo("BRA3A03", "Honda", "NXR", "Preta", 60f, 2, 1, 20);
        Veiculo onibus = new Veiculo("BRA404", "Volvo", "B9R", "Cinza", 130f, 6, 6, 60);
        Veiculo caminhao = new Veiculo("BRA05A5", "Scania", "R440", "Amarelo", 110f, 10, 6, 100);

        System.out.println("************************************************************");
        System.out.println("Veículo 3: ");
        moto2.toString();
        System.out.println("************************************************************");
        System.out.println("Veículo 4: ");
        onibus.toString();
        System.out.println("************************************************************");
        System.out.println("Veículo 5: ");
        caminhao.toString();
    }
}
