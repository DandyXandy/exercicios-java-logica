package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class NumerosPares {
   public static void main(String[] args) {
     Locale.setDefault(Locale.US);
     Scanner sc=  new Scanner(System.in);
       System.out.println("Quantos Numeros você vai digitar?: ");
       int n = sc.nextInt();
       int [] vect= new int[n];
       for (int i = 0; i < n; i++) {
           System.out.println("Digite um numero:");
           vect[i]= sc.nextInt();
           
       }
       System.out.println("Numeros Pares: ");
       int pares= 0;
       for (int i = 0; i < n; i++) {
           if (vect[i]% 2==0){
               System.out.println(vect[i]+ " ");
               pares++;
           }
       }
       System.out.println("Quantitade de pares: "+pares);
    }
    
}
