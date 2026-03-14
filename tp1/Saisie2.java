package TPFOLDER;
import java.util.*;

public class Saisie2 {

    public static void main(String args[]){

        Scanner clavier=new Scanner(System.in);
        int age;
        String nom;
        double taille;
        
        System.out.print("saisie votre nom : ");
        nom=clavier.nextLine();
        
        System.out.print("saisie votre age : ");
        age=clavier.nextInt();
    
        System.out.print("saisie votre taille : ");
        taille=clavier.nextDouble();

        // printing out using format

        System.out.format("Hey Mr %s\n You are %d years old \n",nom,age);

        System.out.format("Your Height is %.2f metres",taille);



    }
   
}
