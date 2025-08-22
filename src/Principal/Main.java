package Principal;

import ArrayLinear.MyArrayList;

public class Main {
    public static void main(String[] args) {
        MyArrayList<String> listaDeNomes = new MyArrayList<>();
        listaDeNomes.add("Ana");
        listaDeNomes.add("Matheus");
        listaDeNomes.add("Guilherme");

        System.out.println("Nome índice 1: " + listaDeNomes.get(1)); // Matheus
        listaDeNomes.remove(1);

        System.out.println("Tamanho: " + listaDeNomes.size()); // 2
        System.out.println("Nome índice 1: " + listaDeNomes.get(1)); // Guilherme

        MyArrayList<Integer> listaDeNumeros = new MyArrayList<>();
        listaDeNumeros.add(10);
        listaDeNumeros.add(20);

        System.out.println("Número índice 0: " + listaDeNumeros.get(0)); // 10
    }
}
