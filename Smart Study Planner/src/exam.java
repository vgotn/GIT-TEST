import java.util.Scanner;
import java.util.ArrayList;
import java.util.Calendar;


/*
 * Hedhi el classe tmathel el examen (el description, el date w el wa9t, w el matière).
 * Fiha el méthodes bech nzidou examen, nbadlouh, nratbouhom bel date, naffichiw elli jeyin w nehsbou 9adeh b9a men nhar.
 */
public class exam {
    protected String dis;
    private Calendar date;
    private String mat;
    //static int id = 0 ;
    static Scanner sc = Subject.sc;

    // Constructeur par défaut: yinitialisi el examen b valeurs farghin w el date b wa9t tawa
    public exam() {
        dis ="";
        date = Calendar.getInstance();
        mat="";
        //id++;
    }
    // Traja3 esm el matière mta3 el examen
    public String getMat() {
        return mat;
    }

    // Tlawej 3la examen fi el lista b esm el matière mte3ou (bla ma tfarra9 bin maj/min), traja3 el indice walla -1
    public static int index(ArrayList<exam> sub, String name) {
        int index = -1;
        int i = 0;

        if (name!=null&&sub!= null) {
            while (i < sub.size() && index == -1) {
                exam item = sub.get(i);
                if (item != null && item.mat != null && item.mat.equalsIgnoreCase(name)) {
                    index = i;
                }
                i++;
            }
        }

        return index;
}
    
// Ta9ra el description w el date/heure mta3 el examen bel format yyyy-MM-dd-HH-mm (el chhar fi Calendar yebda men 0 donc mm - 1)
public void ajouter(String matière) {
    System.out.println("Entrer le description de l'examen:");
    dis = sc.next();
    mat = matière;

    boolean valide = false;
    while (!valide) {
        System.out.println("Entrer la date de l'examen (format: yyyy-MM-dd-HH-mm):");
        String datech = sc.next();
        String[] datesplit = datech.split("-");

        if (datesplit.length == 5 && datesplit[0].matches("\\d+")&& datesplit[1].matches("\\d+")&& datesplit[2].matches("\\d+")&& datesplit[3].matches("\\d+")&& datesplit[4].matches("\\d+")) {

            int aa = Integer.parseInt(datesplit[0]);
            int mm = Integer.parseInt(datesplit[1]) - 1;
            int dd = Integer.parseInt(datesplit[2]);
            int h = Integer.parseInt(datesplit[3]);
            int min = Integer.parseInt(datesplit[4]);

            date = Calendar.getInstance();
            date.set(aa, mm, dd, h, min);
            valide = true;
        } else {
            System.out.println("Format invalide, réessayez.");
        }
    }
}

