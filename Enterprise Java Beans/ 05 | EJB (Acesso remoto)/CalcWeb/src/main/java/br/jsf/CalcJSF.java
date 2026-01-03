package br.jsf;

import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;
import bri.CalcInterface;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

// @author Júlia Cardozo Cavalcante

@Named(value = "jsfCalculadora")
@RequestScoped
public class CalcJSF {

    @jakarta.ejb.EJB
    private CalcInterface ejbCalculadora;

    public CalcJSF() {
    }
    
    public void calcular() {
        try {
            resultadoSoma = ejbCalculadora.somar(valorA, valorB);
            resultadoSubstracao = ejbCalculadora.subtrair(valorA, valorB);
            resultadoMultiplicacao = ejbCalculadora.multiplicar(valorA, valorB);
            resultadoDivisao = ejbCalculadora.dividir(valorA, valorB);
        } catch (ArithmeticException e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, e.getMessage(), null));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao calcular: " + e.getMessage(), null));
        }
    }
    
    public void somar() {
        resultadoSoma = ejbCalculadora.somar(valorA, valorB);
    }
    
    public void subtrair() {
        resultadoSubstracao = ejbCalculadora.subtrair(valorA, valorB);
    }
    
    public void multiplicar() {
        resultadoMultiplicacao = ejbCalculadora.multiplicar(valorA, valorB);
    }
    
    public void dividir() {
        resultadoDivisao = ejbCalculadora.dividir(valorA, valorB);
    }
    
    private double valorA;
    private double valorB;
    private double resultadoSoma;
    private double resultadoSubstracao;
    private double resultadoMultiplicacao;
    private double resultadoDivisao;

    public double getValorA() {
        return valorA;
    }

    public void setValorA(double valorA) {
        this.valorA = valorA;
    }

    public double getValorB() {
        return valorB;
    }

    public void setValorB(double valorB) {
        this.valorB = valorB;
    }

    public double getResultadoSoma() {
        return resultadoSoma;
    }

    public double getResultadoSubstracao() {
        return resultadoSubstracao;
    }

    public double getResultadoMultiplicacao() {
        return resultadoMultiplicacao;
    }

    public double getResultadoDivisao() {
        return resultadoDivisao;
    }
}
