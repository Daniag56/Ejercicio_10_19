import java.util.HashMap;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> diccionario = new HashMap<>();

        diccionario.put("caliente", "hot");
        diccionario.put("rojo", "red");
        diccionario.put("ardiente", "hot");
        diccionario.put("verde", "green");
        diccionario.put("agujetas", "stiff");
        diccionario.put("abrasador", "hot");
        diccionario.put("hierro", "iron");
        diccionario.put("grande", "big");

        System.out.println("Introduzca la palabra para ver sus sinónimos");
        String palabra = sc.nextLine();

        if (!diccionario.containsKey(palabra)) {
            System.out.println("No conozco sinónimos de esa palabra");
        } else {
            String significado = diccionario.get(palabra);

            System.out.println("Sinónimos de " + palabra + ":");

            for (String clave : diccionario.keySet()) {
                if (diccionario.get(clave).equals(significado) && !clave.equals(palabra)) {
                    System.out.println( clave);
                }
            }
        }

    }
}