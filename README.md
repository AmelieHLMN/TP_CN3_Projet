# TP_CN3_Projet
TP culture numérique 3: suivi GitHub

# TP_CN3_Projet — Gestion d'intervalles en Java

Dépôt réalisé dans le cadre du TP de Culture Numérique 3 (suivi de projet avec Git et GitHub), basé sur la correction progressive de l'exercice 4 du TDTP1.

## Auteurs

- Amélie HELLMANN
- Jeanne IMHOFF

## Objectifs du TP

- Corriger un programme Java initialement fourni avec plusieurs erreurs de compilation et de logique (`Exo4.java`).
- Tracer l'évolution du code grâce à au moins 5 commits significatifs sur Git/GitHub.
- Documenter le projet et figer la version finale à l'aide d'un tag/release (`v1.0`).

## Fonctionnalités du programme

Le programme permet de gérer une liste d'intervalles entiers `[a, b]` en console :

- **Saisie initiale** : choix du nombre d'intervalles puis saisie de chaque paire de bornes avec vérification que la borne minimale est inférieure ou égale à la borne maximale (boucle `while` en cas d'erreur).
- **Menu interactif** :
  1. Afficher l'ensemble des intervalles enregistrés.
  2. Ajouter un nouvel intervalle (agrandissement du tableau via un tableau temporaire `tabTemp`).
  3. Quitter proprement l'application (avec fermeture du `Scanner`).

## Structure du dépôt

- `src/exo4/Exo4.java` : code source Java finalisé (package `exo4`).
- `README.md` : présentation et documentation du projet.
- `.gitignore` : fichiers système ignorés (notamment `.DS_Store`).
- `.gitattributes` : configuration des fins de ligne.

## Historique des corrections principales

1. Ajout de la version initiale de `Exo4.java` (TDTP1).
2. Correction des erreurs de compilation (`import java.util.Scanner;`, type `int` pour `rep`, variable `tabl` dans `proc3`, point-virgule après `int nb`).
3. Correction de la borne de boucle dans `proc3` (`i < tabl.length`) et de la copie du tableau via `tabTemp` dans `proc4`.
4. Centralisation d'un unique `Scanner` en paramètre, refonte de la boucle de `proc2`, suppression de `nb--`, récupération du tableau retourné par `proc4` et passage au `switch` fléché dans `main`.
5. Remplacement du `if` par un `while` dans `proc1` (saisies invalides consécutives), correction de la balise Javadoc `@author` et ajout de `sc.close();` en fin de `main`.

## Technologies et prérequis

- **Langage** : Java (version 14 ou supérieure recommandée pour la syntaxe `switch` fléchée).
- **Environnement de développement** : NetBeans.
- **Gestion de versions** : Git, GitHub Desktop et GitHub.

## Comment compiler et exécuter

### Avec NetBeans

1. Créer un projet Java classique (**File → New Project → Java with Ant → Java Application**).
2. Placer le fichier `src/exo4/Exo4.java` dans le package `exo4` du projet.
3. Lancer le fichier (**Shift + F6** ou clic droit → **Run File**).

### En ligne de commande (depuis la racine du dépôt)

```bash
javac src/exo4/Exo4.java
java -cp src exo4.Exo4
```

## Version finale

La version figée du projet correspondant au rendu est disponible dans l'onglet **Releases** du dépôt (tag `v1.0`).
