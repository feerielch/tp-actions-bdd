# TP3 GitHub Actions : réponses

**Q1. Job et étape (step) ?**
Un job est un ensemble d'étapes exécutées sur un même runner. Une étape est une action unitaire du job (une commande `run` ou une action `uses`). Les étapes s'exécutent dans l'ordre et partagent la même machine ; deux jobs tournent sur des machines séparées et ne partagent pas leurs fichiers.

**Q2. Pourquoi les 4 jobs s'exécutent en même temps ? Comment imposer un ordre ?**
Par défaut, les jobs d'un workflow sont indépendants et GitHub les lance en parallèle, chacun sur son runner. On impose un ordre avec `needs`, par exemple `build` avec `needs: [python, node, java, php]`.

**Q3. Pourquoi ne pas écrire un mot de passe de production dans le YAML ?**
Le fichier est versionné : toute personne ayant accès au dépôt peut le lire, et il reste dans l'historique Git même après suppression. Il faut le mettre dans les secrets GitHub (Settings → Secrets and variables → Actions) et le lire avec `${{ secrets.NOM }}`.

**Q4. Pourquoi la base est-elle recréée à chaque exécution ?**
Chaque job démarre sur un runner neuf, détruit à la fin, donc rien n'est conservé. Les tests partent toujours du même état connu : ils sont reproductibles, indépendants des exécutions précédentes et sans risque pour des données réelles.

**Q5. Test unitaire et test d'intégration ?**
Un test unitaire vérifie une fonction isolée, sans dépendance externe (base simulée) ; il est très rapide. Un test d'intégration vérifie que plusieurs composants fonctionnent ensemble. Les tests de ce TP sont des tests d'intégration, car ils utilisent la vraie base PostgreSQL.
