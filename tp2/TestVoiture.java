public class TestVoiture {

    public static void main(String args[]) {

        Voiture my_lambo = new Voiture("porshe 911",
                "porshe",
                "porshe kayane",
                900,
                0.5,
                1.7);

        // demarer ma voiture
        my_lambo.demarre();

        // on va changer de moteur
        Moteur nouveauMoteur = new Moteur("Flat-6 Turbo", 650,my_lambo);
        my_lambo.changerMoteur(nouveauMoteur);

        // la puissance du voiture
        System.out.println("La puissance du moteur de  votre voiture est  " + my_lambo.deQuellePuissance());

    }

}
