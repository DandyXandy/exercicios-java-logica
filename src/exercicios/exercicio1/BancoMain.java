/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicios.exercicio1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author paomo
 */
public class BancoMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                           CADASTRO NO BANCO, PORFAVOR COMPLETE!
                           1-NOME
                           2-NUMERO DA CONTA
                           3-DESEJA INICIAR COM UM DEPOSITO S/N ?
                           """);
        System.out.println("Nome:");
        String nome = sc.nextLine();
        System.out.println("Numero da Conta: ");
        int conta = sc.nextInt();
        System.out.println("Deseja Iniciar com um deposito S/N");
        char resposta = sc.next().charAt(0);
        float dInicial;
        if (resposta != 'n') {
            System.out.println("Qual valor você quer Depositar?");
            dInicial = sc.nextFloat();
        } else {
            System.out.println("Valor inicial = 0.00");
            dInicial = 0.0f;
        }
        Banco contaBanco = new Banco(conta, nome, dInicial);

        String opcao = "";
        while (!opcao.equals("0")) {
            System.out.println(contaBanco);
            System.out.printf("""
                           Seja bem vindo %s
                          Escolha uma opcao!
                          1-Trocar de nome
                          2-Depositar dinheiro
                          3-Retirar Dinheiro
                          0-Sair
                           """, nome);
            opcao= sc.next();
            switch (opcao) {
                case "1" -> {
                    System.out.println("Escreva seu novo nome : ");
                    sc.nextLine();
                    nome = sc.nextLine();
                    contaBanco.setNomeT(nome);
                    System.out.printf("Nome atualizado! %s%n", nome);
                }
                case "2" -> {
                    System.out.println("Quanto você quer depositar?");
                    double deposito = sc.nextDouble();
                    contaBanco.deposito(deposito);
                    System.out.println("Deposito Realizado com sucesso!: ");
                    System.out.println(contaBanco);
                }
                case "3" -> {
                    System.out.println("Quanto você quer sacar?");
                    int saque = sc.nextInt();
                    if (saque > contaBanco.getSaldo()) {
                        System.out.println("Falta Saldo!");
                    } else {
                        System.out.println("Valor Retirado com Sucesso!");
                        contaBanco.saque(saque);
                    }
                }
                case "0" -> {
                    System.out.println("Saindo!");
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println("Obrigado por usar o Sistema!");
                    System.exit(0);
                }
            }
        }
        sc.close();
    }
}
