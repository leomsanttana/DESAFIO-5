import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        String texto = "Hoje é um bom dia. Hoje o dia está bonito.";

        texto = texto.toLowerCase();
        texto = texto.replace(".", "");

        String[] palavrasSeparadas = texto.split(" ");

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < palavrasSeparadas.length; i++) {

            String palavra = palavrasSeparadas[i];

            if (map.containsKey(palavra)) {

                int quantidade = map.get(palavra);

                map.put(palavra, quantidade + 1);

            } else {

                map.put(palavra, 1);
            }
        }

        ArrayList<String> lista = new ArrayList<>(map.keySet());

        Collections.sort(lista, (a, b) -> map.get(b) - map.get(a));

        for (String chave : lista) {

            System.out.println(chave + " = " + map.get(chave));
        }
    }
}