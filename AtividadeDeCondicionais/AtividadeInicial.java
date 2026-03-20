// Atividade do dia 19/03
//Receba uma nota (0–10) e imprima se o aluno foi Aprovado (>=7), Recuperação (>=5) ou Reprovado (<5)
//Dado um número inteiro, diga se ele é positivo, negativo ou zero
//Receba 3 lados de um triângulo e diga se ele é equilátero, isósceles ou escaleno
//Verifique se um ano é bissexto (divisível por 4, exceto centenários — salvo os divisíveis por 400)
//Dado um número de 1 a 7, imprima o dia da semana correspondente usando switch

import java.util.Scanner;

public class AtividadeInicial {

    public static void main(String[] args) {

        /* 
        // atividade 01
        Scanner ler = new Scanner(System.in);
        System.out.printf("Inserir a sua nota de 0 á 10: ");
        int nota = ler.nextInt();

        if (nota >= 7) {
            System.out.println("Aluno aprovado com a nota: " + nota);
        } else if (nota >= 5) {
            System.out.println("aluno em recuperação com o total de: " + nota);
        } else if (nota < 5) {
            System.out.println("Reprovado de ano");
        } else {
            System.out.println("voce não inseriu uma nota válida");
        }*/

        /* 
        // atividade02
        Scanner ler = new Scanner(System.in);
        System.out.println("Escolha um número inteiro para eu o classificar");
        int numero = ler.nextInt();
        if (numero < 0) {
            System.out.println("seu número é um número positivo");
        } else if (numero < 0) {
            System.out.println("seu númer é um número negativo");
        } else {
            System.out.println("Seu número é invalido ");
        }*/

        /* 
        //atividade03
        Scanner ler = new Scanner(System.in);
        System.out.println("Em cm qual é seu lado 1 do triangulo ?");
        int lado1 = ler.nextInt();
        System.out.println("Em cm qual é seu lado 2 do triangulo ?");
        int lado2 = ler.nextInt();
        System.out.println("Em cm qual é seu lado 3 do triangulo ?");
        int lado3 = ler.nextInt();

        if(lado1 == lado2 && lado2 == lado3){
            System.out.println("seu triangulo é equilatero");
        }else if  (lado1 == lado2 || lado2 == lado3 || lado1 == lado3 ) {
            System.out.println("seu triangulo é isósceles");
        }else {
            System.out.println("seu triangulo é escaleno");
        }*/


        /* 
        //atividade04

        Scanner ler = new Scanner(System.in);
        System.out.println("escolha um ano");
        int ano = ler.nextInt();



        // primeira condição - se o ano for divisivel por 4 temos um ano bissexto, porém se o ano for divisivel por 4 mas for um número centenario ele não entra na regra dos bissextos 

        // exemplo: ano de 1900 poderia ser um ano bissexto já que 1900 / 4 = 475 porém ele é terminado em 00 o que deixa de ser um ano bissexto

        // segunda condigção é se o ano for divisivel por 400  é um ano bissexto 

        // logo então se uma das condições das duas estiverem certas é um ano bissexto senão é um ano normal
        if ((ano % 4 == 0  &&    ano % 100 != 0)   ||   (ano % 400 == 0)){
            System.out.println("estamos em um ano bisexto");
        }else {
            System.out.println("ano normal sei la ");
        }}
            
        */
        /* 
        // atividade05
        Scanner ler = new Scanner(System.in);
        System.out.println("Escolha um número de 1 até 7");
        int dia = ler.nextInt();

        switch (dia){
            case 1: 
            System.out.println("primeiro dia da semana: segunda feira");
            break;
            case 2: 
            System.out.println("segundo dia da seaman: terça feira");
            break;
            case 3: 
            System.out.println("terceiro dia da semana: quarta feira");
            break; 
            case 4: 
            System.out.println("Quarto dia da semana: quinta feira");
            break;
            case 5: 
            System.out.println("quinto dia da semana: Sexta feira");
            break;
            case 6:
                System.out.println("sexto dia da semana: sabado");
            break;
            case 7: 
            System.out.println("setimo dia da semana: domingo");
        }*/

    }
}
