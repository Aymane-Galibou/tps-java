public class TestPoint {
    static public void main(String args[]){
 {/*       
        Point p = new Point();
        p.setX(1);
        p.setY(2);
        Point q= new Point();
        q.setX(1);
        q.setY(2);
        // System.out.println(p.distance(b));
        // System.out.println(Point.distance(p,b));

        System.out.println(p.equals(q)); // return false (car il ne point pas vers la meme reference)
*/} 

{/*         Point p = new Point();
        p.setX(1);
        p.setY(2);
        Point q =p;
        System.out.println(p.equals(q)); // true car ils pointent ves la meme reference
*/}


//  personalisation d'une methode equals

{/*

    Point p = new Point (2,5);
    Point q = new Point (2,5);
     System.out.println(p.equals(q)); // true car on personaliser la method equals
*/}

//  avant modification de equals de class Object 
{/*
    Object p = new Point (2,5);
    Object q = new Point (2,5);
    System.out.println(p.equals(q)); // false car on a utilise equals de class Object
*/}


// apres modification du method equals  de class Object
{/*
    Object p = new Point (2,5);
    Object q = new Point (2,5);
    System.out.println(p.equals(q)); // false car on a utilise equals de class Object
*/} 

Point b =new Point(2,3);

System.out.println(b.toString());





    }





}