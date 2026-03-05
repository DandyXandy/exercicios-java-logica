package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class SomaVectores {
    public static void main(String[] args) {
       Locale.setDefault(Locale.US);
       Scanner sc = new Scanner(System.in);
        
       int n;
        System.out.println("Quantos numeros você vai digitar?: ");
        n  = sc.nextInt();
        
        int [] a = new int[n];
        int [] b = new int[n];
        int [] c = new int[n];
        
            System.out.println("Digite os valores do Vetor A: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            
        }
            System.out.println("Digite os valores do Vetor B: ");
        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
            
        }
            System.out.println("Digite os valores do Vetor C: ");
        for (int i = 0; i < n; i++) {
            c[i] = a[i]+b[i];
            System.out.println("VETOR RESULTANTE: "+c[i]);
        }
        System.out.println("");
    }
    
}
