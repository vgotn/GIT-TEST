import java.util.ArrayList;
import java.util.Calendar;
import java.util.Scanner;

/*
 * Hedhi el classe tmathel séance de révision (id, matière, titre mta3 el tâche, date, heure début, durée w score de priorité).
 * Fiha el méthodes bech nzidou séance, nbadlouha, naffichiw el planning kol, bel nhar walla bel jem3a (Section 3.4 & 5).
 */
public class StudySession {
    private static int c = 0;
    static Scanner sc = Subject.sc;

    private int id;
    private String matiere;
    private String titreTache;
    private Calendar date;
    private int heureDebut;
    private double duree;
    private double scorePriorite;

    // Constructeur par défaut: yinitialisi el séance b valeurs farghin (el id yetzad wa9t el ajout)
    public StudySession() {
        this.id = 0;
        this.matiere = "";
        this.titreTache = "";
        this.date = Calendar.getInstance();
        this.heureDebut = 0;
        this.duree = 0;
        this.scorePriorite = 0;
    }

    public int getId() {
        return id;
    }

    public String getMatiere() {
        return matiere;
    }

    public String getTitreTache() {
        return titreTache;
    }

    public Calendar getDate() {
        return date;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public double getDuree() {
        return duree;
    }

    public double getScorePriorite() {
        return scorePriorite;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    public void setTitreTache(String titreTache) {
        this.titreTache = titreTache;
    }

    public void setDate(Calendar date) {
        this.date = date;
    }

    public void setHeureDebut(int heureDebut) {
        this.heureDebut = heureDebut;
    }

    public void setDuree(double duree) {
        this.duree = duree;
    }

    public void setScorePriorite(double scorePriorite) {
        this.scorePriorite = scorePriorite;
    }

    // Ya3ti id unique jdid (c++) lel séance elli tetsna3 automatiquement bel StudyPlanner
    public void attribuerId() {
        c++;
        this.id = c;
    }

    // Tlawej 3la séance fi el lista bel id mte3ha (b boucle while), w traja3 el indice walla -1
    public static int index(ArrayList<StudySession> list, int id) {
        int index = -1;
        int i = 0;
        if (list != null) {
            while (i < list.size() && index == -1) {
                StudySession item = list.get(i);
                if (item != null && item.id == id) {
                    index = i;
                }
                i++;
            }
        }
        return index;
    }

    // Tverifi ken el date s7i7a b méthode getActualMaximum(DAY_OF_MONTH) mta3 Calendar
    public boolean estDateValide(int aa, int mm, int dd) {
        boolean valide = false;
        if (mm >= 1 && mm <= 12 && dd >= 1) {
            Calendar cal = Calendar.getInstance();
            cal.set(aa, mm - 1, 1);
            valide = (dd <= cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        }
        return valide;
    }

    // Ta9ra el date bel format yyyy-MM-dd w tverifiha b estDateValide() (blach paramètre message)
    public Calendar lireDate() {
        Calendar cal = Calendar.getInstance();
        boolean valide = false;
        while (!valide) {
            System.out.println("Format (yyyy-MM-dd):");
            String datech = sc.next();
            String[] datesplit = datech.split("-");
            if (datesplit.length == 3
                    && datesplit[0].matches("\\d{4}")
                    && datesplit[1].matches("\\d{1,2}")
                    && datesplit[2].matches("\\d{1,2}")) {
                int aa = Integer.parseInt(datesplit[0]);
                int mm = Integer.parseInt(datesplit[1]);
                int dd = Integer.parseInt(datesplit[2]);
                if (estDateValide(aa, mm, dd)) {
                    cal = Calendar.getInstance();
                    cal.set(aa, mm - 1, dd, 0, 0, 0);
                    cal.set(Calendar.MILLISECOND, 0);
                    valide = true;
                } else {
                    System.out.println("Date invalide, réessayez.");
                }
            } else {
                System.out.println("Format invalide, réessayez.");
            }
        }
        return cal;
    }

    // Ta9ra se3a s7i7a bin min w max (blach paramètre message)
    public int lireHeure(int min, int max) {
        int heure = -1;
        boolean valide = false;
        while (!valide) {
            System.out.println("Entrer l'heure (" + min + "-" + max + "):");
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

    // Ta9ra el durée mta3 el séance bel sweya3 w to93od t3awed lin tkoun > 0
    public double lireDuree() {
        double d = -1;
        while (d <= 0) {
            System.out.println("Entrer la durée de la séance (en heures):");
            if (sc.hasNextDouble()) {
                d = sc.nextDouble();
                if (d <= 0) {
                    System.out.println("La durée doit être positive.");
                }
            } else {
                System.out.println("Entrée invalide, réessayez.");
                sc.next();
            }
        }
        return d;
    }

    // Ta3ti id unique jdid (c++) w ta9ra el date, heure début w durée mta3 el séance
    public void ajouter(String matiere1, String titreTache1) {
        c++;
        this.id = c;
        this.matiere = matiere1;
        this.titreTache = titreTache1;
        System.out.println("Entrer la date de la séance:");
        this.date = lireDate();
        System.out.println("Heure de début de la séance:");
        this.heureDebut = lireHeure(0, 23);
        this.duree = lireDuree();
    }

    // Tbadel el ma3loumet mta3 el séance w tkhalli nafes el id (update.id = this.id)
    public StudySession modifier(String matiere1, String titreTache1) {
        StudySession update = new StudySession();
        update.id = this.id;
        update.matiere = matiere1;
        update.titreTache = titreTache1;
        update.scorePriorite = this.scorePriorite;
        System.out.println("updated date de la séance:");
        update.date = lireDate();
        System.out.println("updated heure de début:");
        update.heureDebut = lireHeure(0, 23);
        update.duree = lireDuree();
        return update;
    }

    // Taffichi el séances fi tableau formaté (t9oss el textes el twal b "...")
    public void afficher(ArrayList<StudySession> seances) {
        String bordure = "+------+-----------------+----------------------+--------------+--------------+--------+";
        String entete  = "| ID   | Matière         | Tâche                | Date         | Heure début  | Durée  |";
        System.out.println(bordure);
        System.out.println(entete);
        System.out.println(bordure);

        if (seances == null || seances.isEmpty()) {
            System.out.println("| Aucune séance de révision enregistrée                                                  |");
            System.out.println(bordure);
        } else {
            for (int i = 0; i < seances.size(); i++) {
                StudySession s = seances.get(i);
                String chaineDate = String.format("%02d/%02d/%04d",
                        s.date.get(Calendar.DAY_OF_MONTH),
                        s.date.get(Calendar.MONTH) + 1,
                        s.date.get(Calendar.YEAR));
                System.out.printf("| %-4d | %-15s | %-20s | %-12s | %-12s | %-5.1fh |%n",
                        s.id,
                        s.matiere.length() > 15 ? s.matiere.substring(0, 12) + "..." : s.matiere,
                        s.titreTache.length() > 20 ? s.titreTache.substring(0, 17) + "..." : s.titreTache,
                        chaineDate,
                        String.format("%02d:00", s.heureDebut),
                        s.duree);
                System.out.println(bordure);
            }
        }
    }

    // Taffichi el séances mta3 nhar wa7ed (t9aren YEAR, MONTH w DAY_OF_MONTH)
    public void afficherParJour(ArrayList<StudySession> seances, Calendar jour) {
        ArrayList<StudySession> resultats = new ArrayList<>();
        if (seances != null && jour != null) {
            for (int i = 0; i < seances.size(); i++) {
                StudySession s = seances.get(i);
                if (s.date.get(Calendar.YEAR) == jour.get(Calendar.YEAR)
                        && s.date.get(Calendar.MONTH) == jour.get(Calendar.MONTH)
                        && s.date.get(Calendar.DAY_OF_MONTH) == jour.get(Calendar.DAY_OF_MONTH)) {
                    resultats.add(s);
                }
            }
        }
        afficher(resultats);
    }

    // Taffichi el séances mta3 jem3a (7 ayem mel debutSemaine: b clone() bech ma nbadlouch el objet el asli)
    public void afficherParSemaine(ArrayList<StudySession> seances, Calendar debutSemaine) {
        ArrayList<StudySession> resultats = new ArrayList<>();
        if (seances != null && debutSemaine != null) {
            Calendar finSemaine = (Calendar) debutSemaine.clone();
            finSemaine.add(Calendar.DAY_OF_MONTH, 6);
            finSemaine.set(Calendar.HOUR_OF_DAY, 23);
            finSemaine.set(Calendar.MINUTE, 59);
            finSemaine.set(Calendar.SECOND, 59);

            for (int i = 0; i < seances.size(); i++) {
                StudySession s = seances.get(i);
                if (!s.date.before(debutSemaine) && !s.date.after(finSemaine)) {
                    resultats.add(s);
                }
            }
        }
        afficher(resultats);
    }
}


