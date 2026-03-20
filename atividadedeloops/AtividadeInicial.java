
public class AtividadeInicial {

    public static void main(String[] args) {


        /*
    // Atividade - Imprima todos os números de 1 a 100 que sejam divisíveis por 3 ou por 5
       for (int i = 0 ; i <=100; i++) {
            if(i % 3 == 0 || i % 5 == 0){
                System.out.println(i);
            }
        }
         */

 /*
    //atividade - Leia 10 números e ao final mostre o maior e o menor
        int[] colecaoDeInteiros = {30,90,1000,31231,1,0,2000,135697,123123213};
        int maior = colecaoDeInteiros[0];
        int menor = colecaoDeInteiros[0];

        for (int i = 0; i < colecaoDeInteiros.length; i++){
            System.out.println("Index"+ i + ":");
            if(colecaoDeInteiros[i] > maior){
                maior = colecaoDeInteiros[i];
            }
            if(colecaoDeInteiros[i] < menor){
                menor = colecaoDeInteiros[i];
            }
        }

        System.out.println(maior);
        System.out.println(menor);
         */

 /*
       //Atividade - Imprima a tabuada de um número qualquer (1 a 10) usando while
        boolean codando = true;
        while (codando){
            for (int i = 0 ; i <= 10; i++ ){
                int numero = 5;
                int Resultado = numero * i;
                System.out.println(Resultado);
                            
            }
            codando = false;

        }
         */

 /* 
        //Atividade - Some todos os números de 1 a N, onde N é definido por você, e imprima o resultado final
        boolean codando = true;
        while (codando) {
            int N = 200;
            int soma = 0;

            for (int i = 1; i <= N; i++) {
                soma += i;
            }

            System.out.println("Resultado: " + soma);
            codando = false;
        }
         */
/*        
        //atividade do fatorial
        boolean codando = true;
        while (codando) {
            int fatorial = 10;
            int resultado = 1;

            for (int i = 1; i <= fatorial; i++) {
               resultado *= i;
            }

            System.out.println("Resultado: " + resultado);
            codando = false;
        }
*/ 
    }
}
