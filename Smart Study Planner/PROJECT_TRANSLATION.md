# Smart Study Planner — Traduction Markdown

Ce document regroupe le README traduit en français, le texte extrait du PDF du projet et l’intégralité des fichiers source Java.

> Note : les noms Java, les chaînes affichées à l’utilisateur et le code sont conservés pour préserver le comportement du programme. Les commentaires en dialecte tunisien présents dans certains fichiers sources restent tels quels afin de ne pas modifier artificiellement l’implémentation.

# README traduit

# Guide de démarrage

## Bienvenue dans l’univers Java de VS Code

Ce guide vous aide à commencer à écrire du code Java dans Visual Studio Code.

## Structure des dossiers

L’espace de travail contient les dossiers suivants :

- `src` : dossier contenant les fichiers sources Java.
- `lib` : dossier contenant les bibliothèques et dépendances externes.

Les fichiers compilés sont générés par défaut dans le dossier `bin`.

Pour personnaliser la structure du dossier, ouvrez `.vscode/settings.json` et modifiez les paramètres associés.

## Gestion des dépendances

La vue **JAVA PROJECTS** permet de gérer les dépendances du projet. Des informations supplémentaires sont disponibles dans la documentation de gestion des dépendances Java pour VS Code.


# Énoncé du PDF

UNIVERSITÉ DE TUNIS
Établissement : Institut Supérieur de Gestion de Tunis (ISGT)
Département Informatique
SMART STUDY PLANNER
Application intelligente de planification des études
Énoncé du projet
Licence en Business Computing - Tronc commun
Matière – Programmation Orientée Objet
Année universitaire : 2026-2027
Enseignants :
Mme Hadhemi Achour
Mr Walid Bayounes
Mme Eya Ben Dhief


Projet Programmation Orientée Objet
Smart Study Planner
Table des matières
1
Contexte du projet
2
2
Objectifs du projet
2
3
Travail demandé
2
3.1
Gestion des matières . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . .
2
3.2
Gestion des examens . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . .
2
3.3
Gestion des tâches académiques . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . . .
3
3.4
Planification des séances de révision
. . . . . . . . . . . . . . . . . . . . . . . . . . . . . .
3
4
Contraintes techniques
4
5
Conception orientée objet
4
6
Algorithme de planification
4
7
Livrables attendus
5
8
Extensions possibles
5
1/5


Projet Programmation Orientée Objet
Smart Study Planner
1. Contexte du projet
La gestion du temps constitue un défi important pour les étudiants universitaires, notamment lorsqu’ils
doivent préparer plusieurs examens, réaliser des devoirs et respecter des délais différents.
Pour répondre à ce besoin, il est proposé de développer une application de bureau appelée Smart Study
Planner, permettant aux étudiants d’organiser leurs activités académiques, de planifier leurs séances de
révision et de suivre leur progression.
L’application devra permettre de gérer les matières, les examens et les tâches académiques, tout en
proposant un planning de révision adapté aux priorités et au temps disponible de chaque étudiant.
Le projet sera développé en utilisant le langage Java SE, en appliquant les principes de la programmation
orientée objet.
2. Objectifs du projet
L’objectif principal est de concevoir et de développer une application permettant aux étudiants de mieux
organiser leur travail universitaire.
Les objectifs spécifiques sont les suivants :
— Appliquer les concepts fondamentaux de la programmation orientée objet en Java.
— Concevoir une application organisée en classes et en packages.
— Utiliser les collections Java pour gérer les données.
— Manipuler les dates, les heures et les durées.
— Implémenter des algorithmes de priorisation et de planification.
— Tester et valider les principales fonctionnalités.
3. Travail demandé
Il est demandé de concevoir et de développer une application de bureau permettant à un étudiant de gérer
ses activités académiques et de générer un planning de révision.
3.1. Gestion des matières
L’application doit permettre de :
— Ajouter une matière en précisant son nom, son coefficient et son niveau de difficulté.
— Modifier les informations d’une matière.
— Supprimer une matière.
— Consulter la liste des matières enregistrées.
— Rechercher une matière par son nom.
Chaque matière doit être identifiée de manière unique.
3.2. Gestion des examens
Pour chaque matière, l’étudiant peut enregistrer un ou plusieurs examens.
Les fonctionnalités attendues sont les suivantes :
— Ajouter un examen avec sa date, son heure et la matière concernée.
— Modifier les informations d’un examen.
2/5


