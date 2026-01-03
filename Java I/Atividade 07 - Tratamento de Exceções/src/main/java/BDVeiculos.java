public class BDVeiculos {

    private Passeio[] listaPasseio;
    private Carga[] listaCarga;
    private int numPasseio = 0;
    private int numCarga = 0;

    public BDVeiculos() {
        this.listaPasseio = new Passeio[5];
        this.listaCarga = new Carga[5];
    }

    public Passeio[] getListaPasseio() {
        return listaPasseio;
    }

    public Carga[] getListaCarga() {
        return listaCarga;
    }

    public int getNumPasseio() {
        return numPasseio;
    }

    public int getNumCarga() {
        return numCarga;
    }

    public void adicionarPasseio(Passeio p) throws VeicExistException {
        listaPasseio[numPasseio++] = p;
    }

    public void adicionarCarga(Carga c) throws VeicExistException {
        listaCarga[numCarga++] = c;
    }

    public Passeio getPasseioPorPlaca(String placa) {
        for (int i = 0; i < numPasseio; i++) {
            if (listaPasseio[i].getPlaca().equalsIgnoreCase(placa)) {
                return listaPasseio[i];
            }
        }
        return null;
    }

    public Carga getCargaPorPlaca(String placa) {
        for (int i = 0; i < numCarga; i++) {
            if (listaCarga[i].getPlaca().equalsIgnoreCase(placa)) {
                return listaCarga[i];
            }
        }
        return null;
    }

    public void imprimirVeiculosDePasseio() {
        for (int i = 0; i < numPasseio; i++) {
            listaPasseio[i].toString();
            System.out.println("------------------------------------------------");
        }
    }

    public void imprimirVeiculosDeCarga() {
        for (int i = 0; i < numCarga; i++) {
            listaCarga[i].toString();
            System.out.println("------------------------------------------------");
        }
    }

    public void buscarVeiculoPasseioPorPlaca(String placaPasseio) {
        Passeio passeio = getPasseioPorPlaca(placaPasseio);
        if (passeio != null) {
            passeio.toString();
            System.out.println("------------------------------------------------");
        } else {
            System.out.println("Veículo não encontrado.");
            System.out.println("------------------------------------------------");
        }
    }

    public void buscarVeiculoCargaPorPlaca(String placaCarga) {
        Carga carga = getCargaPorPlaca(placaCarga);
        if (carga != null) {
            carga.toString();
            System.out.println("------------------------------------------------");
        } else {
            System.out.println("Veículo não encontrado.");
            System.out.println("------------------------------------------------");
        }
    }
}