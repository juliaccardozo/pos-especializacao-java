package data;

import exception.VeicExistException;
import model.Carga;
import model.Passeio;

import java.util.ArrayList;
import java.util.List;

public class BDVeiculos {

    private static final BDVeiculos instancia = new BDVeiculos();

    private List<Passeio> listaPasseio;
    private List<Carga> listaCarga;

    private BDVeiculos() {
        this.listaPasseio = new ArrayList<>();
        this.listaCarga = new ArrayList<>();
    }

    public static BDVeiculos getInstance() {
        return instancia;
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

    public void excluirVeiculoCargaPorPlaca(String placaCarga) {
        Carga carga = getCargaPorPlaca(placaCarga);
        if (carga != null) {
            listaCarga.remove(carga);
            System.out.println("Veículo excluído com sucesso!");
        } else {
            System.out.println("Veículo não encontrado.");
            System.out.println("------------------------------------------------");
        }
    }
}