Projet Programmation Orientée Objet
Smart Study Planner
— Supprimer un examen.
— Afficher les examens à venir.
— Trier les examens par date.
— Calculer le nombre de jours restants avant chaque examen.
L’application doit vérifier la validité des dates et signaler les informations incohérentes.
3.3. Gestion des tâches académiques
L’étudiant doit pouvoir créer des tâches correspondant à ses activités universitaires, telles que :
— Réviser un chapitre.
— Réaliser un exercice.
— Préparer un exposé.
— Terminer un devoir.
— Préparer un examen.
Chaque tâche doit contenir au minimum les informations suivantes :
— Un identifiant unique.
— Un titre et une description.
— La matière concernée.
— Une date limite.
— Une durée estimée.
— Un niveau de priorité.
— Un état d’avancement : à faire, en cours ou terminée.
L’application doit permettre d’ajouter, de modifier, de supprimer, de rechercher et de consulter les tâches.
Elle doit également permettre de filtrer les tâches par matière, priorité, état d’avancement et date limite.
3.4. Planification des séances de révision
Cette fonctionnalité constitue le cœur du projet.
L’application doit permettre à l’étudiant de définir ses disponibilités quotidiennes ainsi que le nombre
maximal d’heures qu’il souhaite consacrer aux révisions par jour.
À partir de ces informations, le système doit proposer un planning de révision.
À titre indicatif, le planning peut prendre en compte les critères suivants :
— La proximité de la date de l’examen.
— Le niveau de difficulté de la matière.
— Le coefficient de la matière.
— La priorité de la tâche.
— La durée estimée de chaque tâche.
— Le temps disponible pour chaque journée.
L’algorithme de planification doit attribuer les séances aux créneaux disponibles en respectant les
contraintes définies.
L’application doit également permettre de consulter le planning par jour ou par semaine.
3/5


Projet Programmation Orientée Objet
Smart Study Planner
Exemple
Un étudiant dispose de trois examens :
Matière
Date de l’examen
Difficulté
Coefficient
Programmation Java
10 juin
Élevée
3
Bases de données
13 juin
Moyenne
2
Algorithmique
15 juin
Élevée
3
L’étudiant dispose de deux heures de révision par jour.
Le système doit proposer une répartition des séances qui tient compte des échéances, des difficultés et des
coefficients des matières, sans dépasser le temps disponible.
La qualité du planning dépendra de l’algorithme proposé et des contraintes effectivement prises en compte.
4. Contraintes techniques
Le projet doit respecter les contraintes suivantes :
— Langage de programmation : Java SE.
— Paradigme : programmation orientée objet.
— Structures de données : collections Java.
— Organisation du code : packages et séparation des responsabilités.
5. Conception orientée objet
L’application devra être conçue selon une architecture orientée objet cohérente.
Les classes suivantes sont proposées à titre indicatif :
Classe
Responsabilité
Subject
Représenter une matière universitaire.
Exam
Représenter un examen.
Task
Représenter une tâche académique.
StudySession
Représenter une séance de révision.
Availability
Représenter les disponibilités de l’étudiant.
StudyPlanner
Générer le planning de révision.
ProgressTracker
Calculer les statistiques
Les étudiants peuvent proposer d’autres classes si leur conception le justifie.
Les principes d’encapsulation et d’héritage si nécessaire devront être respectés.
6. Algorithme de planification
Les étudiants doivent proposer et implémenter un algorithme permettant de répartir les tâches de révision
sur les créneaux disponibles.
L’algorithme devra :
4/5


