import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BDVeiculos {

    private List<Passeio> listaPasseio;
    private List<Carga> listaCarga;

    public BDVeiculos() {
        this.listaPasseio = new ArrayList<Passeio>();
        this.listaCarga = new ArrayList<Carga>();
    }

    public List<Passeio> getListaPasseio() {
        return listaPasseio;
    }

    public List<Carga> getListaCarga() {
        return listaCarga;
    }

    public void adicionarPasseio(Passeio p) throws VeicExistException {
        listaPasseio.add(p);
    }

    public void adicionarCarga(Carga c) throws VeicExistException {
        listaCarga.add(c);
    }

    public Passeio getPasseioPorPlaca(String placa) {
        for (Passeio p : listaPasseio) {
            if (p.getPlaca().equalsIgnoreCase(placa)) {
                return p;
            }
        }
        return null;
    }

    public Carga getCargaPorPlaca(String placa) {
        for (Carga c : listaCarga) {
            if (c.getPlaca().equalsIgnoreCase(placa)) {
                return c;
            }
        }
        return null;
    }

    public void imprimirVeiculosDePasseio() {
        for (Passeio p : listaPasseio) {
            p.toString();
            System.out.println("------------------------------------------------");
        }
    }

    public void imprimirVeiculosDeCarga() {
        for (Carga c : listaCarga) {
            c.toString();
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

    public void excluirVeiculoPasseioPorPlaca(String placaPasseio) {
        Passeio passeio = getPasseioPorPlaca(placaPasseio);
        if (passeio != null) {
            listaPasseio.remove(passeio);
            System.out.println("Veículo excluído com sucesso!");
        } else {
            System.out.println("Veículo não encontrado.");
            System.out.println("------------------------------------------------");
        }
    }

    public void excluirVeiculoCargaPorPlaca(String placaPasseio) {
        Carga carga = getCargaPorPlaca(placaPasseio);
        if (carga != null) {
            listaPasseio.remove(carga);
            System.out.println("Veículo excluído com sucesso!");
        } else {
            System.out.println("Veículo não encontrado.");
            System.out.println("------------------------------------------------");
        }
    }
}