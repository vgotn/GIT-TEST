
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
