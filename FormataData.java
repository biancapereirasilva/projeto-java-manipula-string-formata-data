package br.com.fiap.main;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class FormataData {
    public static void main(String[] args) {
        LocalDate dataAtual = LocalDate.now();
        LocalDate fimDosTempos = LocalDate.parse("2012-12-21");
        Period tempoBonus = Period.between(fimDosTempos, dataAtual);
        System.out.printf("Desde o fim dos tempos, passaram: %d anos, %d meses e %d dias \n", tempoBonus.getYears(), tempoBonus.getMonths(), tempoBonus.getDays());
        System.out.println(dataAtual);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(dataAtual.format(dtf));
        //formatando data em formato brasileiro e está calculando quanto tempo passaram desde o fim dos tempos, em 2012
    }
}
