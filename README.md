# L'Arene — correction

Correction du brief *L'Arene*. Trois ecoles de combat
(Guerrier, Mage, Archer) creent des combattants dont chaque statistique est choisie dans les
bornes de son ecole, puis on les fait s'affronter.

## Organisation des branches

Chaque etape du brief a sa branche, et chacune contient tout ce qui precede : les tests des
etapes anterieures restent verts. Ce README et `REFLEXION.md` grandissent de la meme facon —
sur chaque branche, ils ne parlent que de ce que la branche contient reellement.

| Branche | Contenu |
|---|---|
| `main` | = `correction/etape-1` |
| `correction/etape-1` | hierarchie, validation des bornes, `getInformation()`, tests de construction |
| `correction/etape-2` | `specialAbility()`, `feat()`, `modifier()`, `power()` |
| `correction/etape-3` | `Ranking`, `FightManager.fight1v1` |
| `correction/etape-4` | `Element` et le cycle des affinites |
| `correction/etape-5` | `fightContest`, version boucles et version streams |

## Structure du code

```
src/
  Main.java              cree un combattant de chaque ecole, les affiche, puis les fait
                         s'affronter deux a deux
  main/
    Fighter.java         classe mere abstraite : nom, hp, strength, speed
    Warrior.java         hp 96-106, strength 20-24, speed 8-12, rage 12-18
    Mage.java            hp 88-98,  strength 14-18, speed 18-22, mana 32-48
    Archer.java          hp 90-100, strength 17-21, speed 21-25, precision 20-30
    FightManager.java    fight1v1 : compare deux combattants, renvoie un Ranking
    Ranking.java         ranking d'un duel : le combattant retenu et son ecart de puissance
  test/
    WarriorTest.java     construction valide, refus de chaque borne, valeurs des formules
    MageTest.java
    ArcherTest.java
    FightManagerTest.java  duel gagne par le premier, gagne par le second, match nul
```

Ou vit quoi, et pourquoi :

- **Dans `Fighter`** : ce qui est identique pour les trois ecoles — les trois statistiques de
  base et leurs getters, le helper `validateAttribute`, `getInformation()`, `modifier()`
  (valeur par defaut `speed / 10`) et `power()`.
- **Dans chaque ecole** : ses bornes (constantes `HP_MIN`, `HP_MAX`...), son attribut propre
  avec son getter, ses formules `specialAbility()` et `feat()`, et la redefinition de
  `getInformation()` qui ajoute cet attribut a la description commune.
- **Redefini une seule fois** : `modifier()` chez le `Warrior` (`rage / 4`), la seule ecole a ne
  pas utiliser le defaut.
- **Hors de la hierarchie** : `FightManager` et `Ranking` ne sont pas des combattants et n'heritent
  de rien. Le premier organise les duels, le second porte leur ranking — deux roles que personne
  dans la hierarchie des `Fighter` n'avait a assumer.

## Combattants de reference

Les trois combattants du brief, utilises tels quels dans les tests :

| Combattant | Stats | Capacite | Prouesse | Modif. | Puissance |
|---|---|---|---|---|---|
| Warrior « Bjorn » — hp 100, strength 22, speed 10, rage 15 | 132 | 34 | 5 | 3 | **174** |
| Mage « Lyra » — hp 90, strength 16, speed 20, mana 40 | 126 | 40 | 5 | 2 | **173** |
| Archer « Sylve » — hp 95, strength 19, speed 23, precision 25 | 137 | 32 | 5 | 2 | **176** |

Si vos calculs a la main ne tombent pas sur ces valeurs, relisez le point sur la division
entiere plus bas.

---

# A retenir

## 1. Compiler n'est pas executer

Ce sont deux moments distincts, et confondre les deux fait perdre beaucoup de temps en
debogage.

**Une erreur de compilation empeche le programme d'exister.** Le compilateur refuse de traduire
votre code, il n'y a donc rien a lancer : pas une seule ligne ne s'execute, meme celles qui
etaient parfaitement correctes. Un point-virgule oublie, une methode appelee qui n'existe pas,
un type qui ne correspond pas : le projet ne compile pas, point.

