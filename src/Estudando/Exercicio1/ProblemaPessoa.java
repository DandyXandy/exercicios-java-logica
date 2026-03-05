package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class ProblemaPessoa {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantas pessoas serão digitadas?: ");
        byte n = sc.nextByte();
        Pessoa [] vect = new Pessoa[n];
        for (int i=0; i<n;i++){
            System.out.println("Dados da "+ (i+1));
            sc.nextLine();
            System.out.println("Nome: ");
            String nome = sc.nextLine();
            System.out.println("Idade: ");
            byte idade = sc.nextByte();
            System.out.println("Altura: ");
            double altura = sc.nextDouble();
            vect[i] = new Pessoa(nome,idade,altura);
        }
        
        for (int i= 0; i<n; i++){
            System.out.println("Dados da pessoa nr0: "+ (i+1));
            System.out.println("Nome: "+vect[i].getNome());
            System.out.println("Idade: "+vect[i].getIdade());
            System.out.println("Altura: "+vect[i].getAltura());
        }
        
        double somaAltura= 0.0;
        for (int i = 0; i<n;i++){
            somaAltura += vect[i].getAltura();
        }
        double mediaAltura = somaAltura/n;
        System.out.printf("%nAltura media: %.2f%n",mediaAltura);
        
        int contMenores= 0;
        for (int i = 0; i < n; i++) {
            if(vect[i].getIdade()<16){
                contMenores++;
            }
        }
        double porcentagem = ((double) contMenores/n)*100.0;
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n",porcentagem);
        
        for (int i = 0; i < n; i++) {
            if(vect[i].getIdade()<16){
                System.out.println(vect[i].getNome());
    }
        }
        sc.close();
}
}