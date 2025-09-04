package org.example;// Exercicio 2 : Calculando idade

// Desenvolva um programa que receba uma data de nascimento e calcule a idade da pessoa.
// Mostre o resultado em anos, meses e dias.


import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class CalculadoraIdade {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);

        // Pede os dados de nascimento
        System.out.print("Digite o ano de nascimento: ");
        int ano = scanner.nextInt();

        System.out.print("Digite o mês de nascimento (1 a 12): ");
        int mes = scanner.nextInt();

        System.out.print("Digite o dia de nascimento: ");
        int dia = scanner.nextInt();

        // Data de nascimento
        LocalDate dataNascimento = LocalDate.of(ano, mes, dia);

        // Data atual
        LocalDate hoje = LocalDate.now();

        // Calcula a diferença entre as datas
        Period idade = Period.between(dataNascimento, hoje);

        // Mostra o resultado
        System.out.println("Idade: "
                + idade.getYears() + " anos, "
                + idade.getMonths() + " meses e "
                + idade.getDays() + " dias.");

        scanner.close();


    }

}