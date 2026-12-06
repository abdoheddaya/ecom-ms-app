# Vérifications après corrections

Vérifications exécutées le 6 décembre 2026 avec Java 21, Node.js 22 et Docker Desktop démarré.

## Corrections

Configuration de test autonome du service clients ; correction de la propriété spring.cloud.discovery.enabled dans config-repo.

## Tests Maven

Commande : `mvnw.cmd -B -ntp test`, exécutée dans chaque module.

| Module | Résultat | Tests |
|---|---|---|
| billing-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| config-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| customer-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| discovery-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| gateway-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| inventory-service | Succès | 1, Failures: 0, Errors: 0, Skipped: 0 |
| root | Succès | POM racine sans test |

## Vérifications avec services réels

- Real Spring Cloud Config server reads destination GitHub config-repo; customer service starts and exposes remote properties and seeded customers

Les conteneurs de vérification sont isolés des projets existants. Ports utilisés : PostgreSQL 15432, MySQL 13306, Axon 18124/18024, Kafka 19092, Keycloak 18080. Les applications sont lancées avec des surcharges locales de ports et de connexions ; les bases existantes ne sont pas modifiées.

## Portée et limites

Les tests autonomes ne remplacent pas les scénarios avec services réels. Les scénarios ci-dessus sont des tests de bon fonctionnement ciblés, pas une validation exhaustive de tous les cas métier, de la charge ni du déploiement en production. Aucun test navigateur de bout en bout n’a été exécuté.

Historique d’origine conservé sur la branche d’archive ; avis tiers conservés. Aucune licence nouvelle ajoutée. Les identifiants du realm Keycloak importé sont des données publiques de démonstration locale, jamais à réutiliser en production. Les anciennes captures restent dans l’historique ; révoquer tout secret réel qui y aurait figuré.

## Nouvel import de main

La branche principale utilise désormais deux nouveaux commits d'import et de documentation. L'ancien historique est intégralement conservé sur [archive/history-before-import-20261206215103](https://github.com/abdoheddaya/ecom-ms-app/tree/archive/history-before-import-20261206215103), au commit `ce967d0605a2fad71676b1c33808bf55096a1cba`. Ce changement ne modifie pas le code validé ci-dessus et ne réattribue aucun ancien commit.
