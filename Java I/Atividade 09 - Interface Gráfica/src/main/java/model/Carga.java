package model;

public final class Carga extends Veiculo implements Calcular {
    private int cargaMax;
    private int tara;

    public Carga() {
        this.cargaMax = 0;
        this.tara = 0;
    }

    public int getCargaMax() {
        return cargaMax;
    }

    public final void setCargaMax(int cargaMax) {
        this.cargaMax = cargaMax;
    }

    public int getTara() {
        return tara;
    }

    public final void setTara(int tara) {
        this.tara = tara;
    }

    @Override
    public float calcVel(float velocMax) {
        return velocMax * 100000;
    }

    @Override
    public int calcular() {
        return (int) (this.getQtdRodas() + this.getVelocMax() + this.getMotor().getPotencia() + this.getMotor().getQtdPist() + this.getCargaMax() + this.tara);
    }

    @Override
    public String toString() {
        super.toString();
        System.out.println("model.Carga Máxima: " + this.getCargaMax());
        System.out.println("Tara: " + this.getTara());
        System.out.println("Resultado de calcular: " + this.calcular());
        System.out.println("Resultado de calcVel: " + this.calcVel(this.getVelocMax()));

        return null;
    }
}
