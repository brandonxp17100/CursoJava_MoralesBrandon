import java.util.Scanner;

public class Ahorcado {
    public static void main(String[] args) throws Exception {
        
        Scanner sc1 = new Scanner(System.in);
        String palabraSecreta = "inteligencia";
        int intentosMaximos = 10;
        int intentos = 0;
        boolean acertado = false;

        //Arreglos
        char[] letrasAdivinadas = new char[palabraSecreta.length()];

        for (int i = 0; i < letrasAdivinadas.length; i++) {
            letrasAdivinadas[i] = '_';
            System.out.print(letrasAdivinadas[i]);
        }

        while (!acertado && intentos < intentosMaximos) {

        System.out.println("Palabra a adivinar " + String.valueOf(letrasAdivinadas));
        System.out.println("Introduce una letra, por favor");
        char letra =  Character.toLowerCase(sc1.next().charAt(0));

        boolean letraCorrecta = false;

        for (int i = 0; i<palabraSecreta.length(); i++){
            if (palabraSecreta.charAt(i) == letra) {
                letrasAdivinadas[i] = letra;
                letraCorrecta = true;
            }
        }

        if (!letraCorrecta)
            intentos++;
        System.err.println("Incorrecto!, te quedan " + (intentosMaximos - intentos) + " intentos");
        }

        if (String.valueOf(letrasAdivinadas).equals(palabraSecreta)){
            acertado = true;
            System.out.println("Felicidades, has adivinado la palabra");
        }

        if(!acertado){
            System.out.print("Lo siento, te quedaste sin intentos");
            System.out.print("GAMEOVER");
        }

        sc1.close();
    }
}