public class Main {
    public static void main(String[] args) {

        // Première histoire
        Histoire h1 = new Histoire("Il était une fois", "fin");
        h1.ajouterPartie(new Partie("..."));

        // Deuxième histoire
        Histoire h2 = new Histoire("Ce jour-là", "à jamais");
        h2.ajouterPartie(new Partie("..."));

        // Affichage
        h1.print();
        System.out.println("-----------------------");
        h2.print();
    }
}
