package model;

public final class Passeio extends Veiculo implements Calcular {
    private int qtdPassageiros;

    public Passeio() {
        this.qtdPassageiros = 0;
    }

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

    @Override
    public float calcVel(float velocMax) {
        return velocMax * 1000;
    }

    @Override
    public int calcular() {
        return this.getCor().length() + this.getMarca().length() + this.getModelo().length() + this.getPlaca().length();
    }

    @Override
    public String toString() {
        super.toString();
        System.out.println("Qtd. de Passageiros: " + this.getQtdPassageiros());
        System.out.println("Resultado de calcular: " + this.calcular());
        System.out.println("Resultado de calcVel: " + this.calcVel(this.getVelocMax()));

        return null;
    }
}
