public class TestRectangle {

    public static void main(String args[]) {
        Point hg = new Point(-2, 1);
        Point bd = new Point(2, -1);

        // creation d'un rectangle
        Rectangle rectangleA = new Rectangle(hg, bd);

        // affichage de la surface
        System.out.println(rectangleA.surface());

        // affichage des points
        rectangleA.afficher();

    }

}
