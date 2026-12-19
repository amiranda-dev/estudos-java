/*
 * Exercício - Aula 1: Variáveis e tipos primitivos
 *
 * Rodar:  java ExercicioVariaveis.java
 *
 * Resolva cada TODO. Antes de rodar, ESCREVA num papel (ou num comentário)
 * o que você acha que vai ser impresso. Depois compare.
 */
public class ExercicioVariaveis {
    public static void main(String[] args) {

        // ---------------------------------------------------------------
        // 1) Ficha pessoal
        // TODO: declare variáveis com o tipo MAIS ADEQUADO para:
        //   - seu nome
        //   - sua idade
        //   - sua altura em metros (ex.: 1.75)
        //   - se você já trabalha com programação (sim/não)
        //   - a inicial do seu sobrenome
        // e imprima tudo em uma ficha.

        String nome = "Alisson Miranda";
        short idade = 33;
        float altura = 1.78F;
        boolean trabalhaProgramacao = false;
        char inicialSobrenome =  'M';

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Trabalha com Programação: " + trabalhaProgramacao);
        System.out.println("Inicial sobrenome: " + inicialSobrenome);


        // ---------------------------------------------------------------
        // 2) Estouro (overflow) do byte
        byte b = 127;
        // TODO: some 1 em b (use b++) e imprima b.
        // Pergunta: por que o resultado não é 128?

        b++;

        System.out.println("Estouro (overflow): " + b);// somar nega e gira o valor


        // ---------------------------------------------------------------
        // 3) Estouro do int
        long grande = Integer.MAX_VALUE;
        // TODO: imprima grande + 1. O que aconteceu?
        // TODO: conserte usando long para que o resultado seja 2147483648.

        System.out.println(grande + 1);


        // ---------------------------------------------------------------
        // 4) Divisão inteira x decimal
        int a = 7;
        int c = 2;
        // TODO: imprima a / c. Deu 3.5?
        // TODO: faça a conta dar 3.5 SEM mudar os tipos de a e c.

        System.out.println(a/c);
        System.out.println((double)a/c);


        // ---------------------------------------------------------------
        // 5) char é número?
        char letra = 'A';
        // TODO: imprima letra + 1 e depois (char) (letra + 1).
        // Pergunta: por que os resultados são diferentes?

        System.out.println(letra + 1); // char é um número disfarçado de letra, então soma 1 e mostra o valor correspondente a Letra
        System.out.println((char)(letra+1)); // aqui faz o contrário

        // ---------------------------------------------------------------
        // 6) Erros de compilação (descomente UMA linha por vez, rode e leia o erro)
        // double x = 3.5; -> possivel perda de valor
        // float f = 2.5F; -> pense que é um numero double
        // long l = 8100000000L; -> valor muito grande, ausencia do L
        // final int MAX = 10; MAX = 20; -> variavel constante nao pode alterar
        // TODO: para cada linha, escreva aqui em comentário o motivo do erro
        //       e como corrigir.

        int x = (int) 3.5;
        System.out.println(x);
    }
}
