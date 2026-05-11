# JeuDevinettes

Projet Java réalisé dans le cadre du cours **Chapitre 06 – Interaction de l'utilisateur**
(UE Projet Informatique II – LPRGL3 – PIGIER Côte d'Ivoire).

---

## Description

**JeuDevinettes** est un jeu en Java où l'ordinateur génère un nombre secret entre 1 et 100,
et l'utilisateur doit le deviner en moins de 10 essais.

---

## Règles du jeu

- Un nombre aléatoire entre 1 et 100 est généré automatiquement.
- L'utilisateur dispose de **10 essais** pour trouver le bon nombre.
- Après chaque essai, le programme indique si le nombre saisi est **trop grand** ou **trop petit**.
- Si l'utilisateur trouve le bon nombre → **il a gagné**.
- S'il épuise ses 10 essais sans trouver → **il a perdu**.

---

## Structure du projet

```
JeuDevinettes/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── jeudevinettes/
│                   └── Main.java     ← classe principale du jeu
├── JeuDevinettes.iml
└── README.md
```

---

## Concepts utilisés

| Concept | Utilisation |
|---|---|
| `Random` | Génération du nombre aléatoire entre 1 et 100 |
| `Scanner` | Lecture des entrées clavier de l'utilisateur |
| `while` | Boucle principale du jeu (max 10 essais) |
| `if / else if / else` | Comparaison du nombre saisi avec le nombre secret |

---

## Importer et exécuter dans IntelliJ IDEA

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/<votre-username>/JeuDevinettes.git
   ```
2. `File → Open → dossier JeuDevinettes`
3. `File → Project Structure → Project SDK → Java 21`
4. Ouvrir `Main.java` → clic droit → `Run 'Main.main()'`

---

## Exemple de partie

```
=== Bienvenue dans le Jeu de Devinettes ===
Devinez le nombre secret entre 1 et 100.
Vous avez 10 essais.
-------------------------------------------
Essai 1/10 - Entrez votre nombre :
50
Trop petit ! Essayez plus grand.
Essai 2/10 - Entrez votre nombre :
75
Trop grand ! Essayez plus petit.
Essai 3/10 - Entrez votre nombre :
63
Felicitations ! Vous avez trouve le nombre secret : 63
Nombre d'essais utilises : 3
```

---

## Auteur

Projet réalisé par Coulibaly Seydou – L3 Informatique, PIGIER Côte d'Ivoire.
