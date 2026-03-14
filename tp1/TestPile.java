package TPFOLDER;

import java.util.Scanner;

public class TestPile {
    public static void main(){
        // prog1();
        prog2();
    }

    public static void prog1(){
        Scanner clavier=new Scanner(System.in);
        System.out.print("tapez votre chaine de caractere :");
        String my_chaine=clavier.nextLine();

        Pile myPile=new Pile();
        int i=0;
        while (!myPile.estPlein() && i <my_chaine.length()) {
            myPile.empiler(my_chaine.charAt(i++));
        }

        while(!myPile.estVide()){
            System.out.print(myPile.sommet());
            myPile.depiler();
        }
    }

    public static void prog2(){
        Scanner clavier=new Scanner(System.in);
        System.out.print("tapez votre chaine de caractere :");
        String my_chaine=clavier.nextLine();
        boolean failure=false;
        Pile myPile=new Pile();
        int i=-1;
        
        while (i<=my_chaine.length()){
            char current=my_chaine.charAt(++i);
            if(current=='#') break;

            if(current == '('){
                if(!myPile.estPlein()){
                    myPile.empiler(current);
                }else{
                    System.out.print("Stack over flow");
                    return;
                }
            }else if(current==')'){
                
                if(myPile.estVide()){
                    failure=true;
                    break;
                }
                myPile.depiler();
            }
        }

        if(myPile.estVide() && !failure){
            System.out.println("Le texte est bien parenthesee");
        }else if (failure){
           System.out.println("il y a plus de parenthèses fermantes que les parentheses ouvrants");
        }else{
            System.out.println("il y a plus de parenthèses ouvrantes que de parenthèses fermantes.");
        }
    }
}
