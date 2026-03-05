package Estudando.Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class DadosPessoas {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int n, qthomens, qtmulheres;
        double maiorAltura, menorAltura, alturafemMedia, alturafemtotal;

        System.out.println("Quantas pessoas serão digitadas? ");
        n = sc.nextInt();
        double[] altura = new double[n];
        char[] genero = new char[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.println("Altura da " + (i + 1) + "a pessoa");
            altura[i] = sc.nextDouble();
            System.out.println("Genero da " + (i + 1) + "a pessoa");
            genero[i] = sc.next().charAt(0);

        }
        maiorAltura = altura[0];
        menorAltura = altura[0];
        for (int i = 0; i < n; i++) {
            if (altura[i] > maiorAltura) {
                maiorAltura = altura[i];
            }
            if (altura[i] < menorAltura) {
                menorAltura = altura[i];
            }
        }

        qthomens = 0;
        qtmulheres = 0;
        alturafemtotal = 0;
        for (int i = 0; i < n; i++) {
            if (genero[i] == 'M') {
                qthomens++;
            } else {
                qtmulheres++;
                alturafemtotal = alturafemtotal+altura[i];
            }

        }

        alturafemMedia= alturafemtotal/ qtmulheres;
         
        System.out.printf("Menor altura = %.2f\n",menorAltura);
        System.out.printf("Maior Altura = %.2f\n", maiorAltura);
        System.out.printf("Media das alturas das mulheres = %.2f\n", alturafemMedia);
        System.out.printf("Numero de homens = %d\n",qthomens);
        sc.close();
    }

}
