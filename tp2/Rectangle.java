public class Rectangle {
    private Point hg;
    private Point bd;

    public Rectangle() {
        this.hg = new Point(1, 1);
        this.bd = new Point(-1, 2);
    }

    public Rectangle(Point h, Point b) {
        // interet ici on creer les instance a l'interieur du ..
        // constructeur rectangle on controlle bien les cordonnes de points
        this.hg = new Point(h);
        this.bd = new Point(b);

        // this.hg=h;
        // this.bd=b;
    }

    public void afficher() {
        System.out.println(hg.toString());
        System.out.println(bd.toString());
    }

    public int surface() {
        int valueSurface = (hg.getX() - bd.getX()) * (hg.getY() - bd.getY());
        return Math.abs(valueSurface);
    }

    public void zoom(int deltaX, int deltaY) {
        // handling X
        int hgX = hg.getX() - deltaX;
        int bdX = bd.getX() + deltaX;
        hg.setX(hgX);
        bd.setX(bdX);

        // handling Y
        int hgY = hg.getY() + deltaY;
        int bdY = bd.getY() - deltaY;
        hg.setY(hgY);
        bd.setY(bdY);
    }

    public void getHg() {
        this.hg.toString();
    }

    public void getbd() {
        this.bd.toString();
    }

    public void setHg(Point nw) {
        hg.setX(nw.getX());
        hg.setY(nw.getY());
    }

    public void setBd(Point nw) {
        bd.setX(nw.getX());
        bd.setY(nw.getY());
    }
}
