/* TDTP1 Exercice 4
 * Amélie HELLMANN
 * Jeanne IMHOFF
 * Septembre 2026
 */

package exo4;

import java.util.Scanner;

/**
 *
 * @author mrgoncalves
 */
public class Exo4 {

    public static int menu(Scanner sc) {
        //choix d'une opération
        int rep ;
        System.out.println("Que voulez-vous faire ?");
        System.out.println("1 : Afficher les intervalles");
        System.out.println("2 : Ajouter un intervalle");
        System.out.println("3 : Quitter");
        rep = sc.nextInt();
        return rep;
    }

    public static void proc1(int tabl[][], int ind, Scanner sc) {
        //saisie d'un intervalle
        tabl[ind][0] = sc.nextInt();
        tabl[ind][1] = sc.nextInt();
        while (tabl[ind][0] > tabl[ind][1])
        {
            System.out.println("Erreur. Recommencer :");
            tabl[ind][0] = sc.nextInt();
            tabl[ind][1] = sc.nextInt();
        }
    }

    public static void proc2(int tabl[][], Scanner sc) {
        //remplissage du tableau        
        int i;
        for (i = 0; i < tabl.length ; i++) {
            System.out.println("Quel est le " + (i+1) + "eme intervalle ?");
            proc1(tabl, i, sc );
        }
    }

    public static void proc3(int tabl[][]) {
        //affichage du tableau
        int i;
        System.out.println("Voici les intervalles :");
        for (i = 0; i < tabl.length; i++) {
            System.out.println((i + 1) + " - [" + tabl[i][0] + "," + tabl[i][1] + "]");
        }
        System.out.println();
    }

    public static int[][] proc4(int tabl[][], Scanner sc) {
        //ajout d'un intervalle  
        int[][] tabTemp;
        int nb1 = tabl.length + 1;

        tabTemp = new int[nb1][2];
        System.out.println("Vous avez choisi d'ajouter un intervalle");
        for (int i = 0; i < nb1 - 1; i++) {
            tabTemp[i][0] = tabl[i][0];
            tabTemp[i][1] = tabl[i][1];
        }
        System.out.println("Quel est le nouvel intervalle ?");
        proc1(tabTemp, nb1 - 1, sc);
        proc3(tabTemp);
        return tabTemp;
    }

    public static void main(String[] args) {
        int nb ;
        int tab[][];
        int rep ;
        Scanner sc;
        sc = new Scanner(System.in);

        System.out.println("Combien d'intervalles voulez-vous saisir ?");
        nb = sc.nextInt();
        tab = new int[nb][2];
        proc2(tab, sc);
        rep=-1;
        while (rep != 3) {
            rep = menu(sc);
            switch (rep) {
                case 1 -> proc3(tab);
                case 2 -> tab = proc4(tab,sc);
                case 3 -> System.out.println("Au revoir");
                default -> System.out.println("Choix non valide");
            }
        }
        sc.close();
    }  

   
}
