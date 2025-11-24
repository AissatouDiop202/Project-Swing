
import java.util.ArrayList;

public class Histoire implements Racontable {

    private String debut;
    private String fin;
    private ArrayList<Partie> parties;

    public Histoire(String debut, String fin) {
        this.debut = debut;
        this.fin = fin;
        this.parties = new ArrayList<>();
    }

    public void ajouterPartie(Partie p) {
        this.parties.add(p);
    }

    @Override
    public void print() {
        System.out.println(debut);
        for (Partie p : parties) {
            p.print();
        }
        System.out.println(fin);
    }
}
