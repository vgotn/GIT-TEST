import java.util.ArrayList;
import java.util.Calendar;
import java.util.Scanner;

/*
 * Hedhi el classe tmathel el tâche académique (id, titre, description, matière, date limite, durée, priorité w état).
 * Fiha el méthodes bech nzidou tâche, nbadlouha, naffichiw el lista, nlawjou w nfiltriw el tâches.
 */
public class task {
    private static int c = 0;
    static Scanner sc = Subject.sc;

    private int id;
    protected String titre;
    private String description;
    private String matiere;
    private Calendar dateLimite;
    private double dureeEstimee;
    private String priorite;
    private String etat;

    // Constructeur par défaut: yinitialisi el tâche b valeurs par défaut (el id ya3tihou el compteur wa9t el ajout mouch hna)
    public task() {
        this.id = 0;
        this.titre = "";
        this.description = "";
        this.matiere = "";
        this.dateLimite = Calendar.getInstance();
        this.dureeEstimee = 0;
        this.priorite = "Moyenne";
        this.etat = "A faire";
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getDescription() {
        return description;
    }

    public String getMatiere() {
        return matiere;
    }

    public Calendar getDateLimite() {
        return dateLimite;
    }

    public double getDureeEstimee() {
        return dureeEstimee;
    }

    public String getPriorite() {
        return priorite;
    }

    public String getEtat() {
        return etat;
    }

    // Tlawej 3la tâche fi el lista bel id mte3ha (wa7ed b wa7ed b boucle while), w traja3 el indice walla -1
    public static int index(ArrayList<task> list, int id) {
        int index = -1;
        int i = 0;
        if (list != null) {
            while (i < list.size() && index == -1) {
                task item = list.get(i);
                if (item != null && item.id == id) {
                    index = i;
                }
                i++;
            }
        }
        return index;
    }

    // Tverifi ken el date s7i7a: testa3mel getActualMaximum(DAY_OF_MONTH) mta3 Calendar bech ta3ref 3adad el ayem fi el chhar (hatta el année bissextile)
    public boolean estDateValide(int aa, int mm, int dd) {
        boolean valide = false;
        if (mm >= 1 && mm <= 12 && dd >= 1) {
            Calendar cal = Calendar.getInstance();
            cal.set(aa, mm - 1, 1);
            valide = (dd <= cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        }
        return valide;
    }

    // Ta9ra el date limite bel format yyyy-MM-dd w tverifiha b estDateValide() 9bal ma t7otha fi Calendar (23:59)
    public Calendar lireDate(String message) {
        Calendar cal = Calendar.getInstance();
        boolean valide = false;
        while (!valide) {
            System.out.println(message + " (format: yyyy-MM-dd):");
            String datech = sc.next();
            String[] datesplit = datech.split("-");
            if (datesplit.length == 3&& datesplit[0].matches("\\d{4}")&& datesplit[1].matches("\\d{1,2}")&& datesplit[2].matches("\\d{1,2}")) {
                int aa = Integer.parseInt(datesplit[0]);
                int mm = Integer.parseInt(datesplit[1]);
                int dd = Integer.parseInt(datesplit[2]);
                if (estDateValide(aa, mm, dd)) {
                    cal = Calendar.getInstance();
                    cal.set(aa, mm - 1, dd, 23, 59, 0);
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

    // Ta9ra el durée estimée bel sweya3 w to93od t3awed lin el utilisateur ydakhel 3adad positif (> 0)
    public double lireDuree() {
        double duree = -1;
        while (duree <= 0) {
            System.out.println("Entrer la durée estimée (en heures):");
            if (sc.hasNextDouble()) {
                duree = sc.nextDouble();
                if (duree <= 0) {
                    System.out.println("La durée doit être positive.");
                }
            } else {
                System.out.println("Entrée invalide, réessayez.");
                sc.next();
            }
        }
        return duree;
    }

    // Tkhalli el utilisateur yekhtar el priorité (1: Basse, 2: Moyenne, 3: Haute) b choix s7i7
    public String choisirPriorite() {
        String res = "";
        boolean valide = false;
        while (!valide) {
            System.out.println("Choisir la priorité (1: Basse, 2: Moyenne, 3: Haute):");
            if (sc.hasNextInt()) {
                int p = sc.nextInt();
                if (p == 1) {
                    res = "Basse";
                    valide = true;
                } else if (p == 2) {
                    res = "Moyenne";
                    valide = true;
                } else if (p == 3) {
                    res = "Haute";
                    valide = true;
                } else {
                    System.out.println("Choix invalide, réessayez.");
                }
            } else {
                sc.next();
                System.out.println("Choix invalide, réessayez.");
            }
        }
        return res;
    }

    // Tkhalli el utilisateur yekhtar el état d'avancement (1: A faire, 2: En cours, 3: Terminée)
    public String choisirEtat() {
        String res = "";
        boolean valide = false;
        while (!valide) {
            System.out.println("Choisir l'état (1: A faire, 2: En cours, 3: Terminée):");
            if (sc.hasNextInt()) {
                int e = sc.nextInt();
                if (e == 1) {
                    res = "A faire";
                    valide = true;
                } else if (e == 2) {
                    res = "En cours";
                    valide = true;
                } else if (e == 3) {
                    res = "Terminée";
                    valide = true;
                } else {
                    System.out.println("Choix invalide, réessayez.");
                }
            } else {
                sc.next();
                System.out.println("Choix invalide, réessayez.");
            }
        }
        return res;
    }

    // Ta3ti id unique jdid (c++) w ta9ra el ma3loumet kol mta3 el tâche men 3and el utilisateur
    public void ajouter(String matiere1) {
        c++;
        this.id = c;
        this.matiere = matiere1;
        System.out.println("Entrer le titre de la tâche:");
        this.titre = sc.next();
        System.out.println("Entrer la description de la tâche:");
        this.description = sc.next();
        this.dateLimite = lireDate("Entrer la date limite");
        this.dureeEstimee = lireDuree();
        this.priorite = choisirPriorite();
        this.etat = choisirEtat();
    }

    // Tbadel el ma3loumet mta3 el tâche w tkhalli nafes el id (update.id = this.id), w traja3 el objet jdid
    public task modifier(String matiere1) {
        task update = new task();
        update.id = this.id;
        update.matiere = matiere1;
        System.out.println("updated titre de la tâche:");
        update.titre = sc.next();
        System.out.println("updated description de la tâche:");
        update.description = sc.next();
        update.dateLimite = lireDate("updated date limite");
        update.dureeEstimee = lireDuree();
        update.priorite = choisirPriorite();
        update.etat = choisirEtat();
        return update;
    }

    // Taffichi el tâches fi tableau formaté (ken esm walla description twila barcha t9ossha b "..." bech el tableau ma yefsedch)
    public void afficher(ArrayList<task> taches) {
        String bordure = "+------+----------------------+----------------------+-----------------+--------------+--------+------------+------------+";
        String entete  = "| ID   | Titre                | Description          | Matière         | Date limite  | Durée  | Priorité   | État       |";
        System.out.println(bordure);
        System.out.println(entete);
        System.out.println(bordure);
        if (taches == null || taches.isEmpty()) {
            System.out.println("| Aucune tâche enregistrée                                                                                                  |");
            System.out.println(bordure);
        } else {
            for (int i = 0; i < taches.size(); i++) {
                task t = taches.get(i);
                String chaineDate = String.format("%02d/%02d/%04d",
                        t.dateLimite.get(Calendar.DAY_OF_MONTH),
                        t.dateLimite.get(Calendar.MONTH) + 1,
                        t.dateLimite.get(Calendar.YEAR));
                System.out.printf("| %-4d | %-20s | %-20s | %-15s | %-12s | %-5.1fh | %-10s | %-10s |%n",
                        t.id,
                        t.titre.length() > 20 ? t.titre.substring(0, 17) + "..." : t.titre,
                        t.description.length() > 20 ? t.description.substring(0, 17) + "..." : t.description,
                        t.matiere.length() > 15 ? t.matiere.substring(0, 12) + "..." : t.matiere,
                        chaineDate,
                        t.dureeEstimee,
                        t.priorite,
                        t.etat);
                System.out.println(bordure);
            }
        }
    }

    // Tlawej 3la tâche bel id mte3ha (ken el mot-clé ar9am) walla b kelma fi el titre/description, w taffichi el résultat
    public void rechercher(ArrayList<task> taches) {
        if (taches == null || taches.isEmpty()) {
            System.out.println("Aucune tâche enregistrée.");
        } else {
            System.out.println("Entrer l'ID ou un mot-clé (titre / description):");
            String motCle = sc.next().toLowerCase();
            ArrayList<task> resultats = new ArrayList<>();
            for (int i = 0; i < taches.size(); i++) {
                task t = taches.get(i);
                boolean matchId = motCle.matches("\\d+") && t.id == Integer.parseInt(motCle);
                boolean matchTexte = t.titre.toLowerCase().contains(motCle) || t.description.toLowerCase().contains(motCle);
                if (matchId || matchTexte) {
                    resultats.add(t);
                }
            }
            afficher(resultats);
        }
    }

    // Tfiltri el tâches hasb el matière, el priorité, el état, walla el date limite (elli 9bal walla fi el date hedhi: !after)
    public void filtrer(ArrayList<task> taches) {
        if (taches == null || taches.isEmpty()) {
            System.out.println("Aucune tâche enregistrée.");
        } else {
            System.out.println("1) Filtrer par matière");
            System.out.println("2) Filtrer par priorité");
            System.out.println("3) Filtrer par état d'avancement");
            System.out.println("4) Filtrer par date limite");
            int choix = sc.nextInt();
            ArrayList<task> resultats = new ArrayList<>();
            boolean valide = true;

            switch (choix) {
                case 1:
                    System.out.println("Entrer le nom de la matière:");
                    String mat = sc.next();
                    for (int i = 0; i < taches.size(); i++) {
                        if (taches.get(i).matiere.equalsIgnoreCase(mat)) {
                            resultats.add(taches.get(i));
                        }
                    }
                    break;
                case 2:
                    String prio = choisirPriorite();
                    for (int i = 0; i < taches.size(); i++) {
                        if (taches.get(i).priorite.equalsIgnoreCase(prio)) {
                            resultats.add(taches.get(i));
                        }
                    }
                    break;
                case 3:
                    String etatChoisi = choisirEtat();
                    for (int i = 0; i < taches.size(); i++) {
                        if (taches.get(i).etat.equalsIgnoreCase(etatChoisi)) {
                            resultats.add(taches.get(i));
                        }
                    }
                    break;
                case 4:
                    Calendar dateMax = lireDate("Afficher les tâches jusqu'à la date");
                    for (int i = 0; i < taches.size(); i++) {
                        if (!taches.get(i).dateLimite.after(dateMax)) {
                            resultats.add(taches.get(i));
                        }
                    }
                    break;
                default:
                    System.out.println("Choix invalide.");
                    valide = false;
            }
            if (valide) {
                afficher(resultats);
            }
        }
    }
}
