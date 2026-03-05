package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class AbaixoDaMedia {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc= new Scanner(System.in);
        
        
        System.out.println("Quantos elementos vai ter o vetor?");
        int n;
        n= sc.nextInt();
        double [] vect = new double [n];
        double sum=0.0;
        for (int i = 0; i < n; i++) {
            System.out.println("Digite um numero: ");
            vect[i] = sc.nextDouble();
            sum += vect[i];
        }
        double media = sum/n;
        System.out.println("A media é"+media);
        System.out.println("ELEMENTOS ABAIXO DA MEDIA");
        for (int i = 0; i < n; i++) {
            if (vect[i]<media) {
                System.out.printf("%.1f\n",vect[i]);
            }
        }
    }
    
}
