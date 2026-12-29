import java.util.Scanner;

public class UsoSwitch2 {

    public static void main (String[] args){

        Scanner entrada=new Scanner(System.in);

        System.out.println("Introduce día de la semana, por favor");

        String dia_semana=entrada.nextLine();

        String resultado=switch (dia_semana){

            case "Lunes", "Martes", "Miércoles", "Jueves", "Viernes"->"Laborable";

            case "Sábado", "Domingo"->"Festivo";

            default->{

                    System.out.println("Procesando...");
                    yield "Día no válido";
            }
        };

        System.out.println(resultado);

    }
}
