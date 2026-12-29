import javax.swing.*;

public class UsoFor {

    public static void  main(String[] args){

        String mail= JOptionPane.showInputDialog("Introduce email");

        boolean arroba=false;

        for (int i=0;i<mail.length();i++){

            if(mail.charAt(i)=='@') arroba=true;
        }
        if (arroba==true) System.out.println("Mail correcto");

        else System.out.println("Mail incorrecto");
    }
}
