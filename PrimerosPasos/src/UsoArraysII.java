
public class UsoArraysII {

    public static void main(String[] args){

        int [] arraysAleatorios=new int [200];

        for(int i=0; i<arraysAleatorios.length; i++){

            arraysAleatorios[i]=(int)(Math.random()*100);
        }

        for(int elem:arraysAleatorios) System.out.println(elem + " ");
    }
}
