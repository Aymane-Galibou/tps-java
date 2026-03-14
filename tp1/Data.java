package TPFOLDER;

public class Data {

    static void draw(String s){
        System.out.println("This Method for String" + " "+s);
    }

    static void draw(int i){
        System.out.println("This Method for Integer" + " "+i);
    }
    
    static void draw(double f){
        System.out.println("This Method for Double" + " "+f);
    }

    static void draw(int i,double f){
        System.out.printf("This Method for int %d and double %f",i,f);
    }

    public static void main(String args[]){
        Data.f('s', 1,2,3);
    }

    public static void f(char c,int ...p){
        System.out.println(c + " " + p.length);
        for (int i=0;i<p.length;i++){
            System.out.println(" "+p[i]);
        }
    }

}
