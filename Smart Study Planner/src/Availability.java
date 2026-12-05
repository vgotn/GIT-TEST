import java.util.ArrayList;
import java.util.Scanner;

/*
 * Hedhi el classe tmathel el disponibilités mta3 el étudiant (nhar, wa9t el début, wa9t el fin)
 * w 3adad el sweya3 el max elli yheb yekhdemhom fi el nhar (Section 3.4).
 * Fiha el méthodes bech ndefiniw el max heures, nzidou, nbadlou, w naffichiw el disponibilités.
 */
public class Availability {
    static Scanner sc = Subject.sc;
    private static double maxHeuresParJour = 0;

    private String jour;
    private int heureDebut;
    private int heureFin;

    // Constructeur par défaut: yinitialisi el disponibilité b valeurs farghin (0)
    public Availability() {
        this.jour = "";
        this.heureDebut = 0;
        this.heureFin = 0;
    }

    public String getJour() {
        return jour;
    }
    public int getHeureDebut() {
        return heureDebut;
    }
    public int getHeureFin() {
        return heureFin;
    }
    public double getMaxHeuresParJour() {
        return maxHeuresParJour;
    }
    // Tehseb 9adeh men se3a disponible fi el créneau hedha (heureFin - heureDebut)
    public int getDureeDisponible() {
        return heureFin - heureDebut;
    }

    // Tlawej 3la disponibilité fi el lista b esm el nhar (bla ma tfarra9 bin maj/min), w traja3 el indice walla -1
    public static int index(ArrayList<Availability> list, String jour) {
        int index = -1;
        int i = 0;
        if (jour != null && list != null) {
            while (i < list.size() && index == -1) {
                Availability item = list.get(i);
                if (item != null && item.jour != null && item.jour.equalsIgnoreCase(jour)) {
                    index = i;
                }
                i++;
            }
        }
        return index;
    }

    // Ta9ra 3adad el sweya3 el max kol nhar (lezem ykoun > 0 w <= 24)
    public void definirMaxHeures() {
        double max = -1;
        while (max <= 0 || max > 24) {
            System.out.println("Entrer le nombre maximal d'heures de révision par jour (1-24):");
            if (sc.hasNextDouble()) {
                max = sc.nextDouble();
                if (max <= 0 || max > 24) {
                    System.out.println("Valeur invalide, doit être entre 1 et 24.");
                }
            } else {
                System.out.println("Entrée invalide, réessayez.");
                sc.next();
            }
        }
        maxHeuresParJour = max;
    }

    // Ta9ra se3a s7i7a bin min w max 
    public int lireHeure(String message, int min, int max) {
        int heure = -1;
        boolean valide = false;
        while (!valide) {
            System.out.println(message + " (" + min + "-" + max + "):");
            if (sc.hasNextInt()) {
                heure = sc.nextInt();
                if (heure >= min && heure <= max) {
                    valide = true;
                } else {
                    System.out.println("Heure invalide, doit être entre " + min + " et " + max + ".");
                }
            } else {
                System.out.println("Entrée invalide, réessayez.");
                sc.next();
            }
        }
        return heure;
    }

    // Ta9ra el créneau mta3 el nhar (heureDebut men 0 l 23, w heureFin lezem akber men heureDebut)
    public void ajouter(String jour1) {
        this.jour = jour1;
        this.heureDebut = lireHeure("Entrer l'heure de début", 0, 23);
        this.heureFin = lireHeure("Entrer l'heure de fin", this.heureDebut + 1, 24);
    }

    // Tbadel el créneau mta3 el disponibilité w traja3 objet Availability jdid (update)
    public Availability modifier(String jour1) {
        Availability update = new Availability();
        update.jour = jour1;
        update.heureDebut = lireHeure("updated heure de début", 0, 23);
        update.heureFin = lireHeure("updated heure de fin", update.heureDebut + 1, 24);
        return update;
    }

    // Taffichi el max heures par jour w el lista mta3 el disponibilités fi tableau formaté
    public void afficher(ArrayList<Availability> dispos) {
        String bordure = "+-----------------+--------------+--------------+--------------------+";
        String entete  = "| Jour            | Heure début  | Heure fin    | Durée disponible   |";

        System.out.println("Nombre maximal d'heures de révision par jour : "
                + (maxHeuresParJour > 0 ? maxHeuresParJour + "h" : "Non défini"));
        System.out.println(bordure);
        System.out.println(entete);
        System.out.println(bordure);

        if (dispos == null || dispos.isEmpty()) {
            System.out.println("| Aucune disponibilité enregistrée                                   |");
            System.out.println(bordure);
        } else {
            for (int i = 0; i < dispos.size(); i++) {
                Availability d = dispos.get(i);
                System.out.printf("| %-15s | %-12s | %-12s | %-18s |%n",
                        d.jour.length() > 15 ? d.jour.substring(0, 12) + "..." : d.jour,
                        String.format("%02d:00", d.heureDebut),
                        String.format("%02d:00", d.heureFin),
                        d.getDureeDisponible() + "h");
                System.out.println(bordure);
            }
        }
    }
}
