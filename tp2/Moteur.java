public class Moteur {
    private String nom;
    private int puissance;
    Voiture voitureAssocie;

    public Moteur(String nom, int puissance,Voiture voitureAssocie) {
        this.nom = nom;
        this.puissance = puissance;
        this.voitureAssocie=voitureAssocie;
    }


    public void setVoiture(Voiture v){
        this.voitureAssocie=v;
    }

    public void setPuissance(int puissance) {
        this.puissance=puissance;
    }

    public void setNomMoteur(String nom) {
        this.nom=nom;
    }

    public int getPuissance() {
        return this.puissance;
    }

    public String getNomMoteur() {
        return this.nom;
    }

}