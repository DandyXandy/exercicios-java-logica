package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class MaiorPosicao {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Quantos numeros você vai digitar?: ");
        int n  = sc.nextInt();
        int [] vect = new int[n];
        
        for (int i = 0; i < n; i++) {
            System.out.println("Adicione os valores Começando do:°"+(i)+"");
            vect[i]= sc.nextInt();
        }
        
        double maior = vect[0];
        int posicaoMaior= 0;
        
        for (int i = 1; i < n; i++) {
            if (vect[i]>maior){
                maior= vect[i];
                posicaoMaior=i;
            }
        }
            System.out.printf("%nMaior Valor = %.1f%n",maior);
            System.out.println("Posicao do maior valor: "+posicaoMaior);
            sc.close();
        
        
    }
    
}
