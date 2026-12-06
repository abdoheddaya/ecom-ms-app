# Vérifications de cette adaptation

Vérifications exécutées le 6 décembre 2026 avec Java 21. Commande Maven : `mvnw.cmd -B -ntp test` dans chaque module (le wrapper fourni par un autre projet est utilisé pour le POM racine sans wrapper de ecom-ms-app).

## Résultats Maven

### billing-service

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

### config-service

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

### customer-service

- Résultat : échec / vérification bloquée.
- Cause identifiée : La propriété global.params.p1 ne peut pas être résolue sans serveur de configuration disponible sur localhost:9999.
- Tests run: 1, Failures: 0, Errors: 1, Skipped: 0

```text
[ERROR] Tests run: 1, Failures: 0, Errors: 1, Skipped: 0, Time elapsed: 14.52 s <<< FAILURE! -- in io.github.abdoheddaya.customerservice.CustomerServiceApplicationTests
[ERROR] io.github.abdoheddaya.customerservice.CustomerServiceApplicationTests.contextLoads -- Time elapsed: 0.014 s <<< ERROR!
[ERROR] Errors:
[ERROR]   CustomerServiceApplicationTests.contextLoads ╗ IllegalState Failed to load ApplicationContext for [WebMergedContextConfiguration@2591f310 testClass = io.github.abdoheddaya.customerservice.CustomerServiceApplicationTests, locations = [], classes = [io.github.abdoheddaya.customerservice.CustomerServiceApplication], contextInitializerClasses = [], activeProfiles = [], propertySourceDescriptors = [], propertySourceProperties = ["org.springframework.boot.test.context.SpringBootTestContextBootstrapper=true"], contextCustomizers = [org.springframework.boot.test.context.PropertyMappingContextCustomizer@0, org.springframework.boot.test.context.filter.ExcludeFilterContextCustomizer@18a3962d, org.springframework.boot.test.json.DuplicateJsonObjectContextCustomizerFactory$DuplicateJsonObjectContextCustomizer@191ae03f, org.springframework.boot.test.autoconfigure.OnFailureConditionReportContextCustomizerFactory$OnFailureConditionReportContextCustomizer@63c5efee, org.springframework.test.context.support.DynamicPropertiesContextCustomizer@0, org.springframework.boot.micrometer.metrics.test.autoconfigure.MetricsContextCustomizerFactory$DisableMetricsExportContextCustomizer@1f, org.springframework.boot.webmvc.test.autoconfigure.WebDriverContextCustomizer@1e5f4170, org.springframework.boot.web.server.context.SpringBootTestRandomPortContextCustomizer@65e61854, org.springframework.boot.test.context.SpringBootTestAnnotation@a4b4590f], resourceBasePath = "src/main/webapp", contextLoader = org.springframework.boot.test.context.SpringBootContextLoader, parent = null]
```

### discovery-service

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

### gateway-service

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

### inventory-service

- Résultat : succès.
- Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

### root

- Résultat : succès.

## Contrôles statiques et limites

- Cohérence des chemins et des espaces de noms Java, XML des POM, liens locaux Markdown et `git diff --check` : succès.
- Maven Wrapper et ses avis de tiers : inchangés.
- Historique d’origine conservé ; seules les modifications de cette adaptation sont attribuées au responsable du dépôt.
- Les dépendances externes, les versions de frameworks et la logique métier n’ont pas été mises à niveau dans le cadre de cette adaptation.
- Le moteur Docker local est arrêté : aucun scénario fonctionnel complet avec conteneurs n’a été validé.
- Les captures historiques sont retirées de la version courante pour éviter la republication de données personnelles et de secrets de démonstration. Elles restent dans l’historique conservé ; révoquer tout identifiant réel qui y aurait figuré.
- Aucune licence de projet trouvée ni licence ajoutée : publication sur la base de l’autorisation déclarée.
- Le dépôt de destination ne présentait aucune référence Git avant l’import.

Le serveur de configuration utilise maintenant ce dépôt GitHub, sa branche `main` et le sous-dossier `config-repo`, avec surcharge possible par `CONFIG_GIT_URI`.
