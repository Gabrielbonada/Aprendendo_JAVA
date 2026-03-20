

public class MediaArray {

    public static double calcularMedia(double[] numeros) {
        double soma = 0;
        for (double n : numeros) soma += n;
        return soma / numeros.length;
    }

    public static void main(String[] args) {
        double[] notas = {7.0, 8.5, 6.0, 9.0};
        System.out.println("Média: " + calcularMedia(notas));
    }
}


Percorra um array de inteiros e separe em dois grupos: pares e ímpares, imprimindo cada grupo
Crie um array de 10 números e encontre o segundo maior valor sem usar .sort()
Inverta os elementos de um array sem usar outro array (faça a troca in-place)
Dado um array de String com nomes, imprima apenas os nomes que começam com a letra "A"