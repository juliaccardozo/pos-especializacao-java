package br.ejb;

import jakarta.ejb.Singleton;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Singleton
@LocalBean
public class EjbRanking {
    private final List<JogadorRanking> ranking = new ArrayList<>();

    @Lock(LockType.WRITE)
    public void registrarJogador(String nome, int pontos) {
        JogadorRanking jogadorExistente = ranking.stream()
            .filter(j -> j.getNome().equalsIgnoreCase(nome))
            .findFirst()
            .orElse(null);

        if (jogadorExistente != null) {
            jogadorExistente.incrementarPontos(pontos);
        } else {
            ranking.add(new JogadorRanking(nome, pontos));
        }

        ranking.sort(Comparator.comparingInt(JogadorRanking::getPontos).reversed());
    }

    @Lock(LockType.READ)
    public List<JogadorRanking> getRanking() {
        return ranking;
    }

    public static class JogadorRanking {
        private String nome;
        private int pontos;

        public JogadorRanking(String nome, int pontos) {
            this.nome = nome;
            this.pontos = pontos;
        }

        public String getNome() {
            return nome;
        }

        public int getPontos() {
            return pontos;
        }

        public void incrementarPontos(int pts) {
            this.pontos += pts;
        }
    }
}
