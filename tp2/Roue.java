public class Roue {
    private double largeur;
    private double diametreJante;

    public Roue(double largeur, double diametreJante) {
        this.largeur = largeur;
        this.diametreJante = diametreJante;
    }

    public double getLargeur() { return largeur; }
    public void setLargeur(double largeur) { this.largeur = largeur; }
}