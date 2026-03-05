/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercicios.exercicio1;

/**
 *
 * @author paomo
 */
public class Banco {
    private int nConta;
    private String nomeT;
    private float deInicial;

    public void setNomeT(String nomeT) {
        this.nomeT = nomeT;
    }

    public Banco(int nConta, String nomeT, float deInicial) {
        this.nConta = nConta;
        this.nomeT = nomeT;
        this.deInicial = deInicial;
    }

    public double getnConta() {
        return nConta;
    }

    public String getNomeT() {
        return nomeT;
    }

    public float getDeInicial() {
        return deInicial;
    }
    
    public void deposito(double deposito) {
        this.deInicial += deposito;
    }

    public double getSaldo() {
    return deInicial;
}
    public void saque(double retiro) {
        this.deInicial -= retiro-5.00;
    }
    public String toString() {
        return "Numero da conta"+":"+getnConta()+","+"Holder: "+getNomeT()+","+" Balance: $"+getDeInicial();
    }
}