**Une exception, elle, arrive a l'execution.** Le code etait valide, il a compile, le programme
a demarre, et il s'interrompt en cours de route. C'est exactement le cas du `Warrior` cree avec
`hp = 500` : ce code est parfaitement correct du point de vue du compilateur — 500 est bien un
`int`, le constructeur existe et attend bien un `int`. C'est seulement pendant l'execution, au
moment ou la valeur est reellement testee contre les bornes, que le `throw` part.

Comment les distinguer en pratique : une erreur de compilation est signalee **avant** que vous
n'ayez lance quoi que ce soit (souligne en rouge dans IntelliJ, le bouton Run echoue tout de
suite). Une exception s'affiche **pendant** l'execution, sous forme de trace de pile dans la
console, apres que les lignes precedentes se sont deja executees et ont deja affiche leur
ranking.

## 2. Le casse-tete de `assertThrows`

`assertThrows` fonctionne **a l'envers** de toutes les autres assertions, et c'est le piege
numero un de cette etape.

- `assertEquals(100, bjorn.getHp())` : vert si le code donne le bon ranking.
- `assertThrows(IllegalArgumentException.class, () -> new Warrior(...))` : vert si le code
  **echoue**.

Autrement dit : **le test est OK si le code est KO, et KO si le code est OK.** Un test
`hpTooLowThrows` qui passe au rouge ne veut pas dire « le constructeur a plante », il veut dire
l'inverse : le constructeur a **accepte** une valeur qu'il aurait du refuser.

### Le piege dans le piege

`assertThrows` verifie seulement qu'une exception **du bon type** a ete levee. Il ne dit pas
laquelle. Avec quatre attributs a valider et huit tests de bornes par ecole, c'est vite
ingerable : un test cense verifier que `hp` est refuse peut passer au vert parce que c'est la
validation de `speed` qui a leve — par exemple si on s'est trompe en recopiant les valeurs du
test. Le test est vert, il ne teste pas ce qu'on croit, et il resterait vert meme si la
validation de `hp` disparaissait completement.

D'ou l'assertion supplementaire sur le message :

```java
IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
        () -> new Warrior("Bjorn", 95, 22, 10, 15));
assertTrue(error.getMessage().contains("hp"));
```

On ne verifie plus seulement qu'il y a eu une erreur, mais qu'on est bien tombe sur **la
bonne**. C'est aussi ce qui justifie de construire le message a partir du nom de l'attribut
dans `validateAttribute` : sans message parlant, il n'y a rien a assertionner.

## 3. Ne pas oublier les getters

Les attributs d'un objet doivent etre **prives** : `private final int hp;`. C'est
l'encapsulation — personne ne peut les lire ni les modifier directement depuis l'exterieur de
la classe.

La consequence est tres concrete : sans getter, votre objet est une boite noire. Le `Main` ne
peut rien afficher, et surtout **les tests ne peuvent rien verifier**. Le code compile
parfaitement, il ne sert juste a rien. C'est pour ca que `constructsWithValidValues` a besoin
de `getName()`, `getHp()`, `getStrength()`, `getSpeed()` et du getter de l'attribut propre.

Ou les placer suit la meme logique que le reste :

- dans `Fighter`, les getters des attributs communs (`getName`, `getHp`, `getStrength`,
  `getSpeed`) ;
- dans chaque ecole, le getter de son attribut propre (`getRage`, `getMana`, `getPrecision`),
  parce que cet attribut n'existe que la.

La combinaison `private` + `final` + getter donne exactement ce qu'on veut ici : une valeur
fixee une fois pour toutes a la construction, lisible partout, modifiable nulle part.

## 4. `super(...)` s'execute avant votre validation

L'appel au constructeur de la classe mere passe **toujours** en premier, c'est impose par Java.
Les champs sont donc bien affectes, *puis* la validation leve.

L'objet a moitie initialise a bien existe une fraction de seconde. Mais comme le constructeur
ne se termine jamais, aucune reference n'est rendue a l'appelant : la variable n'est jamais
affectee, et le ramasse-miettes recupere l'objet. Du point de vue du programme, ce combattant
invalide n'a jamais existe.

C'est la question de reflexion de l'etape 1, detaillee dans `REFLEXION.md`.

## 5. `power()` reste dans la classe abstraite

