package TPFOLDER;
import java.util.*;

public class Pile {
    char[] T ;
    final int MAX=10;
    int top;

    public Pile(){
        top=-1;
        T=new char[MAX];
    }


    public void empiler(char c){
        if(!estPlein()){
            T[++top]=c;
        }else{
            System.out.println("la pile est surchargee");
        }
    }

    public char sommet(){
        if(estVide()){
            System.out.println("la pile est vide y 'a pas de sommet");
            return '\0';
        }
        return T[top];
    }

    public void depiler(){
    if (!estVide()) {
            top--;
        }
    }

    public boolean estVide(){
        if(top <0){
            return true;// khwaya la pile 
        }else{
            return false;// fiha xe haja ms pas forcement plein
        }
    } 

    public boolean estPlein(){
        if (top >=MAX-1){
            return true;
        }else{
            return false;
        }
    } 
}
