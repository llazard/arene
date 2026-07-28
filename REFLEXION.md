# REFLEXION

## Etape 1

Question : dans le Main, on cree volontairement un Warrior avec une valeur hors bornes
(par exemple hp = 500), et on lance le programme. Que se passe-t-il exactement ?

Reponse :

Le constructeur de `Warrior` commence par appeler `super(...)`, qui affecte les champs de la
classe mere : c'est obligatoire en Java, l'appel au constructeur de la mere passe toujours en
premier. C'est seulement ensuite que la validation des bornes s'execute. Comme 500 depasse
`HP_MAX` (106), `validateAttribute` leve une `IllegalArgumentException`. Cette exception n'est
interceptee nulle part dans le `Main` : elle remonte donc telle quelle depuis le constructeur
jusqu'a la methode `main`, puis jusqu'a la JVM, qui affiche la trace de la pile dans la
console (le message de l'exception, suivi de la liste des methodes traversees) et arrete
immediatement le programme.

Attention a la nuance : les champs ont bien ete affectes avant que l'exception ne parte. Mais
comme le constructeur ne se termine jamais, l'instruction `new Warrior(...)` ne rend aucune
reference a l'appelant : la variable `bjorn` n'est jamais affectee. L'objet a moitie initialise
existe une fraction de seconde en memoire, il est inatteignable, et le ramasse-miettes le
recupere. Du point de vue du programme, ce combattant invalide n'existe pas.

Et surtout, aucune ligne de code situee apres cette instruction ne s'execute. Si ce `Warrior`
invalide est cree avant les autres combattants dans le `Main`, alors le `Mage` et l'`Archer` ne
sont jamais crees non plus : le programme s'arrete net des la premiere erreur.

Est-ce le comportement voulu pour un vrai jeu ? Pour un programme d'entrainement ou des
tests, c'est parfait : l'erreur est immediate et impossible a ignorer. Mais dans un vrai
jeu, on ne voudrait probablement pas que toute l'application plante a cause d'une seule
valeur invalide (par exemple saisie par un joueur) : on entourerait la creation d'un
`try/catch` pour afficher un message clair au joueur et lui redemander une valeur correcte,
plutot que de laisser l'exception remonter jusqu'a la JVM.

## Etape 2

Question : pour chacune des quatre methodes (specialAbility, feat, modifier, power), indiquez
ou vous l'avez definie et pourquoi. Laquelle est ecrite une seule fois tout en donnant un
ranking different selon l'ecole ? Comment est-ce possible ?

Reponse :

- `specialAbility()` : abstraite dans `Fighter`, definie dans chaque ecole (`Warrior`,
  `Mage`, `Archer`). La formule est totalement differente d'une ecole a l'autre, il n'existe
  pas de version "par defaut" qui aurait un sens : chaque fille doit obligatoirement fournir
  la sienne.
- `feat()` : meme raisonnement, abstraite dans `Fighter`, definie dans chaque fille. En plus
  d'avoir une formule differente, elle porte sur l'attribut propre (rage, mana, precision), qui
  n'existe que dans la classe concernee.
- `modifier()` : concrete dans `Fighter`, avec la valeur par defaut `speed / 10`. Seul
  `Warrior` la redefinit (`rage / 4`), car deux ecoles sur trois (Mage et Archer) utilisent le
  comportement par defaut tel quel : ca n'aurait pas de sens de le recopier dans chacune.
- `power()` : concrete dans `Fighter`, et ecrite une seule fois pour toutes les ecoles.

`power()` est justement la reponse a la deuxieme question : une seule methode, un ranking
different par ecole. C'est possible grace au polymorphisme. Le code de `power()` appelle
`this.specialAbility()`, `this.feat()` et `this.modifier()` sans jamais savoir si `this` est un
`Warrior`, un `Mage` ou un `Archer`. Au moment de l'execution, Java regarde le type reel de
l'objet et va chercher la version de la methode que CET objet a redefinie. C'est la liaison
dynamique : le texte de `power()` ne change jamais, mais les methodes qu'il appelle a
l'interieur, elles, changent selon qui l'appelle.

## Etape 3

Question : pourquoi FightManager n'a-t-il pas besoin d'etre instancie, alors qu'un Warrior doit
l'etre ? Une classe que l'on instancie peut-elle malgre tout contenir des methodes static ?
Enfin, quelle question se poser devant une methode pour decider si elle doit etre static ou
non ?

Reponse :

Un `Warrior` doit etre instancie parce que chaque guerrier a ses propres valeurs : deux
`Warrior` differents ont un `hp`, une `strength`, une `rage` propres a chacun, stockees dans
des champs d'instance. Sans `new`, il n'y a pas d'objet pour porter ces valeurs.

`FightManager` n'a rien de tout ca : `fight1v1` ne lit et n'ecrit aucun champ qui lui
appartiendrait. Elle se contente de prendre deux combattants en parametres, de comparer leur
`power()` et de renvoyer un `Ranking`. Comme elle n'a besoin d'aucun etat propre, elle n'a pas
besoin d'objet pour exister : la methode `static` suffit, on l'appelle directement sur la
classe.

Oui, une classe normalement instanciee peut tout a fait contenir des methodes static a cote de
ses methodes d'instance : les deux ne s'excluent pas, ca depend uniquement de ce dont CHAQUE
methode a besoin.

La question a se poser devant une methode est donc : "ai-je besoin de lire ou modifier des
attributs d'un objet precis (donc d'utiliser `this`) pour executer cette methode ?". Si oui,
elle doit rester une methode d'instance. Si non, si elle ne fait que transformer ce qu'on lui
donne en parametre, elle peut etre `static`.

