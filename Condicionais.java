public class Condicionais {
    public static void main(String[] args) {
        byte b = 100;
        short s = 10000;
        int i = 1000000;
        long l = 100000000L;
        float f = 10.5f;
        double d = 20.5;
        char c = 'A';
        String str = "banana";
        boolean bool = true;

        int dia = 3;

        switch (dia) {
            case 1:
                System.out.println("Segunda");
                break;
            case 2:
                System.out.println("Terça");
                break;
            case 3:
                System.out.println("Quarta");
                break;
            default:
                System.out.println("Outro dia");
        }

        if (str.equals("banana")) {
            System.out.println("É banana!");
        } else {
            System.out.println("Não é banana!");
        }

        if (bool) {
            System.out.println("true");
        } else {
            System.err.println("false");
        }

        if (b >= 100) {
            System.out.println("é maior que 100");

        } else {
            System.err.println("é menor que 100");
        }

        // Outros exemplos

        int nota = 70;

        if (nota >= 90) {
            System.out.println("A");
        } else if (nota >= 70) {
            System.err.println("B");
        } else if (nota >= 50) {
            System.out.println("c");
        } else {
            System.out.println("reprovado");
        }

        int idade = 20;
        String resultado = (idade >= 18) ? "Maior de idade" : "Menor de idade";
        System.out.println(resultado);

        int dia1 = 2;

        String nomeDia = switch (dia1) {
            case 1 -> "Segunda";
            case 2 -> "Terça";
            case 3 -> "Quarta";
            default -> "Desconhecido";
        };

    }
}

/*
TipoComo compararPrimitivos (int, char, etc.)==, !=, >, <, >=, <=String.equals() ou .equalsIgnoreCase()Objetos.equals() (nunca ==, pois compara referência)booleanDireto: if (bool) ou if (!bool)

Boas práticas

Prefira .equals() para String em vez de == (como no seu código ✅)
Evite condicionais aninhadas demais (mais de 3 níveis dificulta a leitura)
Use switch quando tiver mais de 3 comparações contra o mesmo valor
O else é opcional quando o if já tem um return ou throw


No seu código você já usa os três casos mais comuns: comparação de String com .equals(), verificação de boolean direto e comparação numérica com >=. Tudo correto!


*/