    // Taffichi el examens elli mazelou jeyin (elli el date mte3hom ba3d el wa9t tawa: after(maintenant))
    public static void affexav(ArrayList<exam> examens) {
Calendar maintenant = Calendar.getInstance();
    boolean trouve = false;

    String bordure = "+----------------------+----------------------+----------------------+----------------------+";
    String entete  = "| Nom de la matière    | Nom de l'examen      | Date                 | Heure                |";

    System.out.println("=== Examens à venir ===");
    System.out.println(bordure);
    System.out.println(entete);
    System.out.println(bordure);

    for (int i = 0; i < examens.size(); i++) {
        exam examen = examens.get(i);
        if (examen.date.after(maintenant)) {
            String chaineDate = examen.date.get(Calendar.DAY_OF_MONTH) + "/" +(examen.date.get(Calendar.MONTH) + 1) + "/" +examen.date.get(Calendar.YEAR);
            String chaineHeure = String.format("%02d:%02d",examen.date.get(Calendar.HOUR_OF_DAY),examen.date.get(Calendar.MINUTE));

            System.out.printf("| %-20s | %-20s | %-20s | %-20s |%n",examen.mat, examen.dis, chaineDate, chaineHeure);
            System.out.println(bordure);
            trouve = true;
        }
    }

    if (!trouve) {
        System.out.println("| Aucun examen à venir                                                                      |");
        System.out.println(bordure);
    }
}
// Taffichi el examens kol w 9adeh b9a men nhar 9bal kol examen (Aujourd'hui / jey / Passé)
public static void affj(ArrayList<exam> examens) {
    String bordure = "+----------------------+----------------------+----------------------+----------------------+";
    String entete  = "| Nom de la matière    | Nom de l'examen      | Date                 | Jours restants       |";

    System.out.println(bordure);
    System.out.println(entete);
    System.out.println(bordure);

    for (int i = 0; i < examens.size(); i++) {
        exam examen = examens.get(i);
        long nbJours = examen.jours();

        String chaineDate = String.format("%02d/%02d/%04d",examen.date.get(Calendar.DAY_OF_MONTH),examen.date.get(Calendar.MONTH) + 1,examen.date.get(Calendar.YEAR));

        String etatJours;
        if (nbJours > 0) {
            etatJours = nbJours + " jour(s)";
        } else if (nbJours == 0) {
            etatJours = "Aujourd'hui";
        } else {
            etatJours = "Passé (" + Math.abs(nbJours) + " j)";
        }

        System.out.printf("| %-20s | %-20s | %-20s | %-20s |%n",examen.mat, examen.dis, chaineDate, etatJours);
        System.out.println(bordure);
    }

    if (examens.size() == 0) {
        System.out.println("| Aucun examen enregistré                                                                   |");
        System.out.println(bordure);
    }
}
// Tehseb el far9 bel ayem bin elyoum w nhar el examen (tsaffer el sweya3 l 00:00 bech el hiseb ykoun s7i7, w ta9sem 3la 86400000 ms = 1 nhar)
public long jours() {
    Calendar aujourdhui = Calendar.getInstance();
    aujourdhui.set(Calendar.HOUR_OF_DAY, 0);
    aujourdhui.set(Calendar.MINUTE, 0);
    aujourdhui.set(Calendar.SECOND, 0);
    aujourdhui.set(Calendar.MILLISECOND, 0);

    Calendar dateExamen = (Calendar) this.date.clone();
    dateExamen.set(Calendar.HOUR_OF_DAY, 0);
    dateExamen.set(Calendar.MINUTE, 0);
    dateExamen.set(Calendar.SECOND, 0);
    dateExamen.set(Calendar.MILLISECOND, 0);

    long diffMillis = dateExamen.getTimeInMillis() - aujourdhui.getTimeInMillis();
    return diffMillis / 86400000 ;
}
// Tbadel el ma3loumet mta3 el examen w traja3 objet exam jdid (update)
public exam modifier(int index,String noma) {
    System.out.println("updated dis de la matiere:");
    String dis = sc.next();
    System.out.println("updated jour de l'examen (1-31):");
    int jour = sc.nextInt();
    System.out.println("updated mois de l'examen (1-12):");
    int mois = sc.nextInt();
    System.out.println("updated annee de l'examen:");
    int annee = sc.nextInt();
    System.out.println("updated heure de l'examen (0-23):");
    int heure = sc.nextInt();
    System.out.println("updated minutes de l'examen (0-59):");
    int minute = sc.nextInt();
    exam update = new exam();
    update.dis = dis;
    update.mat = noma;
    update.date.set(jour, mois - 1, annee, heure, minute, 0);
    return update;
}
// Tratab el examens men el a9reb lel ab3ad bel méthode jours() (tri par sélection) w taffichihom fi tableau
public static void tri(ArrayList<exam> examens) {
    for (int i = 0; i < examens.size() - 1; i++) {
        for (int j = i + 1; j < examens.size(); j++) {
            exam examen1 = examens.get(i);
            exam examen2 = examens.get(j);

            if (examen1.jours() > examen2.jours()) {
                examens.set(i, examen2);
                examens.set(j, examen1);
            }
        }
    }

    String bordure = "+----------------------+----------------------+----------------------+----------------------+";
    String entete  = "| Nom de la matière    | Nom de l'examen      | Date                 | Heure                |";

    System.out.println("Examens triés par date avec succès.");
    System.out.println(bordure);
    System.out.println(entete);
    System.out.println(bordure);

    for (int i = 0; i < examens.size(); i++) {
        exam examen = examens.get(i);
        String chaineDate = String.format("%02d/%02d/%04d",examen.date.get(Calendar.DAY_OF_MONTH),examen.date.get(Calendar.MONTH) + 1,examen.date.get(Calendar.YEAR));
        String chaineHeure = String.format("%02d:%02d",examen.date.get(Calendar.HOUR_OF_DAY),examen.date.get(Calendar.MINUTE));

        System.out.printf("| %-20s | %-20s | %-20s | %-20s |%n",examen.mat, examen.dis, chaineDate, chaineHeure);
        System.out.println(bordure);
    }

    if (examens.size() == 0) {
        System.out.println("| Aucun examen enregistré                                                                   |");
        System.out.println(bordure);
    }
}
}