## Etape 4

Question : pourquoi la regle du cycle est-elle definie dans l'enumeration Element plutot que
dans FightManager ? Qu'est ce que cela change si demain on ajoute un quatrieme element ?

Reponse :

La regle du cycle (qui bat qui) ne concerne que les elements entre eux : elle ne depend d'aucun
combattant, d'aucune puissance, d'aucun score. C'est une information qui appartient a
`Element`, pas a `FightManager`. En Java une enumeration est une classe comme une autre, elle
peut donc porter sa propre logique via `beats()`, au lieu d'etre un simple "sac de constantes"
que d'autres classes iraient interroger de l'exterieur avec des `if` en cascade.

Cote responsabilites, c'est la meme logique qu'entre `Fighter` et `FightManager` : chaque
classe ne connait que ce qui la concerne. `FightManager` sait comparer deux puissances et
appliquer un bonus, mais il n'a pas a savoir COMMENT les elements se departagent entre eux ;
il se contente d'appeler `first.getElement().beats(second.getElement())`.

Si on ajoute un quatrieme element demain, tout le changement reste confine dans `Element` : on
ajoute la constante, et on complete le corps de `beats()` avec les nouvelles relations du
cycle. `FightManager` n'a pas une seule ligne a changer, car il ne connait que la methode
`beats()`, jamais le detail de ses conditions. Si la regle avait ete ecrite directement dans
`FightManager` (par exemple avec une suite de `if` sur les valeurs de l'enumeration), il aurait
fallu aller la modifier egalement, en plus d'`Element`.

## Etape 5

Question : comparez votre version avec boucles et votre version avec streams pour le
regroupement et le tri. Laquelle preferez-vous lire ? Laquelle avez-vous trouvee la plus facile
a ecrire ? Que fait exactement groupingBy ?

Reponse :

Les deux versions font exactement la meme chose : regrouper les `Ranking` par combattant en
additionnant leurs points, puis trier le resultat par points decroissants.

La version avec boucles (`fightContest`) est plus longue : il faut declarer une `Map` vide, la
remplir manuellement duel par duel avec `getOrDefault`, puis reconstruire une `List<Ranking>` a
partir de cette `Map`. Chaque etape est explicite, ce qui la rend facile a suivre pas a pas,
mais on voit surtout de la "plomberie" (creer, remplir, transformer) plutot que l'intention.

La version avec streams (`fightContestUsingStreams`) est plus courte et, une fois qu'on connait
le vocabulaire, elle se lit presque comme une phrase : "regrouper par combattant en additionnant
les points, puis trier". Elle est plus agreable A LIRE une fois comprise, mais plus difficile A
ECRIRE la premiere fois, car `Collectors.groupingBy` et `Collectors.summingInt` demandent de
connaitre l'API des streams, alors que la version boucle ne demande que des notions deja vues
(`for`, `Map`, `if`).

`groupingBy` prend une fonction qui, pour chaque element du stream, calcule sa "cle" de
regroupement (ici, `Ranking::getFighter`). Il produit une `Map` ou chaque cle distincte est
associee a la liste des elements qui partagent cette cle. Combine a un deuxieme collecteur (ici
`Collectors.summingInt`), au lieu de garder cette liste telle quelle, il l'agrege immediatement :
chaque cle est alors associee directement a la somme des points de tous les `Ranking` qui lui
correspondent, ce qui evite d'avoir a reparcourir la liste ensuite.
