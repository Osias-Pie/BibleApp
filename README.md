# Bible App (TP1 ISGG, Licence 3)

Écran de lecture dynamique d'une liste de versets en Jetpack Compose (Material 3),
selon l'approche Atomic Assembly et le flux de données unidirectionnel (UDF).

## Membres du groupe

| Membre | Branche | Tâches |
|---|---|---|
| ADJALA Odile | `feat/atoms-resources` | `strings.xml` (Jérémie 7:7 + 5 versets + labels UI), modèle `Verse` + `sampleVerses`, atoms + previews, thème |
| AGUIAH-DAHO Rich-christ | `feat/molecules` | `VerseHeaderMolecule`, `VerseActionsRow` (stateless, lambdas UDF) + previews |
| KPASSI Gildas | `feat/verse-card` | `VerseCard` (Material 3 Card, `weight(1f)`) + preview |
| LANTONKPODE Osias-Pie | `feat/reading-screen` | `BibleReadingScreen` (Scaffold, TopAppBar, innerPadding, LazyColumn), `MainActivity`, README |

## Architecture

```
app/src/main/java/com/isgg/bibleapp/
├── MainActivity.kt          # état (favoris) + gestion des événements (partage, copie)
├── model/Verse.kt           # data class Verse + List<Verse> via R.string
└── ui/
    ├── atoms/               # VerseReferenceBadge, VerseBookTitle, VerseTranslationLabel, VerseBodyText, ActionIconAtom
    ├── molecules/           # VerseHeaderMolecule, VerseActionsRow
    ├── components/          # VerseCard
    ├── screens/             # BibleReadingScreen
    └── theme/               # Color, Type, Theme (Material 3)
```

Atoms -> Molecules -> VerseCard -> BibleReadingScreen (Scaffold)

## Choix techniques

- **UI = f(State)** : l'écran reçoit `verses: List<Verse>` et génère les cartes avec `LazyColumn` + `items()`. Ajouter un `Verse` dans `sampleVerses` suffit à l'afficher.
- **State Hoisting / UDF** : tous les composants sont stateless. L'état des favoris vit dans `MainActivity` et descend par paramètres ; les clics remontent par lambdas.
- **Modifier** : dans `VerseReferenceBadge`, l'ordre `clip -> background -> padding` donne un fond arrondi avec le texte à l'intérieur.
- **weight(1f)** : dans l'en-tête, la colonne livre/traduction prend l'espace restant, le badge reste collé à droite sans chevauchement.
- **Boutons Material 3** : `IconButton` (favori, partage) et `TextButton` (copier).
- **Accessibilité** : chaque icône a un `contentDescription` issu de `strings.xml`.

## Capture d'écran

![Écran final](screenshot.png)
