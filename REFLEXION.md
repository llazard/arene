# REFLEXION

## Etape 1

Question : dans le Main, on cree volontairement un main.Warrior avec une valeur hors bornes
(par exemple hp = 500), et on lance le programme. Que se passe-t-il exactement ?

Reponse :

Le constructeur de `main.Warrior` verifie `hp` avant d'affecter quoi que ce soit d'autre. Comme
500 depasse `HP_MAX` (106), il leve une `IllegalArgumentException`. Cette exception n'est
interceptee nulle part dans le `Main` : elle remonte donc telle quelle depuis le constructeur
jusqu'a la methode `main`, puis jusqu'a la JVM, qui affiche la trace de la pile dans la
console (le message de l'exception, suivi de la liste des methodes traversees) et arrete
immediatement le programme.

Concretement : l'objet `main.Warrior` n'est jamais construit (l'instruction `new main.Warrior(...)`
ne termine pas), et surtout, aucune ligne de code situee apres cette instruction ne
s'execute. Si ce `main.Warrior` invalide est cree avant les autres combattants dans le `Main`,
alors le `main.Mage` et l'`main.Archer` ne sont jamais crees non plus : le programme s'arrete net des
la premiere erreur.

Est-ce le comportement voulu pour un vrai jeu ? Pour un programme d'entrainement ou des
tests, c'est parfait : l'erreur est immediate et impossible a ignorer. Mais dans un vrai
jeu, on ne voudrait probablement pas que toute l'application plante a cause d'une seule
valeur invalide (par exemple saisie par un joueur) : on entourerait la creation d'un
`try/catch` pour afficher un message clair au joueur et lui redemander une valeur correcte,
plutot que de laisser l'exception remonter jusqu'a la JVM.
