# GestionDesVelos
## Système de gestion de vélos en libre-service

**Projet universitaire – Programmation orientée objet (Java)**

---

## 1. Présentation du projet

GestionDesVelos est une application de bureau développée en Java avec l'interface graphique . Elle permet de gérer un système de vélos en libre-service à travers une interface simple et centralisée.

L'application permet de gérer les utilisateurs, les vélos, les stations ainsi que les locations. Les données sont enregistrées automatiquement afin de les conserver après la fermeture de l'application.

## 2. Prérequis

- Java 21 (JRE ou JDK) installé sur l'ordinateur.
- Système d'exploitation Windows, macOS ou Linux.
- Aucun IDE n'est nécessaire pour exécuter le fichier JAR.

Pour vérifier la version de Java, ouvrir un terminal (ou l'invite de commandes sous Windows) et exécuter :

```bash
java -version
```

## 3. Lancement de l'application

1. Extraire le contenu de l'archive ZIP dans un dossier.
2. Vérifier que le fichier `GestionDesVelos.jar` est présent.
3. Ouvrir un terminal ou une invite de commandes dans ce dossier.
4. Exécuter la commande :

```bash
java -jar GestionDesVelos.jar
```

Sous Windows, il est également possible de créer un raccourci ou un fichier `.bat` contenant :

```bat
@echo off
cd /d "%~dp0"
java -jar GestionDesVelos.jar
pause
```

En cas de problème au lancement, vérifier que Java 21 est correctement installé et accessible depuis le terminal.

## 4. Fonctionnalités

### 4.1 Gestion des utilisateurs
Cette section permet de :
- Ajouter un utilisateur ou un abonné.
- Afficher la liste des utilisateurs.
- Rechercher un utilisateur par son identifiant.
- Supprimer un utilisateur lorsque les règles de gestion le permettent.

Les informations d'un abonné comprennent notamment son identité, son âge, son type d'abonnement et son solde.

### 4.2 Gestion des vélos
Cette section permet de :
- Ajouter un vélo.
- Choisir sa catégorie : classique, électrique ou tout-terrain.
- Consulter la liste des vélos.
- Rechercher un vélo par identifiant.
- Supprimer un vélo lorsque celui-ci n'est pas en cours de location.

Les caractéristiques demandées dépendent de la catégorie du vélo.

### 4.3 Gestion des stations
Cette section permet de :
- Ajouter et afficher des stations.
- Rechercher une station par identifiant.
- Supprimer une station lorsqu'elle ne contient plus de vélos.
- Ajouter un vélo à une station.
- Retirer un vélo d'une station.

La capacité maximale d'une station est prise en compte.

### 4.4 Gestion des locations
Cette section permet de :
- Louer un vélo à un abonné.
- Calculer le coût de la location selon le tarif horaire et la durée.
- Vérifier une location.
- Retourner un vélo.

Les règles de gestion contrôlent notamment la disponibilité du vélo et le solde de l'abonné.

## 5. Tableau de bord

La fenêtre principale affiche le nombre d'utilisateurs, de vélos et de stations enregistrés.

- **Actualiser** : met à jour les statistiques affichées.
- **Quitter** : enregistre les données puis ferme l'application.

Les statistiques sont également actualisées à la fermeture des fenêtres de gestion.

## 6. Sauvegarde des données

Les données sont sauvegardées automatiquement lors de la fermeture normale de l'application, à l'aide du bouton **Quitter** ou du bouton de fermeture de la fenêtre principale.

Le fichier de sauvegarde utilisé est :

```text
systeme_velos.dat
```

**Important :**
- Conserver `systeme_velos.dat` dans le même dossier que le fichier JAR.
- Ne pas supprimer ni déplacer ce fichier si l'on souhaite conserver les données enregistrées.
- Pour éviter toute perte de données, fermer l'application normalement avec le bouton **Quitter**.
- Pour transférer les données vers un autre ordinateur, copier également le fichier `systeme_velos.dat`.

Si le fichier de sauvegarde est absent, l'application démarre avec un système vide et crée une nouvelle sauvegarde lors de la prochaine fermeture.

## 7. Structure du projet

Le projet Java est organisé en plusieurs packages :

- `app` : classe de lancement de l'application.
- `model` : classes métier, gestion du système et sauvegarde des données.
- `ui` : fenêtres et interface graphique .
- `exceptions` : exceptions personnalisées utilisées pour gérer les erreurs métier.

Le dossier du projet contient les fichiers sources Java. Le fichier `GestionDesVelos.jar` permet de lancer l'application sans ouvrir l'IDE.

## 8. Conseils d'utilisation

- Saisir les identifiants sans les laisser vides.
- Respecter les valeurs numériques demandées (âge, tarif, capacité, durée, etc.).
- Créer un abonné avant de lui attribuer une location.
- Ajouter les vélos et les stations avant de gérer leur affectation.
- Fermer l'application avec **Quitter** pour sauvegarder les modifications.

---

**Fin du guide d'utilisation**

Projet universitaire – GestionDesVelos by REFSI MERIEM 222231332501
