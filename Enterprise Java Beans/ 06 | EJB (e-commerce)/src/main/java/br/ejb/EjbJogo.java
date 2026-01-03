package br.ejb;

import jakarta.ejb.Stateful;
import jakarta.ejb.LocalBean;
import java.util.Random;

@Stateful
@LocalBean
public class EjbJogo {

    private String nome;
    private int pontos;
    private int numero1;
    private int numero2;
    private Random random = new Random();

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int getPontos() {
        return pontos;
    }

    public int getNumero1() {
        return numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void gerarNumeros() {
        this.numero1 = random.nextInt(50);
        this.numero2 = random.nextInt(50);
    }

    public boolean verificarResposta(int resposta) {
        if (resposta == (numero1 + numero2)) {
            pontos++;
            return true;
        }
        return false;
    }

    public void zerarPontos() {
        this.pontos = 0;
    }
    
}
