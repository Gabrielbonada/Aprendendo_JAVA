
import java.util.ArrayList;

public class Vetores{

      public static void main (String[] args){

        int[] colecaoDeInteiros = {1,2,3,4,5};
        int[] MeusNumeros = new int[100];
        System.out.println(colecaoDeInteiros[0]);
        System.out.println(colecaoDeInteiros.length);



        //arraylist (classe)

        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Gabriel");
        nomes.add("Nicole");
        nomes.add("Aurora");
        nomes.add("Gael");
        nomes.remove(0);

        System.err.println(nomes.get(1));
        
    }

}