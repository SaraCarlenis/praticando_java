package br.com.praticando.java.lacosforewhile;

import java.util.Scanner;

public class SomaNumerosPares {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite um número de (1 a 1000): ");

        if (!leia.hasNextInt()) { //pergunta: “o próximo valor que o usuário digitou é um número inteiro?
            System.out.println("Você não digitou um número válido. Tente novamente!");
            return;
        }

        int numeroDigitado = leia.nextInt();

        if (numeroDigitado < 1 || numeroDigitado > 1000) {
            System.out.println("O número deve estar entre 1 e 1000. Tente novamente!");
            return;
        }

        int soma = 0;

        for (int i = 0; i <= numeroDigitado; i++) {
            if(i % 2 == 0){
                System.out.println("Os números pares são: " + i); //Mostra todos os números inteiros
                soma += i;
            }
        }
        System.out.println("A soma dos números pares é: " + soma);
        leia.close();
    }
}
