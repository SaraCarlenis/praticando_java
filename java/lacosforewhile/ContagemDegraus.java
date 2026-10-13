package br.com.praticando.java.lacosforewhile;

import java.util.Scanner;

public class ContagemDegraus {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite a quantidade de degraus:");
        int quantidadeDegraus = leia.nextInt();

        for (int i = 0; i <= quantidadeDegraus; i++){
            System.out.println("Subindo o degrau " + i);
        }

        System.out.println("Você chegou ao topo!");
        leia.close();
    }

}
