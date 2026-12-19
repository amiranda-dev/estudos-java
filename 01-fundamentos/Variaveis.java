/*
 * Aula 1 - Variáveis e tipos primitivos
 *
 * Rodar:  java Variaveis.java
 */
public class Variaveis {
    public static void main(String[] args) {
        // Inteiros: o tamanho é FIXO em qualquer máquina (garantido pela JVM)
        byte  b = 127;                 // 8 bits  -> -128 a 127
        short s = 32_000;              // 16 bits
        int   idade = 25;              // 32 bits -> o "padrão" para inteiros
        long  populacao = 8_100_000_000L; // 64 bits -> repare no L no final

        // Ponto flutuante
        double salario = 3500.75;      // 64 bits -> o "padrão" para decimais
        float  nota = 9.5f;            // 32 bits -> repare no f no final

        // Outros
        char    letra = 'A';           // 16 bits, um caractere Unicode (aspas simples)
        boolean aprovado = true;       // true ou false

        // String NÃO é primitivo: é um objeto (aspas duplas)
        String nome = "Ana";

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Salário: " + salario);
        System.out.println("Nota: " + nota);
        System.out.println("Letra: " + letra);
        System.out.println("Aprovado: " + aprovado);
        System.out.println("População: " + populacao);
        System.out.println("byte: " + b + ", short: " + s);

        // Limites de cada tipo
        System.out.println("Maior int:  " + Integer.MAX_VALUE);
        System.out.println("Maior long: " + Long.MAX_VALUE);

        // var: o compilador deduz o tipo (continua sendo tipado!)
        var cidade = "Recife";       // o tipo é String, para sempre
        System.out.println("Cidade: " + cidade);

        // Constante: final impede reatribuição
        final double PI = 3.14159;
        // PI = 3; // descomente: erro de compilação
        System.out.println("PI: " + PI);
    }
}
