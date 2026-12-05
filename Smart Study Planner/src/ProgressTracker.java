import java.util.ArrayList;
import java.util.Calendar;

/*
 * Hedhi el classe ttaba3 el progression mta3 el étudiant (Section 5 & 8):
 * - Suivi de la progression: tâches terminées, en cours, à faire, taux de réalisation w retards.
 * - Tableau de bord: synthèse mta3 el mawed, el examens el jeyin, el tâches prioritaires w planning elyoum.
 */
public class ProgressTracker {

    // Constructeur par défaut
    public ProgressTracker() {
    }

    // Tsaffer el sweya3 l 00:00:00 bech n9arnou el dates bel nhar barka
    public Calendar debutJour(Calendar cal) {
        Calendar c = (Calendar) cal.clone();
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c;
    }

    // Tehseb w taffichi el statistiques mta3 el tâches (terminées, en cours, à faire, taux % w retards)
    public void suiviProgression(ArrayList<task> tasks) {
        System.out.println("=== Suivi de la progression ===");
        if (tasks == null || tasks.isEmpty()) {
            System.out.println("Aucune tâche enregistrée.");
        } else {
            int terminees = 0;
            int enCours = 0;
            int aFaire = 0;
            ArrayList<task> enRetard = new ArrayList<>();
            Calendar aujourdhui = debutJour(Calendar.getInstance());

            for (int i = 0; i < tasks.size(); i++) {
                task t = tasks.get(i);
                if (t.getEtat().equalsIgnoreCase("Terminée")) {
                    terminees++;
                } else {
                    if (t.getEtat().equalsIgnoreCase("En cours")) {
                        enCours++;
                    } else {
                        aFaire++;
                    }
                    // Ken el date limite fetet elyoum w el tâche mazelt ma kemletch, donc fi retard
                    if (debutJour(t.getDateLimite()).before(aujourdhui)) {
                        enRetard.add(t);
                    }
                }
            }

            int total = tasks.size();
            double taux = (terminees * 100.0) / total;

            System.out.println("Total des tâches       : " + total);
            System.out.println("Tâches terminées       : " + terminees);
            System.out.println("Tâches en cours        : " + enCours);
            System.out.println("Tâches à faire         : " + aFaire);
            System.out.printf("Taux de réalisation    : %.1f%%%n", taux);
            System.out.println("Tâches en retard       : " + enRetard.size());

            if (!enRetard.isEmpty()) {
                System.out.println("--- Liste des tâches en retard ---");
                task aff = new task();
                aff.afficher(enRetard);
            }
        }
    }

    // Taffichi el tableau de bord: synthèse globale mta3 el mawed, examens, tâches prioritaires w planning elyoum
    public void afficherTableauDeBord(ArrayList<Subject> sub, ArrayList<exam> exams,
                                      ArrayList<task> tasks, ArrayList<StudySession> sessions) {
        System.out.println("=========================================");
        System.out.println("            TABLEAU DE BORD              ");
        System.out.println("=========================================");

        // 1. Synthèse des matières
        int nbMatieres = (sub != null) ? sub.size() : 0;
        System.out.println("Nombre de matières enregistrées : " + nbMatieres);

        // 2. Prochains examens
        exam.affexav(exams != null ? exams : new ArrayList<>());

        // 3. Tâches prioritaires (Haute priorité et non terminées)
        System.out.println("=== Tâches prioritaires (Haute) ===");
        ArrayList<task> prioritaires = new ArrayList<>();
        if (tasks != null) {
            for (int i = 0; i < tasks.size(); i++) {
                task t = tasks.get(i);
                if (!t.getEtat().equalsIgnoreCase("Terminée")
                        && t.getPriorite().equalsIgnoreCase("Haute")) {
                    prioritaires.add(t);
                }
            }
        }
        task affTask = new task();
        affTask.afficher(prioritaires);

        // 4. Planning de révision d'aujourd'hui
        System.out.println("=== Planning de révision d'aujourd'hui ===");
        StudySession affSession = new StudySession();
        affSession.afficherParJour(sessions, Calendar.getInstance());
    }
}