C'est le reflexe qu'on voit le plus souvent : « `specialAbility()` et `feat()` changent d'une
ecole a l'autre, donc `power()` change aussi, donc il faut le recopier dans `Warrior`, `Mage` et
`Archer` ». C'est exactement l'inverse : **le fait que ces methodes changent est precisement ce
qui permet de laisser `power()` dans la mere.**

`power()` est donc ecrit **une seule fois**, dans `Fighter` :

```java
public int power() {
    return hp + strength + speed + specialAbility() + feat() + modifier();
}
```

Son texte ne change jamais. Pourtant il donne 174 pour Bjorn, 173 pour Lyra et 176 pour Sylve.

Ce qui varie d'une ecole a l'autre, ce n'est pas la **formule** de la puissance — « les trois
stats de base, plus la capacite, plus la prouesse, plus le modificateur » est vrai pour tout le
monde — ce sont seulement les **valeurs** que rendent `specialAbility()`, `feat()` et
`modifier()`. Or ces trois methodes sont deja au bon endroit : abstraites ou redefinies dans
chaque fille. `power()` n'a donc rien a savoir de plus, il se contente de les appeler.

La mecanique : quand `power()` appelle `specialAbility()`, Java ne regarde pas le type ecrit
dans le code, il regarde le **type reel de l'objet** qui a ete cree avec `new`. Si l'objet est
un `Warrior`, c'est la version `Warrior` qui part, meme si le code qui l'appelle se trouve dans
`Fighter` et ne sait absolument pas ce qu'est un `Warrior`.

```java
Fighter f = new Warrior("Bjorn", 100, 22, 10, 15);
f.power();   // appelle Warrior.specialAbility(), Warrior.feat(), Warrior.modifier()
```

Ce choix ne se fait pas a la compilation mais **a l'execution**, en fonction de l'objet reel :
c'est la liaison dynamique. C'est tout l'interet de la classe abstraite — elle ecrit la partie
commune en s'appuyant sur des methodes qu'elle ne connait pas encore, et ce sont les filles qui
les fourniront.

Ce que montrent les tests : `constructsWithValidValues` attend `power()` = 174 dans
`WarriorTest`, 173 dans `MageTest` et 176 dans `ArcherTest`, alors qu'il n'y a qu'une seule
implementation de `power()` dans tout le projet. Et si demain une quatrieme ecole arrive,
`power()` n'a pas une ligne a changer — il suffit de definir `specialAbility()` et `feat()` dans
la nouvelle classe.

Recopier `power()` dans les trois filles compilerait et donnerait les memes resultats, mais ce
serait trois fois la meme ligne a maintenir : le jour ou la formule evolue, il faut penser aux
trois (et a la quatrieme ecole qu'on vient d'ajouter).

## 6. `abstract` : rendre une methode obligatoire

```java
public abstract int specialAbility();
```

Une methode `abstract` est **declaree sans corps**. La classe mere dit « tout combattant sait
faire ca », sans dire comment. Consequence : **toute classe fille concrete est obligee de la
definir**. Si on oublie, ce n'est pas un bug decouvert plus tard a l'execution — **le projet ne
compile pas** (on revient au point 1). Le compilateur garantit qu'aucun combattant ne peut
exister sans sa formule.

Corollaire : une classe abstraite ne s'instancie pas. `new Fighter(...)` est refuse a la
compilation, et c'est logique — elle est incomplete, il lui manque justement ces methodes.

### La regle de decision

**Chaque methode doit avoir un comportement pour toutes les classes.** Il n'y a que deux facons
d'y arriver, et il faut choisir consciemment :

| Situation | Solution | Exemple |
|---|---|---|
| Un comportement a du sens par defaut pour la plupart des ecoles | methode **concrete** dans la mere, redefinie seulement par les exceptions | `modifier()` = `speed / 10`, redefini uniquement par `Warrior` (`rage / 4`) |
| Aucune valeur par defaut n'aurait de sens | methode **abstract** dans la mere + definition systematique dans chaque fille | `specialAbility()`, `feat()` |

Les deux erreurs a eviter :

- **recopier la meme methode dans les trois filles** : c'est le signe qu'elle appartient a la
  mere ;
