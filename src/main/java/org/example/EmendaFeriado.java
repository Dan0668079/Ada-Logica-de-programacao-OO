package org.example;
// Dado um feriado, se tiver ementa (terça ou quinta-feira), vamos planejar uma viagem.
//DESAFIO
//Calcular quantos dias, dias uteis (seg a sex) e semanas faltam do dia de hoje até a data da viagem


import java.time.DayOfWeek; // dia da semana (segunda, terça...).
import java.time.LocalDate; // representa as datas
import java.time.temporal.ChronoUnit; // calcular diferença entre datas.
import java.util.Scanner; // er a entrada do usuário.

public class EmendaFeriado {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do usuário
        System.out.println("Digite a data do feriado no formato AAAA-MM-DD:");
        String entrada = scanner.nextLine(); // ler o que o usuário digitou

        // LocalDate.parse(entrada) transforma o texto digitado em uma data.
        LocalDate feriado = LocalDate.parse(entrada);
        System.out.println("data: "+ feriado);


        // Descobrir o dia da semana do feriado
        DayOfWeek diaSemana = feriado.getDayOfWeek();
        System.out.println("dia-da-semana: " +diaSemana);

        // Verifica se tem emenda (terça ou quinta)
        if(diaSemana == DayOfWeek.TUESDAY || diaSemana == DayOfWeek.THURSDAY) {
            System.out.println("O feriado tem emenda! Vamos planejar a viagem.");

            LocalDate hoje = LocalDate.now();

            // Quantos dias faltam (de hoje até o feriado)
            long diasRestantes = ChronoUnit.DAYS.between(hoje, feriado);

            // Contar dias úteis (segunda a sexta)

            long diasUteis = 0;
            for (LocalDate data = hoje.plusDays(1); !data.isAfter(feriado); data = data.plusDays(1)){
                DayOfWeek d = data.getDayOfWeek();
                if (d != DayOfWeek.SATURDAY && d != DayOfWeek.SUNDAY){
                    diasUteis++;
                }
            }

            // Quantas semanas faltam
            long semanasRestantes = diasRestantes / 7;

            // Saída dos resultados
            System.out.println("Faltam " + diasRestantes + " dias para a viagem.");
            System.out.println("Faltam " + diasUteis + " dias úteis para a viagem.");
            System.out.println("Faltam " + semanasRestantes + " semanas para a viagem.");
        } else {
            System.out.println("O feriado não tem emenda. Sem viagem.");
        }

        scanner.close();
    }
}