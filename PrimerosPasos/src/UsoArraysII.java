import javax.swing.*;

public class UsoArraysII {

    public static void main(String[] args){

        String [] paises=new String[9];

        for(int i=0; i<9; i++){

            paises[i]= JOptionPane.showInputDialog("Introduce país");
        }

        for(String elemento:paises) System.out.println("País: " + elemento);
    }
}
