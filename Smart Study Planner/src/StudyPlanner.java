import java.util.ArrayList;
import java.util.Calendar;

/*
 * Hedhi el classe tgeneri el planning de révision automatiquement (Section 3.4 & Section 6).
 * Tehseb score de priorité l kol tâche, tratabhom, w t7othom fi el créneaux disponibles mta3 Availability
 * bla ma tfout el sweya3 el max kol nhar, w tsignalé el tâches elli ma ynajmouch yetplanifiw.
 */
public class StudyPlanner {

    // Constructeur par défaut
    public StudyPlanner() {
    }

    // Tsaffer el sweya3 w el minutes l 00:00:00 bech n9arnou el dates bel nhar barka
    public Calendar debutJour(Calendar cal) {
        Calendar c = (Calendar) cal.clone(); //ta5ou copie mta3 el date bech ma tmodifikich el original
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c;
    }

    // Tehseb 9adeh men nhar b9a bin elyoum w el date hedhi (ta9sem 3la 86400000 ms = 1 nhar)
    public long joursRestants(Calendar cible) {
        Calendar aujourdhui = debutJour(Calendar.getInstance());
        Calendar dateCible = debutJour(cible);
        long diff = dateCible.getTimeInMillis() - aujourdhui.getTimeInMillis();
        return diff / 86400000;
    }

    // Tlawaj 3la a9reb examen jey lel matière hedhi bech tzidou fi el score de priorité
    public long joursAvantExamen(ArrayList<exam> exams, String matiere) {
        long minJours = -1;
        if (exams != null && matiere != null) {
            for (int i = 0; i < exams.size(); i++) {
                exam e = exams.get(i);
                long j = e.jours();
                // Nchoufou ken el examens elli jeyin walla elyoum (j >= 0) mta3 nafes el matière
                if (e.getMat() != null && e.getMat().equalsIgnoreCase(matiere)
                        && j >= 0 && (minJours == -1 || j < minJours)) {
                    minJours = j;
                }
            }
        }
        return minJours;
    }

    // Tehseb el score de priorité: ya3mel combinaison bin el urgence (échéance), difficulté, coefficient w priorité mta3 el étudiant
    public double calculerScorePriorite(task t, ArrayList<Subject> sub, ArrayList<exam> exams) {
        double score = 0;

        // 1. Proximité de la date limite mta3 el tâche
        long jTache = joursRestants(t.getDateLimite());
        if (jTache <= 0) {
            score += 100.0;
        } else {
            score += 100.0 / jTache;
        }
        // 2. Proximité de l'examen (ken famma examen)
        long jExam = joursAvantExamen(exams, t.getMatiere());
        if (jExam >= 0) {
            score += 50.0 / (jExam + 1);
        }
        // 3. Difficulté w coefficient mta3 el matière men liste Subject
        int idxMat = Subject.indexmon(sub, t.getMatiere());
        if (idxMat != -1) {
            Subject s = sub.get(idxMat);
            score += s.getNvdiff() * 5.0;
            score += s.getCoef() * 4.0;
        }
        // 4. Priorité elli dakhalha el étudiant
        if (t.getPriorite().equalsIgnoreCase("Haute")) {
            score += 30.0;
        } else if (t.getPriorite().equalsIgnoreCase("Moyenne")) {
            score += 20.0;
        } else {
            score += 10.0;
        }

        return score;
    }

    // T9aren el nhar fi Calendar (DAY_OF_WEEK) m3a el esm fi Availability (Lundi..Dimanche walla Tous)
    public boolean correspondJour(Calendar date, String jourDispo) {
        boolean match = false;
        if (jourDispo != null) {
            if (jourDispo.equalsIgnoreCase("Tous")) {
                match = true;
            } else {
                int dow = date.get(Calendar.DAY_OF_WEEK);
                String nomJour = "";
                if (dow == Calendar.MONDAY) nomJour = "Lundi";
                else if (dow == Calendar.TUESDAY) nomJour = "Mardi";
                else if (dow == Calendar.WEDNESDAY) nomJour = "Mercredi";
                else if (dow == Calendar.THURSDAY) nomJour = "Jeudi";
                else if (dow == Calendar.FRIDAY) nomJour = "Vendredi";
                else if (dow == Calendar.SATURDAY) nomJour = "Samedi";
                else if (dow == Calendar.SUNDAY) nomJour = "Dimanche";
                match = nomJour.equalsIgnoreCase(jourDispo);
            }
        }
        return match;
    }
    // Tratab el tâches w el scores mte3hom men el akber lel asghar (tri par sélection)
    public void trierParScore(ArrayList<task> taches, ArrayList<Double> scores) {
        for (int i = 0; i < taches.size() - 1; i++) {
            for (int j = i + 1; j < taches.size(); j++) {
                if (scores.get(i) < scores.get(j)) {
                    task tempT = taches.get(i);
                    taches.set(i, taches.get(j));
                    taches.set(j, tempT);

                    double tempS = scores.get(i);
                    scores.set(i, scores.get(j));
                    scores.set(j, tempS);
                }
            }
        }
    }

