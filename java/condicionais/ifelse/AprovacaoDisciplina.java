package br.com.praticando.java.condicionais.ifelse;

import java.util.Scanner;

public class AprovacaoDisciplina {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("**********  Boletim Escolar Mercurio **********");
        System.out.println("*******  Seja Bemvindo ao site da escola *******");
        System.out.println("Por favor informe seu nome e sobrenome: ");
        String nomeCompleto = leia.nextLine();
        System.out.println("****** Por favor informe a nota do primeiro semestre: ******");
        double nota1 = leia.nextDouble();
        System.out.println("****** Por favor informe a nota do segundo semestre: ******");
        double nota2 = leia.nextDouble();
        System.out.println("****** Por favor informe a nota do terceiro semestre: ******");
        double nota3 = leia.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;

        if(media >= 7.0){
            System.out.printf("Parabens, %s! Você foi aprovado com: %.2f\n", nomeCompleto, media);
        } else if (media >= 5.0) {
            System.out.printf("%s, está de recuperação com: %.2f.\n", nomeCompleto, media);
        }else {
            System.out.printf("%s, está reprovado com: %.2f.\n", nomeCompleto, media);
        }

    leia.close();
    }
}
