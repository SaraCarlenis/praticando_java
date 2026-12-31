package br.com.praticando.java.hora_da_pratica;

import java.util.ArrayList;
import java.util.Collections;

public class MainTitulo {
    static void main(String[] args) {
        ArrayList<Titulo> listaTitulos = new ArrayList<>();
        listaTitulos.add(new Titulo("Maria"));
        listaTitulos.add(new Titulo("Amarelo"));
        listaTitulos.add(new Titulo("Ordenar"));
        listaTitulos.add(new Titulo("Cordinar"));
        listaTitulos.add(new Titulo("Devagar"));
        listaTitulos.add(new Titulo("Geral"));
        listaTitulos.add(new Titulo("Belgica"));
        listaTitulos.add(new Titulo("Lua"));

        Collections.sort(listaTitulos);

        for (Titulo titulo : listaTitulos) {
            System.out.println(titulo.nome);
        }
    }
}
