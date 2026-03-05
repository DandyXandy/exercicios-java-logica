package Estudando;

import java.util.Scanner;

public class Aplicando {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Escreva o numero de pessoas que vc quer anotar o nome:");
        int n = sc.nextInt();
        sc.nextLine();
        String [] vec= new String[n];
        
        for (int i = 0; i<n;i++){
            System.out.println(" Digite o Nome da Pessoa "+  (i+1)+":");
        vec[i] = sc.nextLine();
        }
        System.out.println("\n ----Lista de nomes---");
        for (int i=0; i<vec.length; i++){
            System.out.println("Pessoa" + (i+1)+":"+ vec[i]);
        }
    }
    
}
