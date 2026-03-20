import java.util.ArrayList;

public class Lops {
    public static void main(String[] args) {

        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Gabriel");
        nomes.add("felipe");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println(nomes.get(i));
        }

        int[] colecaoDeInteiros = { 1, 2, 3, 4, 5 };

        for (int i = 0; i < colecaoDeInteiros.length; i++) {
            System.out.println(colecaoDeInteiros[i]);
        }


        for (int numero : colecaoDeInteiros) {
            System.out.println(numero);
        }

        int contador = 0;

        while ( contador < 10){
            System.out.println("estou no while");
            contador++;
        }

    }
}
