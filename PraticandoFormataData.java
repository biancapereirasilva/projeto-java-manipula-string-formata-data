package br.com.fiap.main;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class PraticandoFormataData {
    public static void main(String[] args){
        LocalDate torresGemeas = LocalDate.parse("2001-09-11");
        LocalDate acidenteMariana = LocalDate.parse("2015-11-05");
        Period tempoBonus = Period.between(torresGemeas,acidenteMariana);
        System.out.printf("O acidente de Mariana aconteceu %d anos, %d meses e %d dias após o 11 de setembro.\n", tempoBonus.getYears(), tempoBonus.getMonths(), tempoBonus.getDays());
        System.out.println(acidenteMariana);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(acidenteMariana.format(dtf));
    }
}
