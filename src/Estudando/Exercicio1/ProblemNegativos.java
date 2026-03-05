package Estudando.Exercicio1;

import java.util.Scanner;


public class ProblemNegativos {
    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Quantos Numeros você vai digitar? :");
        int n = sc.nextInt();
        while (n<= 0 || n>10){
            System.out.println("Digite um Numero valido porfavor de 0 a 10: ");
            n = sc.nextInt();
        }
        int [] vetor = new int [n];
        
        for (int i=0;i<n;i++){
            System.out.println("Digite um numero");
            vetor[i] = sc.nextInt(); 
           }
            System.out.println("Numeros Negativos");
        for(int i= 0; i<n ;i++){
           if  (vetor[i]<0){
               System.out.println(vetor[i]);
           }
        }
        
    }
    
}
