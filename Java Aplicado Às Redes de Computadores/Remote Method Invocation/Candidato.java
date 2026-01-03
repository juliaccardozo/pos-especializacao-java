package local.redes;

// @author Júlia Cardozo
import java.io.Serializable;

public class Candidato implements Serializable {
    private String nome;
    private int numero;
    private int votos;

    public Candidato(String nome, int numero) {
        this.nome = nome;
        this.numero = numero;
        this.votos = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getVotos() {
        return votos;
    }

    public void adicionarVotos(int quantidade) {
        this.votos += quantidade;
    }

    @Override
    public String toString() {
        return nome + " (" + numero + ") - " + votos + " votos";
    }
}
