# Comment configurer BestShop ? 🛎️

Une fois le plugin télécharger sur votre serveur minecraft, découvrez comment le configuré ci-dessous ! Si vous n'avez pas encore téléchargé le plugin et vous n'y arrivez pas, consultez [cet article du wiki](Download-Procedure.md).

## 🎗️ Configuration des Catégories

Le plugin vous permet de configuré des **catégories d'item**. Elle permettent de classé par "thème" vos différents items & blocks. Vous pourrez par exemple avoir une catégorie "Blocks" qui contiendra les blocks classique de minecraft.

**Voici la structure d'une catégorie :**

```
"blocks":
    name: "Catégorie ・ Blocks"
    icon: "BRICK"

    position: 1

    permission: true
```

- **"blocks**" : C'est le nom de la catégorie. Il ne s'affichera pas de tel sorte dans le menu, mais il permettera de donner une identité à la catégorie.

- **name** : C'est le nom d'affichage de votre catégorie. Vous pouvez afficher ce que vous voulez ! Pour utiiser des couleurs, vous devez utiliser la syntaxe _MiniMessageAPI_ (documentation [ici](https://docs.papermc.io/adventure/minimessage/format/)).

- **icon** : Cet élément determine l'icone de votre catégorie, cet à dire le block / items qui la représentera. Vous devez impérativement indiqué le nom des items / blocks en **majuscules** avec des underscores (_) à la place des espaces.

- **position** : Le nombre saisi determinera la poisition de la catégorie dans le menu. Vous pouvez placeer vos catégories où vous voulez, même si elles se suivent pas. (Précision pour les développeurs : La première position commence à 1, pas à 0)

- **permission** : Par défaut la valeur est sur _"true"_. Vous pouvez choisir si la catégorie peut être ouverte seulement si le  joueur dispose de cette permission. Si l'option est activée, le plugin générera automatiquement une permission qui suivra la strcture suivante _"bestshop.open.<category_name>"._

___

```
categories:
```
_Voici la section YML dans la quelle vous devrez mettre vos **catégories**._

___

Maintenant, voici un exemple complet avec **2 catégories** différentes mise une à la suite de l'autre. Elles seront dans la section "categories" :

```
categories:
  "blocks":
    name: "Catégorie ・ Blocks"
    icon: "BRICK"

    position: 1

    permission: true

  "utilities":
    name: "Catégorie ・ Utilitaires"
    icon: "REDSTONE"

    position: 2

    permission: true
```
_Ces 2 catégories font partie de la configuration par défaut du plugin. Elles seront automatiquement dans votre fichier._

## 💐 Configuration des Items

Le plugin vous permet aussi de configurer les items de votre shop ! Vous pourrez séléctionné une **catégorie** et les **items** prendront leurs places automatiquement.

**Voici la strcture d'un item :**

```
1:
    material: "OAK_WOOD"
    category: "blocks"

    purchase-price: 100
    selling-price: 10
```

- **1** : Le chiffre 1 désigne sur cet exemple l'id de l'item. Il vous suffit de défnit une chifrre / nombre différent pour chaque item. Vous verrez plus en détail comment utilsié ces id dans l'exemple final.

- **material** : Le matériaux saisi correspond à l'item / block qui vous metterai dans le shop. Comme pour les catégories, saisissez les noms en **majuscules** et mettez des underscores pour les espaces.

- **category** : La fameuse catégorie ! Entrez ici le nom de votre catégorie, mais attention ! N'indiquez pas le **nom d'affichage** mais bien le nom interne qui permet d'identifier la catégorie.

- **purchase-price** : Indiquez ici le prix de vente de l'objet, c'est à dire le prix que devra débourser un joueur à l'unité. Si vous mettez zéro, le plugin indiquera que l'objet n'est pas achetable.

- **selling-price** : Indiquez ici le prix d'achat de l'objet, c'est à dire la valeur d'argent que pourra gagner le joueurs à l'unité en vendant celui-ci. Si vous mettez zéro, le plugin indiquera que l'objet n'est pas vendable.

___

```
items:
```
_Voici la section YML dans la quelle vous devrez mettre vos **items**._

___

Maintenant, voici un exemple complet avec **2 items** différentes mise un à la suite de l'autre. Ils seront dans la section "items" :

```
items:
  1:
    material: "OAK_WOOD"
    category: "blocks"

    purchase-price: 100
    selling-price: 10

  2:
    material: "HOPPER"
    category: "utilities"

    purchase-price: 10000
    selling-price: 500
```
_Ces 2 items font partis de la configuration par défaut du plugin. Ils seront automatiquement dans votre fichier._

## 🎈 Félicitations !

Vous savez maintenant **configuré** le plugin BestShop ! Il vous suffit de rajouter des catégories / items, et le plugin les ajoutera automatiquement !