package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class MediaPares {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc= new Scanner(System.in);
        
        int n, somapares= 0, npares=0;
        double mediapares;
        System.out.println("Quantos elementos vai ter no vetor? ");
        n = sc.nextInt();
        int [] vect = new int [n];
        for (int i = 0; i < n; i++) {
            System.out.println("Digite um numero: ");
            vect[i] = sc.nextInt();
            
        }
        System.out.println("");
        for (int i = 0; i < n; i++) {
            if (vect[i]% 2==0) {
               somapares= somapares+ vect[i];
               npares++;
            }
        }
            if (npares==0) {
                System.out.println("Nenhum numero Par");
        } else{
                mediapares= (double)somapares/npares;
                 System.out.printf("Media dos pares= %.2f",mediapares);
            }      
        
     sc.close();  
    }
    
}
