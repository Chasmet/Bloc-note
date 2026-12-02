# Ergonomie — 2 décembre 2026

Branche de correction basée sur la branche commerciale (package com.sync30.mesnotesdossiers, cible API 36). Défaut observé sur Honor Android 16 : recouvrement par les barres système. Correctif SafeArea sur accueil, éditeur et accès premium, navigation à deux lignes, menu de réglages défilable, retour masqué hors dossier, compteur de la vue courante et grille adaptative. Aucun changement SQLite, Billing, package, permissions ou signature. L'APK personnelle main n'est pas touchée.

Validation à effectuer : compilation CI, émulateur API 36 en navigation trois boutons et gestes, API 29, clavier ouvert, clair/sombre et grande police, création/édition/recherche/dossiers, import/export et préservation d'une base existante. Contrôler l'AAB commercial signé et versionCode supérieur au dernier import Play. Ne pas publier avant validation. Aucun test appareil ni publication revendiqués à ce stade.
