
public class Partie implements Racontable {

    private String texte;

    public Partie(String texte) {
        this.texte = texte;
    }

    @Override
    public void print() {
        System.out.println(texte);
    }

    public String getTexte() {
        return texte;
    }
}
