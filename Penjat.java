import java.util.Scanner;
import java.util.Random;

public class Penjat {

    // Array de paraules proporcionat
    static final String[] PARAULES = {
        "hola","cadira","tisores","riu","fotografia","escala",
        "llibre","ordinador","ratoli","armari","pati","programa","columna"
    };

    // Dibuixos del penjat proporcionats
    static final String[] DIBUIXOS = {
        """
           +---+
               |
               |
               |
              ===""",
        """
           +---+
           O   |
               |
               |
              ===""",
        """
           +---+
           O   |
           |   |
               |
              ===""",
        """
           +---+
           O   |
          /|   |
               |
              ===""",
        """
           +---+
           O   |
          /|\\  |
               |
              ===""",
        """
           +---+
           O   |
          /|\\  |
          /    |
              ===""",
        """
           +---+
           O   |
          /|\\  |
          / \\  |
              ==="""
    };

    /**
     * Mètode principal que controla el flux del joc.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner per a l'entrada de l'usuari
        String paraulaSecreta = obtenirParaula();
        char[] estat = inicialitzarEstat(paraulaSecreta);
        int errors = 0;
        final int MAX_ERRORS = 6;
        String lletresUtilitzades = "";

        System.out.println("Benvingut al Joc del Penjat!");

        while (errors < MAX_ERRORS && !paraulaCompletada(estat)) {
            System.out.println("\nPARAULA:");
            mostrarEstat(estat);
            
            System.out.println("\nErrors: " + errors + "/" + MAX_ERRORS);
            mostrarNinot(errors);

            if (!lletresUtilitzades.isEmpty()) {
                System.out.println("Lletres utilitzades: " + lletresUtilitzades);
            }

            char lletra = demanarLletra();

            // Comprova si la lletra ja ha estat utilitzada
            if (lletresUtilitzades.indexOf(lletra) != -1) {
                System.out.println("Ja has utilitzat aquesta lletra. Prova amb una altra.");
                continue; // Torna a començar el bucle
            }
            
            lletresUtilitzades += lletra + " ";


            if (actualitzarEstat(estat, paraulaSecreta, lletra)) {
                System.out.println("Molt bé! La lletra '" + lletra + "' hi és!");
            } else {
                System.out.println("Oh no! La lletra '" + lletra + "' no hi és.");
                errors++;
            }
        }

        // Missatge final del joc
        if (paraulaCompletada(estat)) {
            System.out.println("\nEnhorabona! Has endevinat la paraula!");
        } else {
            mostrarNinot(errors);
            System.out.println("\nHas perdut! El penjat ha estat completat.");
        }
        
        System.out.println("La paraula era: " + paraulaSecreta);
        scanner.close();
    }

    /**
     * Retorna una paraula seleccionada aleatòriament de l'array PARAULES.
     */
    public static String obtenirParaula() {
        Random rand = new Random();
        int index = rand.nextInt(PARAULES.length);
        return PARAULES[index];
    }

    /**
     * Mostra el dibuix del penjat corresponent al nombre d'errors.
     */
    public static void mostrarNinot(int errors) {
        if (errors >= 0 && errors < DIBUIXOS.length) {
            System.out.println(DIBUIXOS[errors]);
        }
    }

    /**
     * Demana una lletra vàlida a l'usuari (entre 'a' i 'z') de forma repetida
     * fins que la lletra sigui correcta.
     */
    public static char demanarLletra() {
        Scanner scanner = new Scanner(System.in);
        String input;
        while (true) {
            System.out.print("Entra una lletra: ");
            input = scanner.nextLine().toLowerCase();
            if (input.length() == 1 && input.charAt(0) >= 'a' && input.charAt(0) <= 'z') {
                return input.charAt(0);
            } else {
                System.out.println("Error: Has d'introduir una única lletra de la 'a' a la 'z'.");
            }
        }
    }

    /**
     * Crea l'estat inicial del joc, un array de caràcters ple de guions baixos ('_').
     */
    public static char[] inicialitzarEstat(String paraula) {
        char[] estat = new char[paraula.length()];
        for (int i = 0; i < estat.length; i++) {
            estat[i] = '_';
        }
        return estat;
    }

    /**
     * Actualitza l'estat del joc amb la lletra proporcionada i retorna cert si
     * la lletra es troba a la paraula, o fals si no.
     */
    public static boolean actualitzarEstat(char[] estat, String paraula, char lletra) {
        boolean lletraTrobada = false;
        for (int i = 0; i < paraula.length(); i++) {
            if (paraula.charAt(i) == lletra) {
                estat[i] = lletra;
                lletraTrobada = true;
            }
        }
        return lletraTrobada;
    }

    /**
     * Mostra l'estat actual de la paraula (lletres descobertes i ocultes).
     */
    public static void mostrarEstat(char[] estat) {
        for (int i = 0; i < estat.length; i++) {
            System.out.print(estat[i] + " ");
        }
        System.out.println();
    }

    /**
     * Comprova si la paraula ha estat completada (si no queden guions baixos).
     */
    public static boolean paraulaCompletada(char[] estat) {
        for (char c : estat) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }
}
