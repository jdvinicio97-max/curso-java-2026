import javax.swing.*;

public class PesoIdeal {

    public static void main (String[] args){

        String genero="";

        do {

            genero= JOptionPane.showInputDialog("Introduce tu género (H/M)");


        }while (genero.equalsIgnoreCase("H")==false && genero.equalsIgnoreCase("M")==false);

        int altura=Integer.parseInt(JOptionPane.showInputDialog("Introduce altura en cm"));

        int pesoIdeal=0;

        if(genero.equalsIgnoreCase("H")) pesoIdeal=altura-100;

        if(genero.equalsIgnoreCase("M")) pesoIdeal=altura-120;

        System.out.println("Tu peso ideal es: " + pesoIdeal);
    }


}
