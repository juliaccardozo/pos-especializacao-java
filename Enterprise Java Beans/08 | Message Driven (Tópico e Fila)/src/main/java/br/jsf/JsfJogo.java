package br.jsf;

import br.ejb.EjbJogo;
import br.ejb.EjbRanking;
import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import java.io.Serializable;
import java.util.List;

@Named(value = "jsfJogo")
@jakarta.faces.view.ViewScoped
public class JsfJogo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Resource(lookup = "java:comp/DefaultJMSConnectionFactory")
    private ConnectionFactory connectionFactory;
    
    @Resource(lookup = "java/Fila")
    private Queue fila;

    @EJB
    private EjbJogo jogoBean;
    @EJB
    private EjbRanking rankingBean;

    private String nome;
    private int resposta;
    private String mensagem;
    private boolean jogoAtivo = false;
    
    public void send() {
        try {
            JMSContext context = connectionFactory.createContext();
            context.createProducer().send(fila, getRankingString());
        } catch (Exception e) {
            System.out.println("ERRO");
            System.out.println(e.getMessage());
        }
    }
    
    private String getRankingString() {
        StringBuilder sb = new StringBuilder();
        List<EjbRanking.JogadorRanking> listaJogadores = rankingBean.getRanking();
        for (EjbRanking.JogadorRanking jogador : listaJogadores) {
        sb.append("Nome: ")
          .append(jogador.getNome())
          .append(", Pontos: ")
          .append(jogador.getPontos())
          .append("\n");
    }
        
        return sb.toString();
    }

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
            boolean novoVencedor = rankingBean.registrarJogador(nome, 1);
            if (novoVencedor) {
                send();
            }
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
