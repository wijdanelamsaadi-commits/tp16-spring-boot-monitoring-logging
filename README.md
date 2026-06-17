# TP16 - Supervision et Journalisation

## Objectif TP16

Mettre en place la supervision et la journalisation d'une application Spring Boot avec:

- Spring Boot Actuator pour exposer les endpoints de supervision;
- Micrometer Prometheus pour exporter les metriques;
- Prometheus pour scraper l'application;
- Grafana pour visualiser les metriques;
- une configuration logging console et fichier.

## Technologies

- Java 17
- Spring Boot 3.3.0
- Spring Web
- Spring Boot Actuator
- Micrometer Prometheus
- Prometheus
- Grafana
- Docker Compose
- Maven

## Configuration logging

Le logging est configure dans `src/main/resources/application.properties`:

```properties
logging.level.root=INFO
logging.level.ma.fstg.monitoring=DEBUG
logging.file.name=logs/tp16-monitoring.log
```

En profil Docker, les logs sont envoyes principalement vers la console pour etre visibles via `docker logs`.

## Configuration Actuator

Les endpoints exposes sont:

```properties
management.endpoints.web.exposure.include=health,info,metrics,prometheus,loggers
management.endpoint.health.show-details=always
```

URLs principales:

- `http://localhost:8080/actuator`
- `http://localhost:8080/actuator/health`
- `http://localhost:8080/actuator/prometheus`

## Configuration Prometheus

Le fichier `prometheus/prometheus.yml` scrape l'application sur:

```text
app:8080/actuator/prometheus
```

Prometheus est accessible sur:

```text
http://localhost:9090
```

## Configuration Grafana

Grafana est provisionne avec:

- datasource Prometheus: `grafana/provisioning/datasources/prometheus.yml`
- dashboard Spring Boot: `grafana/dashboards/spring-boot-monitoring.json`

Grafana est accessible sur:

```text
http://localhost:3000
```

Identifiants locaux de demonstration:

```text
admin / admin
```

## How to run avec Maven

```bash
mvn clean package
java -jar target/tp16-spring-boot-monitoring-logging-0.0.1-SNAPSHOT.jar
```

Tester:

```bash
curl http://localhost:8080/actuator
curl http://localhost:8080/actuator/health
curl http://localhost:8080/actuator/prometheus
```

## How to run avec Docker Compose

Construire le package Maven:

```bash
mvn clean package
```

Lancer la stack:

```bash
docker compose up --build
```

Arreter:

```bash
docker compose down
```

## URLs de test

- `http://localhost:8080/actuator`
- `http://localhost:8080/actuator/health`
- `http://localhost:8080/actuator/prometheus`
- `http://localhost:9090`
- `http://localhost:3000`

## Remarques importantes

- Aucun secret prive n'est versionne.
- Le mot de passe Grafana `admin/admin` est uniquement pour la demonstration locale du TP.
- Le Dockerfile copie le JAR depuis `target/`; executer `mvn clean package` avant `docker compose up --build`.
- Prometheus utilise le nom de service Docker `app` pour joindre l'application.
