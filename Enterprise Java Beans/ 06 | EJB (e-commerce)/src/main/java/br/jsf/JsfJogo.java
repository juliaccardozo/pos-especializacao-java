package br.jsf;

import br.ejb.EjbJogo;
import br.ejb.EjbRanking;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;

@Named(value = "jsfJogo")
@SessionScoped
public class JsfJogo implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private EjbJogo jogoBean;
    @EJB
    private EjbRanking rankingBean;

    private String nome;
    private int resposta;
    private String mensagem;
    private boolean jogoAtivo = false;

    public void iniciarJogo() {
        jogoBean.setNome(nome);
        jogoBean.gerarNumeros();
        jogoAtivo = true;
        mensagem = null;
    }

    public void verificar() {
        boolean acertou = jogoBean.verificarResposta(resposta);

        if(acertou) {
            mensagem = "✅ Acertou!";
            rankingBean.registrarJogador(nome, 1);
            jogoAtivo = false;
        } else {
            mensagem = "❌ Errou!";
            jogoAtivo = false;
        }

        resposta = 0;
    }

    public boolean isJogoAtivo() {
        return jogoAtivo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumero1() {
        return jogoBean.getNumero1();
    }

    public int getNumero2() {
        return jogoBean.getNumero2();
    }

    public int getResposta() {
        return resposta;
    }

    public void setResposta(int resposta) {
        this.resposta = resposta;
    }

    public String getMensagem() {
        return mensagem;
    }

    public List<EjbRanking.JogadorRanking> getRanking() {
        return rankingBean.getRanking();
    }
}
