package Estudando.Exercicio1;

import java.util.Scanner;

public class ProblemaSoma_Vetor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantos numeros você vai digitar");
        int n = sc.nextInt();
        double[] vect = new double [n];
        
        for (int i = 0; i<n; i++){
            System.out.println("Digite os numeros: ");        
            vect[i] = sc.nextDouble();
            
        }
        double sum= 0.0;
        System.out.println("Valores: ");
        for (int i=0; i<vect.length; i++){
            System.out.println(vect[i]);
             sum+= vect[i];
        }
        System.out.printf("Soma: %.2f",sum);
        double media = sum/vect.length;
        System.out.printf("Media %.2f",media);
    }
    
}
