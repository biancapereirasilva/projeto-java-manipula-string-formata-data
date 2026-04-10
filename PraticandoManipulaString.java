package br.com.fiap.main;

import java.util.Scanner;

public class PraticandoManipulaString {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite uma frase: ");
        String frase = scan.nextLine();
        System.out.println("Frase: " + frase);
        System.out.println(frase.length());
        //exibe quantidade de caracteres
        System.out.println(frase.toUpperCase());
        //deixa a frase em letra maíuscula
        System.out.println("Digite uma palavra que possui na frase: ");
        String primeiraPalavra = scan.nextLine();
        System.out.println("Digite uma palavra que não possui na frase: ");
        String segundaPalavra = scan.nextLine();
        String fraseAlterada = frase.replaceAll("(?i)" + primeiraPalavra,segundaPalavra);
        System.out.println(fraseAlterada);
        System.out.println(fraseAlterada.length());
    }
}
