public class Voiture {
    private String modele;
    private String marque;
    private double vitesse;
    private boolean estDemarree;
    
    // Composition 
    private Moteur moteur; 
    private Roue[] les4Roues; 
    private Roue roueDeSecours; // 0..1 optionnelle

    public Voiture(String modele, String marque, String nomMoteur, int puissance, double largeurRoue, double diametreRoue) {
        this.modele = modele;
        this.marque = marque;
        this.vitesse = 0;
        this.estDemarree = false;

        // Initialisation du Moteur (Composition)
        this.moteur = new Moteur(nomMoteur, puissance,this);

        // Initialisation des 4 roues
        this.les4Roues = new Roue[4]; 
        for (int i = 0; i < 4; i++) {
            this.les4Roues[i] = new Roue(largeurRoue, diametreRoue);
        }
        
        // La roue de secours est optionnelle, ici on choisit de la creer
        this.roueDeSecours = new Roue(largeurRoue, diametreRoue);
    }

    //  Retourne la puissance du moteur associe
    public int deQuellePuissance() {
        return this.moteur.getPuissance();
    }

    // changer le moteur
    public void changerMoteur(Moteur newMoteur) {
        this.moteur=newMoteur; 

    }

    public void demarre() {
        this.estDemarree = true;
        System.out.println("Vroum ! La voiture demarre.");
    }

    public void accelere(double acc) {
        if (estDemarree) {
            this.vitesse += acc;
        } else {
            System.out.println("LANCEZ LE MOTEUR D'ABORD !");
        }
    }
}