- **mettre dans la mere une formule qui ne vaut que pour une ecole** : les deux autres en
  heriteraient a tort.

Cas particulier interessant : `feat()` est abstraite non seulement parce que la formule change,
mais parce qu'elle porte sur `rage`, `mana` ou `precision` — des attributs qui **n'existent
meme pas** dans la classe mere. Elle ne pourrait donc pas y etre ecrite.

## 7. La division entiere tronque

Toutes les formules travaillent sur des `int`. `rage / 4` avec une rage de 15 donne **3**, pas
3,75. Java coupe la partie decimale, il n'arrondit pas. Si vos calculs a la main ne tombent pas
sur les valeurs du tableau de reference, c'est presque toujours ca.

Attention aussi a la priorite des operateurs : `getSpeed() + getStrength() / 2` vaut
`speed + (strength / 2)`, soit 23 + 9 = **32** pour Sylve, et non `(speed + strength) / 2` qui
donnerait 21.

## 8. `static` : une methode qui n'a besoin d'aucun objet

Un `Warrior` doit etre cree avec `new` parce que chaque guerrier a **ses** valeurs : son `hp`, sa
`strength`, sa `rage`, rangees dans ses propres champs. Sans objet, il n'y a rien pour les porter.

`FightManager` n'a rien de tout ca. `fight1v1` ne lit et n'ecrit aucun champ qui lui
appartiendrait : elle prend deux combattants en parametres, compare leur `power()` et renvoie un
`Ranking`. Comme elle n'a besoin d'aucun etat propre, elle n'a pas besoin d'objet pour exister.

```java
Ranking ranking = FightManager.fight1v1(bjorn, lyra);   // aucun new FightManager()
```

La question a se poser devant **chaque** methode, une par une : *ai-je besoin de lire ou de
modifier les attributs d'un objet precis — donc d'utiliser `this` — pour faire ce travail ?* Si
oui, methode d'instance. Si elle se contente de transformer ce qu'on lui donne en parametre, elle
peut etre `static`.

Ce n'est donc pas une propriete de la classe, mais de la methode : une classe qu'on instancie
normalement peut tres bien heberger des methodes `static` a cote de ses methodes d'instance. Les
deux ne s'excluent pas.

Par exemple on pourrait ajouter dans `Warrior` en donne l'exemple. Le cri de guerre est le meme pour tous les guerriers : il ne depend
ni du nom, ni de la rage, ni d'aucun autre champ.

```java
public class Warrior extends Fighter {

    private final int rage;

    public static String makeSound() {       // le cri de l'ecole : aucun champ lu
        return "GRROAWWW ";
    }

    @Override
    public int feat() {                      // depend de rage : il faut un guerrier precis
        return rage / 3;
    }
}
```

Les deux vivent dans la meme classe, et s'appellent de deux facons differentes :

```java
System.out.println(Warrior.makeSound());     // sur la classe : pas besoin de guerrier
System.out.println(bjorn.feat());            // sur l'objet : c'est LA rage de Bjorn
```

On voit bien la frontiere : `makeSound()` pourrait s'ecrire avant meme qu'un seul guerrier
n'existe, `feat()` n'a aucun sens sans savoir de quel guerrier on parle. 

## 9. Renvoyer deux informations a la fois

`fight1v1` doit repondre a deux questions d'un coup : **qui gagne**, et **de combien**. Or une
methode Java ne rend qu'une seule valeur. Les deux reflexes naturels perdent chacun la moitie de
la reponse :

- renvoyer le `Fighter` : on sait qui l'emporte, l'ecart est perdu ;
- renvoyer un `int` : on a l'ecart, on ne sait plus de qui il s'agit.

D'ou `Ranking`, une petite classe dont c'est tout le role : tenir ensemble les deux valeurs qui
n'ont de sens qu'ensemble. Elle est batie comme les combattants — champs `private final`, fixes a
la construction, lus par des getters. Un ranking de duel n'a aucune raison de changer une fois
etabli.

Le reflexe est general et resservira souvent : des qu'une methode doit rendre plusieurs valeurs
liees, on cree le type qui les porte, plutot que de bricoler un tableau ou de faire deux appels
successifs en esperant qu'ils parlent bien du meme duel.