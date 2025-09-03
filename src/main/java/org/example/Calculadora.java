package org.example;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pede os dois números e a operação
        System.out.println("Digite o primeiro número inteiro:");
        int num1 = scanner.nextInt();

        System.out.println("Digite o segundo número inteiro:");
        int num2 = scanner.nextInt();

        System.out.println("Digite a operação (+, -, *, /):");
        String operacao = scanner.next();

        double resultado = 0;

        // Executa a operação baseada no que foi digitado
        switch (operacao) {
            case "+":
                resultado = num1 + num2;
                break;
            case "-":
                resultado = num1 - num2;
                break;
            case "*":
                resultado = num1 * num2;
                break;
            case "/":
                // Evita divisão por zero
                if (num2 != 0) {
                    resultado = (double) num1 / num2;
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                    return; // Encerra o programa
                }
                break;
            default:
                System.out.println("Operação inválida.");
                return; // Encerra o programa
        }

        System.out.println("O resultado da operação " + operacao + " é: " + resultado);

        scanner.close();
    }
}