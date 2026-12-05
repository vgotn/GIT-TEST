import java.util.ArrayList;
import java.util.Scanner;

/*
 * Hedhi el classe tmathel el matière (el méda) el jémi3iya b esmha, el coefficient w niveau de difficulté.
 * Fiha zeda el méthodes bech nzidou, nbadlou, nlawjou w naffichiw el mawed.
 */
public class Subject {
    protected String nom;
    private float coef;
    static int id = 0 ;
    static Scanner sc = new Scanner(System.in);
    
    private int nvdiff;
    // Constructeur par défaut: yinitialisi el valeurs b vide/0 w yzid el compteur static id b 1
    public Subject() {
        nom ="";
        coef = 0;
        nvdiff = 0;
        id++;
    }
    public String getNom() {
        return nom;
    }
    public float getCoef() {
        return coef;
    }
    public int getNvdiff() {
        return nvdiff;
    }


        
    
// Taffichi el ma3loumet mta3 matière wa7da fi forme mta3 tableau
public void affichage( String format,String line) {

    System.out.println(line);
    System.out.printf(format, nom, coef, nvdiff);
    System.out.println(line);
}
// Tlawej 3la matière fi el lista b esmha (bla ma tfarra9 bin majuscule w minuscule: equalsIgnoreCase), w traja3 el indice mte3ha walla -1 ken ma l9athech
public static int indexmon(ArrayList<Subject> sub, String name) {
        int index = -1;
        int i = 0;

        if (name!=null&&sub!= null) {
            while (i < sub.size() && index == -1) {
                Subject item = sub.get(i);
                if (item != null && item.nom != null && item.nom.equalsIgnoreCase(name)) {
                    index = i;
                }
                i++;
            }
        }

        return index;
}
    // Ta9ra el coefficient w niveau de difficulté mta3 el matière men 3and el utilisateur
    public void ajouter(String nom1) {
        nom=nom1;
        System.out.println("Entrer le coefficient de la matière:");
        coef = sc.nextFloat();
        System.out.println("Entrer le niveau de difficulté de la matière:");
        nvdiff = sc.nextInt();
    }
    // Tbadel el ma3loumet mta3 el matière w traja3 objet Subject jdid (update) bech yetbadel fi el ArrayList
    public Subject modifier( int index) {
        System.out.println("updated nom le coefficient de la matiere:");
        String noma = sc.next();
        System.out.println("updated Entrer le coefficient de la matiere:");
        coef = sc.nextFloat();
        System.out.println("updated Entrer le niveau de difficulté de la matiere:");
        nvdiff = sc.nextInt();
        Subject update = new Subject();
        update.nom = noma;
        update.coef = this.coef;
        update.nvdiff = this.nvdiff;
        return update;
    }

    
}
