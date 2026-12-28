import java.math.BigInteger;

public class UsoMath {

    public static void main(String[] args){

        BigInteger base=BigInteger.valueOf(25);

        int exponente=321;

        BigInteger potencia=base.pow(exponente);

        System.out.println(potencia);
    }
}
