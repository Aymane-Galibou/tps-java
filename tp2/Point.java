public class Point{
    private int x;
    private int y;
    static public void main(String args[]){
        System.out.println("welcome to Point Class");
    }

    public Point(){
        this(0,0);
        // this(0);  // hadi ke t3yet 3la constructeur Point(int x)
    }
    public Point(int x){
        this.x=x;
        this.y=0;
        //  ou bien 
        // this(x,0);
    }
    public Point(int x ,int y){
        this.x=x;
        this.y=y;
    }

    public Point (Point p){
        this.x=p.x;
        this.y=p.y;
    }
    public void setX(int p){
        x=p;
    }
    public void setY(int p){
        y=p;
    }

    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public void moveX(){
        this.x= this.x + (int)(Math.random() * 7);
        this.y= this.y + (int)(Math.random() * 6);
    }

    public void reset(){
        this.x= 0;
        this.y= 0;
    }
//  hadi la on peut pas l'utiliser car il n'est pas static donc il concerne 
// juste les instance de cet clase
    public double distance (Point b){
        int dx=this.x-b.x;
        int dy=this.y-b.y;
        double distance = Math.sqrt(dx*dx + dy*dy );
        return distance;
    }

    // pour celle la on peut l'utiliser a travers le class 
    //  sans instancier car deja il accepte les deux parametre point a,b
    public static double distance(Point a , Point b){
        int dx=a.x-b.x;
        int dy=a.y-b.y;
        double distance = Math.sqrt(dx*dx + dy*dy );
        return distance;
    }

    public boolean equals(Point a){
        return (this.x == a.x && this.y == a.y);
    }
    //  redifintion de la method equals
    public boolean equals (Object a){
        return (this.x == ((Point)a).x && this.y == ((Point)a).y);
    }

    // redifinition de la methode toString
    public String toString(){
        return "(" + x + "," + y + ")";
    }


 



}