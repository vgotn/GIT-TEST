import java.util.Scanner;
import java.util.ArrayList;
import java.util.Calendar;
/*
 * Hedhi el classe tgerer el sous-menus (case1 lel mawed, case2 lel examens, case3 lel tâches, etc.)
 * w tkhabbi el listes mta3 el mawed, el examens w el tâches fi ArrayList.
 */
public class cases {
    static ArrayList<Subject> sub = new ArrayList<>();
    static ArrayList<exam> exams = new ArrayList<>();
    static ArrayList<task> tasks = new ArrayList<>();
    static ArrayList<Availability> dispos = new ArrayList<>();
    static ArrayList<StudySession> sessions = new ArrayList<>();
    Scanner sc = Subject.sc;
    Subject aux = new Subject();
    static String format = "| %-20s | %-11s | %-20s |%n";
    static String line   = "+----------------------+-------------+----------------------+";

    // Sous-menu mta3 el gestion des matières: ajout (ken el esm mouch mawjoud), modification, suppression, affichage w recherche
    public void case1(){ 
        System.out.println("1) Ajouter une matière");
        System.out.println("2) Modifier une matière");
        System.out.println("3) Supprimer une matière");
        System.out.println("4) Consulter la liste des matières enregistrées");
        System.out.println("5) Rechercher une matière par son nom");
        int Choix =sc.nextInt();
        Subject m = new Subject();
        switch (Choix) {
            case 1:
                System.out.println("Entrer le nom de la matière:");
                String nom = sc.next();
                int inom= Subject.indexmon(sub,nom);
                if(inom ==-1) {
                    m.ajouter(nom);
                    sub.add(m);
                    System.out.println("La matière a été ajoutée avec succès.");
                }else{
                    System.out.println("La matière existe déjà.");
                }

                break;
            case 2:
                System.out.println("Entrer le nom de la matière que vous souhaitez modifier:");
                String upnom = sc.next();
                inom= Subject.indexmon(sub,upnom);
                if(inom==-1)
                {
                    System.out.println("La matière n'existe pas.");
                }else {
                sub.set(inom, sub.get(inom).modifier(inom));
                    System.out.println("La matière modifier.");
                }
                
                break;
            case 3:
                System.out.println("Entrer le nom de la matière que vous souhaitez supprimer:");
                String supp = sc.next();
                inom= Subject.indexmon(sub,supp);
                if(inom==-1)
                {
                    System.out.println("La matière n'existe pas.");
                }else {
                    sub.remove(inom);
                    System.out.println("Matière supprimée avec succès.");
                }
            
                break;
            case 4:
                if(sub.isEmpty())
                {
                    System.out.println("Aucune matière enregistrée.");
                }else {
                    int i = 0;
                    System.out.println(line);
                    System.out.printf(format, "Nom de la matière", "Coefficient", "Niveau de difficulté");
                    while (i < sub.size()) {
                        sub.get(i).affichage(format,line);
                        i++;
                    }
                }
                break;
            case 5:
                System.out.println("Entrer le nom de la matière que vous souhaitez rechercher:");
                String rech = sc.next();
                inom= Subject.indexmon(sub,rech);
                if(inom==-1)
                {
                    System.out.println("La matière n'existe pas.");
                }else {
                    System.out.println(line);
                    System.out.printf(format, "Nom de la matière", "Coefficient", "Niveau de difficulté");
                    sub.get(inom).affichage(format,line);}
                break;
            default:
                System.out.println("Choix invalide. Veuillez reessayer.");
    }}
    // Sous-menu mta3 el gestion des examens: ajout (lezem el matière tkoun déjà mawjouda fi sub), modif, supp, examens à venir, tri w jours restants
    public void case2(){
        int inom;
        System.out.println("1) Ajouter un examen");
        System.out.println("2) Modifier un examen");
        System.out.println("3) Supprimer un examen");
        System.out.println("4) Afficher les examens à venir");
        System.out.println("5) Trier les examens par date");
        System.out.println("6) Calculer le nombre de jours restants avant chaque examen");
        exam ex= new exam();
        int Choix = sc.nextInt();
        switch (Choix) {
            case 1:
                System.out.println("Entrer le nom de l'matiere:");
                String upnom = sc.next();
                inom= Subject.indexmon(sub,upnom);
                if(inom==-1) {
                    System.out.println("La matière n'existe pas. Veuillez d'abord ajouter la matière.");
                    return;
                }else {
                    ex.ajouter(upnom);
                    exams.add(ex);
                    System.out.println("La matière a été ajoutée avec succès.");
                }
                break;
            case 2:
            System.out.println("Entrer le nom de l'examen que vous souhaitez modifier:");
            upnom = sc.next();
            int iexam = exam.index(exams, upnom);
            if (iexam == -1) {
                System.out.println("L'examen n'existe pas.");
            } else {
                exams.set(iexam,exams.get(iexam).modifier(iexam,upnom));
                System.out.println("exam modifier.");
            }
                break;
            case 3:
                System.out.println("Entrer le nom de l'examen que vous souhaitez supprimer:");
                String supp = sc.next();
                iexam = exam.index(exams, supp);
                if (iexam == -1) {
                    System.out.println("L'examen n'existe pas.");
                } else {
                    exams.remove(iexam);
                    System.out.println("Examen supprimé avec succès.");
                }

            
                break;
            case 4:
                exam.affexav(exams);
                break;
            case 5:
                exam.tri(exams);  
            
                break;
            case 6:
                exam.affj(exams);
            
                break;
            default:
                System.out.println("Choix invalide. Veuillez reessayer.");
        }
    }
    
