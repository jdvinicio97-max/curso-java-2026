import java.util.Scanner;

public class JuegoAleatorio {

    public static void main (String[] args){

        int aleatorio=(int)(Math.random()*100);

        Scanner entrada=new Scanner(System.in);

        int intentos=0;

        int numeroUsuario=0;

        do {

            intentos++;

            System.out.println("Introduce un número entre 0 y 99");

            numeroUsuario=entrada.nextInt();

            if (aleatorio>numeroUsuario) System.out.println("Más alto");

            else if(aleatorio<numeroUsuario) System.out.println("Más bajo");
                

        } while (aleatorio!=numeroUsuario);

        System.out.println("Correcto: Lo has adivinado en " + intentos + " intentos");

        entrada.close();
    }
}
