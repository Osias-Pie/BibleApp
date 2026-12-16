   BibleApp – TP ISGG (Licence 3)

1. Présentation du projet

Élément| Description
Nom du projet| BibleApp
Cadre académique| TP ISGG – Licence 3
Type d'application| Application mobile Android
Langage de programmation| Kotlin
Interface graphique| Jetpack Compose et Material 3
Architecture initiale| Atomic Design / Atomic Assembly
Gestion des données| Flux de données unidirectionnel (UDF)

BibleApp est une application mobile Android développée en Kotlin avec Jetpack Compose et Material 3. Elle permet aux utilisateurs de consulter et de lire des versets bibliques à travers une interface moderne, dynamique et intuitive.

Le développement initial s'appuie sur l'approche Atomic Design / Atomic Assembly et sur le principe du flux de données unidirectionnel (UDF).

L'application a ensuite évolué pour intégrer plusieurs fonctionnalités, notamment la lecture biblique, la recherche de versets, la gestion des favoris et la navigation entre les différents écrans.

2. Membres du groupe et répartition des tâches

N°| Membre| Branche initiale| Contributions et responsabilités
1| ADJALA Odile| "feat/atoms-resources"| Création des ressources "strings.xml", du modèle "Verse", des données "sampleVerses", des composants atomiques, des previews et du thème Material 3. Participation au développement des écrans Recherche et Favoris. Participation à la génération et aux tests des fichiers APK et AAB.
2| AGUIAH-DAHO Rich-christ| "feat/molecules"| Développement de "VerseHeaderMolecule" et "VerseActionsRow", composants stateless avec gestion des événements par lambdas UDF, ainsi que leurs previews.
3| KPASSI Gildas| "feat/verse-card"| Développement de "VerseCard" avec Material 3 Card et preview. Participation à l'évolution et à l'intégration des fonctionnalités de l'application. Participation à la génération des fichiers APK et AAB et ajout de ces fichiers au dépôt GitHub.
4| LANTONKPODE Osias-Pie| "feat/reading-screen"| Développement de "BibleReadingScreen", "MainActivity", du Scaffold, de TopAppBar, de innerPadding et de LazyColumn.

3. Architecture du projet

Couche| Composants| Rôle
Atoms| "VerseReferenceBadge", "VerseBookTitle", "VerseTranslationLabel", "VerseBodyText", "ActionIconAtom"| Composants élémentaires de l'interface.
Molecules| "VerseHeaderMolecule", "VerseActionsRow"| Regroupement de plusieurs composants atomiques.
Components| "VerseCard"| Regroupement de composants pour former une carte de verset réutilisable.
Screens| "BibleReadingScreen"| Construction des écrans complets de l'application.
Theme| "Color", "Type", "Theme"| Gestion des couleurs, des typographies et des styles Material 3.

Organisation architecturale :

"Atoms → Molecules → VerseCard → BibleReadingScreen"

4. Fonctionnalités de l'application

N°| Fonctionnalité| Description
1| Lecture biblique| Consultation des versets bibliques.
2| Livres et chapitres| Navigation entre les livres et les chapitres.
3| Affichage dynamique| Présentation des versets dans une interface adaptée.
4| Recherche| Recherche de versets bibliques.
5| Favoris| Ajout et consultation des versets favoris.
6| Navigation| Passage d'un écran à un autre.
7| Partage et copie| Partage et copie des versets.
8| Taille des caractères| Modification de la taille du texte.
9| Sauvegarde locale| Conservation des données sur l'appareil.
10| Personnalisation| Écran de démarrage et personnalisation de l'interface.

5. Technologies et outils utilisés

Technologie / Outil| Utilisation
Kotlin| Langage de programmation principal.
Android Studio| Environnement de développement.
Jetpack Compose| Création des interfaces utilisateur.
Material 3| Composants et styles graphiques.
Room Database| Persistance locale des données.
DataStore| Sauvegarde des préférences utilisateur.
ViewModel| Gestion des états et de la logique des écrans.
LazyColumn| Affichage des listes de versets.
Git| Gestion des versions du code.
GitHub| Hébergement et collaboration sur le projet.

6. Gestion des états et des données

Principe| Description
UDF| Les événements remontent vers les éléments responsables de leur traitement et les états sont transmis à l'interface.
UI = f(State)| L'interface est construite en fonction de l'état des données.
ViewModel| Assure la gestion des états et des événements.
Room| Permet de conserver les données localement.
DataStore| Conserve les préférences de l'utilisateur.

7. Historique des contributions GitHub

Pull Request| Description| Auteur de la Pull Request
PR #1| Ajout d'une preview de VerseCard en état favori.| KPASSI Gildas
PR #2| Développement des composants moléculaires.| AGUIAH-DAHO Rich-christ
PR #3| Documentation des modèles, ressources et composants atomiques.| ADJALA Odile
PR #4| Évolution et intégration des fonctionnalités de l'application.| KPASSI Gildas
PR #5| Ajout des fichiers APK et AAB au dépôt GitHub.| KPASSI Gildas

Remarque : l'auteur d'une Pull Request est le compte qui l'a publiée. Cela ne signifie pas nécessairement qu'il est l'unique personne ayant participé aux fonctionnalités concernées.

8. Fichiers de distribution

Fichier| Format| Description
"BibleApp.apk"| APK| Fichier permettant d'installer et de tester l'application sur un appareil Android compatible.
"BibleApp.aab"| AAB| Format Android App Bundle destiné à la distribution de l'application.

La génération et les tests des fichiers APK et AAB ont été réalisés avec la participation de KPASSI Gildas et ADJALA Odile.

9. Capture d'écran de l'application

Aperçu| Description
"screenshot.png"| Capture d'écran présentant l'interface de l'application BibleApp.

"Écran de BibleApp" (screenshot.png)

10. Conclusion

Élément| Bilan
Objectif| Concevoir une application mobile biblique moderne.
Compétences acquises| Développement Android, Kotlin, Jetpack Compose et gestion des données.
Travail en équipe| Répartition des tâches, collaboration et intégration du code.
Gestion du projet| Utilisation de Git et GitHub pour le suivi des contributions.
Résultat| Une application biblique intégrant la lecture, la recherche, les favoris et plusieurs autres fonctionnalités.

Projet réalisé en groupe dans le cadre du TP ISGG – Licence 3.