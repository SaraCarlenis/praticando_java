package br.com.praticando.java.hora_da_pratica;

//Crie uma lista de números inteiros e utilize o metodo CollectionsEstudos.sort para ordená-la em ordem crescente.
// Em seguida, imprima a lista orddaena

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsEstudos {
    public static void main(String[] args) {
        ArrayList<Integer> listanumeros = new ArrayList<Integer>();

        listanumeros.add(1);
        listanumeros.add(5);
        listanumeros.add(10);
        listanumeros.add(4);
        listanumeros.add(8);
        listanumeros.add(2);
        listanumeros.add(7);
        listanumeros.add(6);

        System.out.println("Lista de números não ordenada: " + listanumeros);

        Collections.sort(listanumeros);

        System.out.println("Lista de números ordenada: " + listanumeros);


    }

}
