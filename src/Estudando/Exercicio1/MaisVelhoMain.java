package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class MaisVelhoMain {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int n, maioridade,posicaomaior;
       
        System.out.println("Quantas pessoas você vai digitar?");
        n= sc.nextInt();
         String [] nome = new String[n];
         byte [] idades = new byte[n];
         
         
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.println("Nome: ");
            nome[i] = sc.nextLine();
            System.out.println("Idade: ");
            idades[i] = sc.nextByte();
            
        }
        maioridade = idades [0];
        posicaomaior= 0;
        
        for (int i = 0; i < n; i++) {
            if (idades[i]>maioridade) {
                maioridade = idades[i];
                posicaomaior = i;
                
            }
            
        }
        System.out.printf("Pessoa mais Velha: %s\n", nome[posicaomaior]);
    }
    
}