    // Sous-menu mta3 el gestion des tâches (3.3): ajout/modif (tverifi ennou el matière mawjouda fi sub), supp, recherche, affichage w filtrage
    public void case3(){
        System.out.println("1) Ajouter une tâche académique");
        System.out.println("2) Modifier une tâche");
        System.out.println("3) Supprimer une tâche");
        System.out.println("4) Rechercher une tâche");
        System.out.println("5) Consulter la liste des tâches");
        System.out.println("6) Filtrer les tâches (par matière, priorité, état ou date)");
        int Choix = sc.nextInt();
        task t = new task();
        switch (Choix) {
            case 1:
                System.out.println("Entrer le nom de la matière:");
                String mat = sc.next();
                int inom = Subject.indexmon(sub, mat);
                if (inom == -1) {
                    System.out.println("La matière n'existe pas. Veuillez d'abord ajouter la matière.");
                } else {
                    t.ajouter(mat);
                    tasks.add(t);
                    System.out.println("La tâche a été ajoutée avec succès (ID: " + t.getId() + ").");
                }
                break;
            case 2:
                System.out.println("Entrer l'ID de la tâche que vous souhaitez modifier:");
                int idmodif = sc.nextInt();
                int itask = task.index(tasks, idmodif);
                if (itask == -1) {
                    System.out.println("La tâche n'existe pas.");
                } else {
                    System.out.println("Entrer le nom de la matière:");
                    String matModif = sc.next();
                    if (Subject.indexmon(sub, matModif) == -1) {
                        System.out.println("La matière n'existe pas. Veuillez d'abord ajouter la matière.");
                    } else {
                        tasks.set(itask, tasks.get(itask).modifier(matModif));
                        System.out.println("Tâche modifiée avec succès.");
                    }
                }
                break;
            case 3:
                System.out.println("Entrer l'ID de la tâche que vous souhaitez supprimer:");
                int idSupp = sc.nextInt();
                itask = task.index(tasks, idSupp);
                if (itask == -1) {
                    System.out.println("La tâche n'existe pas.");
                } else {
                    tasks.remove(itask);
                    System.out.println("Tâche supprimée avec succès.");
                }
                break;
            case 4:
                t.rechercher(tasks);
                break;
            case 5:
                t.afficher(tasks);
                break;
            case 6:
                t.filtrer(tasks);
                break;
            default:
                System.out.println("Choix invalide. Veuillez reessayer.");
        }
    }
    // Sous-menu mta3 el planification des séances de révision (3.4)
    public void case4(){
        System.out.println("1) Définir les disponibilités quotidiennes et heures de révision");
        System.out.println("2) Générer le planning de révision");
        System.out.println("3) Consulter le planning (par jour ou par semaine)");
        int sousSousChoix = sc.nextInt();
        Availability disp = new Availability();
        switch (sousSousChoix) {
            case 1:
                System.out.println("1) Définir le nombre maximal d'heures de révision par jour");
                System.out.println("2) Ajouter une disponibilité quotidienne");
                System.out.println("3) Modifier une disponibilité");
                System.out.println("4) Supprimer une disponibilité");
                System.out.println("5) Consulter les disponibilités");
                int choixDisp = sc.nextInt();
                switch (choixDisp) {
                    case 1:
                        disp.definirMaxHeures();
                        System.out.println("Nombre maximal d'heures mis à jour avec succès.");
                        break;
                    case 2:
                        System.out.println("Entrer le jour (ex: Lundi):");
                        String jour = sc.next();
                        int idisp = Availability.index(dispos, jour);
                        if (idisp != -1) {
                            System.out.println("Une disponibilité existe déjà pour ce jour.");
                        } else {
                            disp.ajouter(jour);
                            dispos.add(disp);
                            System.out.println("Disponibilité ajoutée avec succès.");
                        }
                        break;
                    case 3:
                        System.out.println("Entrer le jour de la disponibilité à modifier:");
                        String jourModif = sc.next();
                        idisp = Availability.index(dispos, jourModif);
                        if (idisp == -1) {
                            System.out.println("Aucune disponibilité trouvée pour ce jour.");
                        } else {
                            dispos.set(idisp, dispos.get(idisp).modifier(jourModif));
                            System.out.println("Disponibilité modifiée avec succès.");
                        }
                        break;
                    case 4:
                        System.out.println("Entrer le jour de la disponibilité à supprimer:");
                        String jourSupp = sc.next();
                        idisp = Availability.index(dispos, jourSupp);
                        if (idisp == -1) {
                            System.out.println("Aucune disponibilité trouvée pour ce jour.");
                        } else {
                            dispos.remove(idisp);
                            System.out.println("Disponibilité supprimée avec succès.");
                        }
                        break;
                    case 5:
                        disp.afficher(dispos);
                        break;
                    default:
                        System.out.println("Choix invalide. Veuillez reessayer.");
                }
                break;
            case 2:
                StudyPlanner planner = new StudyPlanner();
                planner.genererPlanning(sub, exams, tasks, dispos, sessions);
                break;
            case 3:
                System.out.println("1) Consulter tout le planning");
                System.out.println("2) Consulter le planning par jour");
                System.out.println("3) Consulter le planning par semaine");
                int choixPlan = sc.nextInt();
                StudySession sessionAux = new StudySession();
                switch (choixPlan) {
                    case 1:
                        sessionAux.afficher(sessions);
                        break;
                    case 2:
                        System.out.println("Entrer le jour à consulter:");
                        Calendar jourConsult = sessionAux.lireDate();
                        sessionAux.afficherParJour(sessions, jourConsult);
                        break;
                    case 3:
                        System.out.println("Entrer la date de début de la semaine:");
                        Calendar debutSemaine = sessionAux.lireDate();
                        sessionAux.afficherParSemaine(sessions, debutSemaine);
                        break;
                    default:
                        System.out.println("Choix invalide. Veuillez reessayer.");
                }
                break;
            default:
                System.out.println("Choix invalide. Veuillez reessayer.");
        }
    }

    // Sous-menu mta3 suivi de progression w tableau de bord
    public void case5(){
        System.out.println("1) Suivi de la progression (Statistiques et taux de réalisation)");
        System.out.println("2) Afficher le tableau de bord (Synthèse globale)");
        int sousSousChoix = sc.nextInt();
        ProgressTracker tracker = new ProgressTracker();
        switch (sousSousChoix) {
            case 1:
                tracker.suiviProgression(tasks);
                break;
            case 2:
                tracker.afficherTableauDeBord(sub, exams, tasks, sessions);
                break;
            default:
                System.out.println("Choix invalide. Veuillez reessayer.");
        }
    }
}