Projet Programmation Orientée Objet
Smart Study Planner
1. Identifier les tâches nécessitant une séance de révision.
2. Calculer un score de priorité pour chaque tâche.
3. Trier les tâches selon leur priorité.
4. Affecter les tâches aux créneaux disponibles.
5. Vérifier que les durées affectées respectent les disponibilités quotidiennes.
6. Signaler les tâches qui ne peuvent pas être planifiées dans les délais disponibles.
Un score de priorité peut combiner la proximité de l’échéance, la difficulté de la matière, son coefficient et
la priorité déclarée par l’étudiant.
La formule de calcul devra être définie, expliquée et justifiée par les étudiants.
Une attention particulière devra être accordée aux conflits de planning et aux tâches dont la durée dépasse
le temps restant avant leur échéance.
7. Livrables attendus
Chaque groupe devra fournir :
1. Le code source Java organisé en packages bien commenté.
2. Un rapport détaillé présentant la conception, l’implémentation, les choix techniques, les fonction-
nalités développées ainsi que les tests réalisés.
8. Extensions possibles
Les fonctionnalités suivantes peuvent être ajoutées à titre d’amélioration :
— Suivi de la progression : suivi des tâches terminées et restantes, identification des retards et
calcul du taux global de réalisation.
— Tableau de bord : synthèse des matières, prochains examens, tâches prioritaires et planning de
révision quotidien.
Ces extensions sont facultatives et peuvent être réalisées après l’implémentation des fonctionnalités
principales.
5/5


# Code source Java complet

## `App.java`

```java

/*
 * Hedhi el classe principale mta3 el application (el point d'entrée).
 * Taffichi el menu principal w thezz el utilisateur lel gestion mta3 el mawed, el examens w el tâches.
 */
public class App {
    // El méthode main: tebda menha el programme w to93od taffichi el menu fi boucle do-while lin el utilisateur yekhtar 5 (Quitter)
    public static void main(String[] args) throws Exception {

        do{
        System.out.println("1) Gestion");
        System.out.println("2) Planification");
        System.out.println("3) Suivi de la progression");
        System.out.println("4) Tableau de bord");
        System.out.println("5) Quitter");
        System.out.println("Entrer votre choix:");
        int choix = Subject.sc.nextInt();
        cases c = new cases();

        switch (choix) {

            case 1:
                System.out.println("1) Gestion des matières");
                System.out.println("2) Gestion des examens");
                System.out.println("3) Gestion des tâches académiques");
                int sousChoix = Subject.sc.nextInt();
                switch (sousChoix) {        
                    case 1:
                        c.case1();
                        break;
                    case 2:
                        c.case2();
                        break;
                    case 3:
                        c.case3();
                        break;
                    default:
                        System.out.println("Choix invalide. Veuillez reessayer.");
                }
                break;
            case 2:
                c.case4();
                break;
            case 3:
                ProgressTracker tracker = new ProgressTracker();
                tracker.suiviProgression(cases.tasks);
                break;
            case 4:
                ProgressTracker dash = new ProgressTracker();
                dash.afficherTableauDeBord(cases.sub, cases.exams, cases.tasks, cases.sessions);
                break;
            case 5:
                System.out.println("Au revoir!");
                System.exit(0);
            default:
                System.out.println("Choix invalide. Veuillez reessayer.");
        }
        } while (true);
    }
}
```

## `Availability.java`

```java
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
```

## `cases.java`

```java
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
```

## `exam.java`

```java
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
```

## `ProgressTracker.java`

```java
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
```

## `StudyPlanner.java`

```java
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
    public void genererPlanning(ArrayList<Subject> sub, ArrayList<exam> exams,
                                ArrayList<task> tasks, ArrayList<Availability> dispos,
                                ArrayList<StudySession> sessions) {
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
```

## `StudySession.java`

```java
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
```

## `Subject.java`

```java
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
```

## `task.java`

```java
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
            if (datesplit.length == 3
                    && datesplit[0].matches("\\d{4}")
                    && datesplit[1].matches("\\d{1,2}")
                    && datesplit[2].matches("\\d{1,2}")) {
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
```
