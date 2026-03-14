package TPFOLDER;
import java.util.Scanner;

public class Celsius {

    public static void main(String args[]){
        Celc obj=new Celc();
        Scanner clavier=new Scanner(System.in);
        System.out.print("Type the temperature in celsius : ");
        double temp_cel=clavier.nextDouble();
        double temp_f=obj.csf(temp_cel);
        System.out.printf("The Temperature in Celsius %.3f\n After Convertion to Fahrenait %.3f ",temp_cel,temp_f);
    }


    
     static class Celc {
        double csf(double c){
            double f= 9./5 * c + 32 ;
            return f;
    }
    }
}
