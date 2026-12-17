# Mon Jardin Budget pour Android

Ce dossier contient l'application Android complète (fichier .apk à fabriquer une fois).
L'application fonctionne sans connexion internet et sans compte : les données restent sur le téléphone.

## Méthode 1 : GitHub (gratuit, rien à installer, donne un lien de téléchargement)

1. Créez un compte gratuit sur https://github.com
2. Créez un nouveau dépôt **public** (bouton « New repository »), nom : `mon-jardin-budget`.
3. Dans le dépôt, cliquez sur « uploading an existing file » et glissez **tout le contenu** de ce dossier
   (y compris le dossier `.github`, qui est parfois caché : sur Mac, Cmd+Maj+. pour l'afficher ;
   sur Windows, Affichage > Éléments masqués).
4. Cliquez sur « Commit changes ». GitHub fabrique l'APK tout seul en 3 à 5 minutes (onglet « Actions »).
5. Le lien de téléchargement, à envoyer à qui vous voulez (sans compte nécessaire) :

   `https://github.com/VOTRE-NOM/mon-jardin-budget/releases/latest/download/MonJardinBudget.apk`

## Méthode 2 : Android Studio (sur un ordinateur)

1. Installez Android Studio (gratuit) : https://developer.android.com/studio
2. Fichier > Ouvrir > choisissez ce dossier.
3. Menu Build > Build App Bundle(s) / APK(s) > Build APK(s).
4. L'APK se trouve dans `app/build/outputs/apk/`.

## Installer l'APK sur le téléphone

1. Ouvrez le lien (ou le fichier) MonJardinBudget.apk sur le téléphone.
2. Android demande d'autoriser l'installation depuis Chrome ou Fichiers : acceptez pour cette fois.
3. Touchez « Installer ». L'icône fleur apparaît sur l'écran d'accueil.

Si Play Protect affiche un avertissement (application non publiée sur le Play Store), touchez
« Plus de détails » puis « Installer quand même ».

## Sauvegarde

Dans l'onglet **Moi**, « Copier mon code de sauvegarde » permet de garder ou transférer ses données.
