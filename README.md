# Lab 11 — Conteneurisation de Spring Boot avec Podman

## Projet Spring Boot

![Java et Podman dans VS Code](captures/01-prerequis.png)

Le terminal confirme la présence de Java 17 et de Podman.

![Projet Spring Initializr](captures/02-initializr.png)

L’archive Spring Initializr est téléchargée puis extraite dans le dossier du lab.

![Configuration Maven dans VS Code](captures/03-pom.png)

Le projet utilise Spring Boot 4.2.1 avec Java 17 et Spring Web.

![Classe principale dans VS Code](captures/04-application.png)

DemoApplication démarre l’application Spring Boot.

![Contrôleur REST dans VS Code](captures/05-controleur.png)

La route /hello renvoie le message demandé.

![Configuration de Spring Boot](captures/06-configuration.png)

Le port 8080 est utilisé par défaut.

![Maven Wrapper dans le terminal](captures/07-maven.png)

Le wrapper lance Maven avec Java 17.

## Exécution locale et création du JAR

![Démarrage local avec Maven](captures/08-run-local.png)

Spring Boot démarre son serveur sur le port 8080.

![Page locale dans Chrome](captures/09-hello-local.png)

La route /hello répond pendant l’exécution avec Maven.

![Construction du JAR dans VS Code](captures/10-package.png)

Maven compile et empaquette l’application.

![Fichier JAR généré](captures/11-jar.png)

Le JAR exécutable est présent dans le dossier target.

![Lancement du JAR autonome](captures/12-execution-jar.png)

Java démarre l’application directement depuis le JAR.

![Réponse du JAR dans Chrome](captures/13-hello-jar.png)

La route /hello répond avec le JAR autonome.

## Première image

![Dockerfile simple dans VS Code](captures/14-dockerfile.png)

L’image Temurin JDK 17 reçoit le JAR et définit sa commande de démarrage.

![Construction de la première image](captures/15-build-simple.png)

Podman construit et tague l’image 1.0.

![Première image dans Podman](captures/16-image.png)

L’image 1.0 est disponible localement.

![Démarrage du conteneur Spring Boot](captures/17-run.png)

Le port 8080 du conteneur est publié en local.

![Réponse du conteneur dans Chrome](captures/18-hello-conteneur.png)

Le conteneur sert la même route /hello.

![État et port du conteneur](captures/19-inspect.png)

Podman affiche le conteneur actif et le port publié.

## Variable d’environnement et logs

![Route greet dans VS Code](captures/20-greeting-code.png)

La route /greet lit GREETING et utilise Bonjour par défaut.

![Nouveau JAR](captures/21-repackage.png)

Maven reconstruit le JAR contenant la route /greet.

![Reconstruction de l’image](captures/22-rebuild.png)

La nouvelle image contient le JAR mis à jour.

![Arrêt et suppression du premier conteneur](captures/23-stop.png)

Le premier conteneur est supprimé avant de relancer l’image.

![Lancement avec GREETING](captures/24-env.png)

La variable GREETING reçoit la valeur Salut.

![Message personnalisé dans Chrome](captures/25-salut.png)

La route /greet affiche « Salut depuis Spring Boot! ».

![Logs Spring Boot](captures/26-logs.png)

Les logs montrent le démarrage du serveur et du contrôleur.

![Suppression du conteneur de test](captures/27-nettoyage.png)

Le conteneur est arrêté et supprimé après le test.

## Image multi-stage

![Dockerfile multi-stage dans VS Code](captures/28-multi-stage.png)

Maven construit le JAR et l’image finale Temurin JRE 17 l’exécute.

![Fichier .dockerignore dans VS Code](captures/29-ignore.png)

Le JAR local et les fichiers inutiles sont exclus du contexte de construction.

![Construction de l’image 2.0](captures/30-build-optimise.png)

Podman construit les deux étapes et tague l’image finale.

![Comparaison des tailles](captures/31-tailles.png)

L’image passe de 365 Mo à 212 Mo lors de la comparaison.

![Démarrage de l’image optimisée](captures/32-run-optimise.png)

L’image 2.0 démarre avec la valeur de salutation par défaut.

![Valeur par défaut dans Chrome](captures/33-bonjour.png)

La route /greet affiche « Bonjour depuis Spring Boot! ».

![Arrêt du conteneur optimisé](captures/34-arret-final.png)

Le port local est libéré pour le test PostgreSQL.

## Connexion PostgreSQL

![Vérification JDBC dans VS Code](captures/35-jdbc.png)

L’application vérifie la connexion lorsque les variables de la base sont fournies.

![Image avec le pilote PostgreSQL](captures/36-build-jdbc.png)

L’image 2.0 est reconstruite avec le pilote JDBC.

![Création du réseau privé](captures/37-reseau.png)

Le réseau demo-net relie Spring Boot et PostgreSQL.

![Démarrage de PostgreSQL](captures/38-postgres.png)

Le conteneur PostgreSQL initialise la base mydb sur le réseau privé.

![État de PostgreSQL](captures/39-postgres-pret.png)

PostgreSQL accepte les connexions.

![Lancement de l’application avec PostgreSQL](captures/40-app-db.png)

Les variables d’environnement désignent la base pg-demo.

![Connexion vérifiée dans les logs](captures/41-connexion-db.png)

Spring Boot confirme sa connexion à la base mydb.

![Application connectée dans Chrome](captures/42-app-db.png)

La route /hello répond après la connexion à PostgreSQL.

![Nettoyage de l’environnement de test](captures/43-fin.png)

Les conteneurs du lab et leur réseau sont retirés.
