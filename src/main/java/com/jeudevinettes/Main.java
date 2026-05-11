package com.jeudevinettes;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Génération d'un nombre aléatoire entre 1 et 100
        Random random = new Random();
        int nombreSecret = random.nextInt(100) + 1;

        // Création du Scanner pour lire les entrées de l'utilisateur au clavier
        Scanner scanner = new Scanner(System.in);

        // Nombre maximum d'essais autorisés
        int essaisMax = 10;
        int essaisUtilises = 0;
        boolean aGagne = false;

        System.out.println("=== Bienvenue dans le Jeu de Devinettes ===");
        System.out.println("Devinez le nombre secret entre 1 et 100.");
        System.out.println("Vous avez " + essaisMax + " essais.");
        System.out.println("-------------------------------------------");

        // Boucle principale : continue tant que l'utilisateur n'a pas gagné
        // et qu'il lui reste des essais
        while (essaisUtilises < essaisMax && !aGagne) {

            // Affichage du numéro d'essai restant
            System.out.println("Essai " + (essaisUtilises + 1) + "/" + essaisMax + " - Entrez votre nombre : ");

            // Lecture du nombre saisi par l'utilisateur
            int nombreSaisi = scanner.nextInt();
            essaisUtilises++;

            // Comparaison du nombre saisi avec le nombre secret
            if (nombreSaisi < nombreSecret) {
                // Le nombre saisi est trop petit
                System.out.println("Trop petit ! Essayez plus grand.");

            } else if (nombreSaisi > nombreSecret) {
                // Le nombre saisi est trop grand
                System.out.println("Trop grand ! Essayez plus petit.");

            } else {
                // Le nombre saisi est correct → l'utilisateur a gagné
                aGagne = true;
                System.out.println("Felicitations ! Vous avez trouve le nombre secret : " + nombreSecret);
                System.out.println("Nombre d'essais utilises : " + essaisUtilises);
            }
        }

        // Si l'utilisateur a épuisé ses 10 essais sans trouver → il a perdu
        if (!aGagne) {
            System.out.println("Vous avez perdu ! Le nombre secret etait : " + nombreSecret);
        }

        // Fermeture du Scanner
        scanner.close();
    }
}
