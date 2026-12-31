package br.com.praticando.java.hora_da_pratica;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListaNomes {
    static void main(String[] args) {

        List<String> listaDeNomes = new ArrayList<>();
        listaDeNomes.add("Joao");
        listaDeNomes.add("Maria");
        listaDeNomes.add("Pedro");
        listaDeNomes.add("Antonio");
        System.out.println(listaDeNomes);

        listaDeNomes = new LinkedList<>();
        listaDeNomes.add("Mauritania");
        listaDeNomes.add("Merlinasi");
        listaDeNomes.add("Juliana");

        System.out.println(listaDeNomes);

    }
}
