BibleApp – TP ISGG (Licence 3)

1. Présentation du projet

BibleApp est une application mobile Android développée en Kotlin avec Jetpack Compose et Material 3, dans le cadre du TP de Licence 3 à l'ISGG.

L'objectif du projet est de concevoir une application biblique permettant aux utilisateurs de consulter et de lire des versets bibliques à travers une interface moderne, dynamique et intuitive.

Le développement initial s'appuie sur l'approche Atomic Design / Atomic Assembly et sur le principe du flux de données unidirectionnel (UDF).

L'application a ensuite évolué pour intégrer plusieurs fonctionnalités, notamment la lecture biblique, la recherche de versets, la gestion des favoris et la navigation entre les différents écrans.

2. Membres du groupe et répartition des tâches

Membre| Branche initiale| Contributions
ADJALA Odile| "feat/atoms-resources"| Création des ressources "strings.xml", modèle "Verse", données "sampleVerses", composants atomiques, previews et thème Material 3. Participation au développement des écrans Recherche et Favoris. Participation à la génération et aux tests des fichiers APK et AAB.
AGUIAH-DAHO Rich-christ| "feat/molecules"| Développement de "VerseHeaderMolecule" et "VerseActionsRow", composants stateless avec gestion des événements par lambdas UDF, ainsi que leurs previews.
KPASSI Gildas| "feat/verse-card"| Développement de "VerseCard" avec Material 3 Card et preview. Participation à l'évolution et à l'intégration de l'application, ainsi qu'à la génération des fichiers APK et AAB et à leur ajout sur GitHub.
LANTONKPODE Osias-Pie| "feat/reading-screen"| Développement de "BibleReadingScreen", "MainActivity", Scaffold, TopAppBar, innerPadding et LazyColumn.

3. Architecture initiale du projet

L'architecture initiale est organisée en plusieurs couches selon l'approche Atomic Assembly.

app/src/main/java/com/isgg/bibleapp/
│
├── MainActivity.kt
│
├── model/
│   └── Verse.kt
│
└── ui/
    ├── atoms/
    │   ├── VerseReferenceBadge
    │   ├── VerseBookTitle
    │   ├── VerseTranslationLabel
    │   ├── VerseBodyText
    │   └── ActionIconAtom
    │
    ├── molecules/
    │   ├── VerseHeaderMolecule
    │   └── VerseActionsRow
    │
    ├── components/
    │   └── VerseCard
    │
    ├── screens/
    │   └── BibleReadingScreen
    │
    └── theme/
        ├── Color
        ├── Type
        └── Theme

Organisation des composants

- Atoms : composants élémentaires de l'interface.
- Molecules : regroupement de plusieurs composants atomiques.
- Components : composants plus complexes, comme VerseCard.
- Screens : écrans complets de l'application.
- Theme : gestion des couleurs, typographies et styles Material 3.

Le principe architectural est :

Atoms → Molecules → VerseCard → BibleReadingScreen

4. Fonctionnalités de l'application

Au cours de son évolution, BibleApp a intégré les fonctionnalités suivantes :

1. Lecture des versets bibliques.
2. Consultation des livres et des chapitres.
3. Affichage dynamique des versets.
4. Recherche de versets bibliques.
5. Ajout et consultation des versets favoris.
6. Navigation entre les différents écrans.
7. Partage et copie des versets.
8. Modification de la taille des caractères.
9. Sauvegarde locale des données.
10. Écran de démarrage et personnalisation de l'interface.

5. Choix techniques

Jetpack Compose et Material 3

Jetpack Compose permet de construire l'interface Android à partir de composants déclaratifs. Material 3 fournit les composants graphiques et les styles utilisés dans l'application.

Atomic Assembly

L'approche Atomic Assembly permet de diviser l'interface en composants réutilisables et faciles à maintenir.

Flux de données unidirectionnel (UDF)

Le principe UDF permet de faire circuler les états vers les composants et de transmettre les événements vers les éléments responsables de leur traitement.

Room Database

Room est utilisé pour assurer la persistance locale des données bibliques et des favoris.

DataStore

DataStore permet notamment de sauvegarder les préférences de l'utilisateur, comme la taille des caractères.

ViewModel

Les ViewModels assurent la gestion des états et des événements associés aux différents écrans.

LazyColumn

LazyColumn permet d'afficher efficacement les listes de versets.

6. Gestion des états et des données

L'application suit le principe :

UI = f(State)

Les interfaces affichent les données reçues et se mettent à jour en fonction des changements d'état.

Les événements utilisateur sont transmis aux éléments responsables de leur traitement.

Cette organisation permet de séparer la logique de l'application de la présentation graphique.

7. Historique des contributions GitHub

Le développement du projet a été organisé à travers différentes branches et Pull Requests.

Pull Request| Description| Auteur de la PR
PR #1| Ajout d'une preview de VerseCard en état favori| KPASSI Gildas
PR #2| Développement des composants moléculaires| AGUIAH-DAHO Rich-christ
PR #3| Documentation des modèles, ressources et composants atomiques| ADJALA Odile
PR #4| Évolution et intégration des fonctionnalités de l'application| KPASSI Gildas
PR #5| Ajout des fichiers APK et AAB au dépôt| KPASSI Gildas

Important : l'auteur d'une Pull Request correspond au compte qui l'a publiée. Il ne représente pas nécessairement toutes les personnes ayant participé au développement ou aux tests. Les contributions collectives sont donc également précisées dans la répartition des tâches.

8. Fichiers de distribution

Le projet comprend deux formats de distribution Android :

- BibleApp.apk : fichier d'installation permettant de tester l'application sur un appareil Android compatible.
- BibleApp.aab : format Android App Bundle destiné à la distribution de l'application.

La génération et les tests de ces fichiers ont été réalisés avec la participation de KPASSI Gildas et ADJALA Odile.

9. Capture d'écran de l'application

La capture d'écran suivante présente l'interface finale de BibleApp.

"Écran final de BibleApp" (screenshot.png)

10. Technologies utilisées

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Room Database
- DataStore
- ViewModel
- Git
- GitHub

11. Conclusion

Le projet BibleApp a permis de mettre en pratique les principes de développement d'applications Android modernes avec Kotlin et Jetpack Compose.

Le travail en équipe a permis de répartir les responsabilités entre les membres, de développer des composants réutilisables, d'intégrer plusieurs fonctionnalités et de produire des fichiers destinés aux tests de l'application.

Ce projet constitue une expérience pratique de conception, de développement, de collaboration avec Git et GitHub et de distribution d'une application Android.

---

Projet réalisé en groupe dans le cadre du TP ISGG – Licence 3.