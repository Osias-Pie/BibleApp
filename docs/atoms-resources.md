# Documentation – Atoms & Resources

## 1. Présentation

Ce module organise les ressources bibliques et les composants
élémentaires utilisés dans l'interface de lecture de la Bible.

## 2. Modèle Verse

Le modèle Verse est défini dans :

app/src/main/java/com/isgg/bibleapp/model/Verse.kt

Il contient les propriétés suivantes :

- id : identifiant du verset.
- bookRes : ressource du nom du livre.
- referenceRes : ressource de la référence biblique.
- textRes : ressource du texte du verset.
- translationRes : ressource de la traduction.

Les propriétés de type ressource utilisent l'annotation @StringRes.

## 3. Données sampleVerses

La liste sampleVerses contient six versets de démonstration :

- Jérémie 7:7
- Jean 3:16
- Psaumes 23:1
- Philippiens 4:13
- Jérémie 29:11
- Proverbes 3:5

Chaque élément utilise les identifiants de ressources
définis dans strings.xml.

## 4. Ressources XML

Emplacement :

app/src/main/res/values/strings.xml

Ce fichier centralise notamment :

- Les noms des livres bibliques.
- Les références des versets.
- Les textes bibliques.
- Les labels des actions de l'interface.
- Les messages de notification.

## 5. Composants Atom

Emplacement :

app/src/main/java/com/isgg/bibleapp/ui/atoms/VerseAtoms.kt

Les composants élémentaires observés comprennent :

- VerseReferenceBadge : affiche une référence biblique.
- VerseBookTitle : affiche le nom du livre.

Ces composants sont destinés à être réutilisés
dans les éléments de l'interface.

## 6. Organisation

La séparation entre les ressources XML, le modèle Verse
et les composants Atom facilite la réutilisation,
la maintenance et l'évolution de l'interface.