    // El algorithme principal: yekhou el tâches elli mouch terminées, yartabhom bel score, w ywazza3hom 3la el créneaux disponibles
    public void genererPlanning(ArrayList<Subject> sub, ArrayList<exam> exams,ArrayList<task> tasks, ArrayList<Availability> dispos,ArrayList<StudySession> sessions) {
        if (tasks == null || tasks.isEmpty()) {
            System.out.println("Aucune tâche enregistrée pour générer un planning.");
        } else if (dispos == null || dispos.isEmpty()) {
            System.out.println("Aucune disponibilité enregistrée. Veuillez d'abord définir vos disponibilités.");
        } else {
            // Nfarghou el planning el 9dim bech na3mlou planning jdid
            sessions.clear();

            // 1. Nhezou ken el tâches elli mazelou ma kemlouch (etat != Terminée)
            ArrayList<task> aPlanifier = new ArrayList<>();
            ArrayList<Double> scores = new ArrayList<>();
            ArrayList<Double> dureesRestantes = new ArrayList<>();
            Calendar dateMaxGlobale = debutJour(Calendar.getInstance());

            for (int i = 0; i < tasks.size(); i++) {
                task t = tasks.get(i);
                if (!t.getEtat().equalsIgnoreCase("Terminée") && t.getDureeEstimee() > 0) {
                    aPlanifier.add(t);
                    scores.add(calculerScorePriorite(t, sub, exams));
                    if (t.getDateLimite().after(dateMaxGlobale)) {
                        dateMaxGlobale = debutJour(t.getDateLimite());
                    }
                }
            }

            if (aPlanifier.isEmpty()) {
                System.out.println("Toutes les tâches sont déjà terminées !");
            } else {
                // 2. Nratbouhom men el aham (score el akber)
                trierParScore(aPlanifier, scores);
                for (int i = 0; i < aPlanifier.size(); i++) {
                    dureesRestantes.add(aPlanifier.get(i).getDureeEstimee());
                }

                // 3. Nwazz3ou el tâches nhar b nhar mel youm lin nouslou l dateMaxGlobale
                Calendar jourCourant = debutJour(Calendar.getInstance());
                int securiteJours = 0;

                while (!jourCourant.after(dateMaxGlobale) && securiteJours < 365) {
                    // Nlawjou 3la disponibilité mta3 el nhar hedha
                    Availability dispoJour = null;
                    for (int d = 0; d < dispos.size(); d++) {
                        if (correspondJour(jourCourant, dispos.get(d).getJour())) {
                            dispoJour = dispos.get(d);
                        }
                    }

                    if (dispoJour != null) {
                        double capacite = dispoJour.getDureeDisponible();
                        if (dispoJour.getMaxHeuresParJour() > 0 && dispoJour.getMaxHeuresParJour() < capacite) {
                            capacite = dispoJour.getMaxHeuresParJour();
                        }

                        double utilise = 0;
                        int heureCourante = dispoJour.getHeureDebut();

                        for (int i = 0; i < aPlanifier.size(); i++) {
                            double reste = dureesRestantes.get(i);
                            task t = aPlanifier.get(i);
                            Calendar limite = debutJour(t.getDateLimite());

                            // Nplanifiw ken el tâche mazel fiha wa9t w mazel ma fetetch el date limite mte3ha
                            if (reste > 0 && !jourCourant.after(limite) && utilise < capacite) {
                                double dispoReste = capacite - utilise;
                                double dureeSeance = reste <= dispoReste ? reste : dispoReste;

                                StudySession s = new StudySession();
                                s.attribuerId();
                                s.setMatiere(t.getMatiere());
                                s.setTitreTache(t.getTitre());
                                s.setDate((Calendar) jourCourant.clone());
                                s.setHeureDebut(heureCourante);
                                s.setDuree(dureeSeance);
                                s.setScorePriorite(scores.get(i));
                                sessions.add(s);

                                dureesRestantes.set(i, reste - dureeSeance);
                                utilise += dureeSeance;
                                heureCourante += (int) Math.ceil(dureeSeance);
                            }
                        }
                    }
                    jourCourant.add(Calendar.DAY_OF_MONTH, 1);
                    securiteJours++;
                }

                // 4. Naffichiw el planning elli tgenera
                System.out.println("=== Planning de révision généré ===");
                StudySession aff = new StudySession();
                aff.afficher(sessions);

                // 5. Nsignaliw el tâches elli ma najmouch yetplanifiw 9bal el délai
                boolean conflit = false;
                for (int i = 0; i < aPlanifier.size(); i++) {
                    if (dureesRestantes.get(i) > 0) {
                        if (!conflit) {
                            System.out.println("ATTENTION - Tâches impossibles à planifier complètement avant leur échéance :");
                            conflit = true;
                        }
                        System.out.printf(" - %s (%s) : %.1fh non planifiées (échéance dépassée ou temps insuffisant)%n",
                                aPlanifier.get(i).getTitre(),
                                aPlanifier.get(i).getMatiere(),
                                dureesRestantes.get(i));
                    }
                }
            }
        }
    }
}
