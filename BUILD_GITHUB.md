# Build GitHub

Le workflow est dans `.github/workflows/build.yml`.

Le précédent build échouait parce que le projet demandait :
`io.papermc.paper:paper-api:26.2-R0.1-SNAPSHOT`,
coordonnée Maven introuvable.

La version Maven est maintenant centralisée dans le `pom.xml` parent :
`1.21.11-R0.1-SNAPSHOT`.

Après push sur `main` :
GitHub → Actions → Build Civilisation RP → Artifact `CivilisationRP-Java25`.

Attention : le numéro affiché par le serveur Paper et la coordonnée Maven de l'API Paper ne sont pas nécessairement identiques.

## V7
Correction de l'appel au constructeur `CivilisationApi(Database)` dans Core.
