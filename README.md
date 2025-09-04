# pact-consumer quarkus example

Dieses Project dient als Übungsbeispiel für die Verwendung von [Pact](https://docs.pact.io/) in einem Quarkus Projekt.

Es enthält einen einfachen Consumer, der einen externen Service konsumiert. 

Aufgabe ist es einen Pact Test zu implementieren, der den externen Service simuliert.

https://docs.quarkiverse.io/quarkus-pact/dev/consumer-index.html

## Setup prüfen

Bevor du loslegst, stelle sicher, dass du die folgenden Voraussetzungen erfüllst:
- Java 17 oder höher ist installiert.
- Maven ist installiert.
- Du hast Zugriff auf den [Pact Broker](http://http.pact-baseimage-dt-zd-mpsbetrieb.apps.dt.ocp.tc.corp/).

## Entwicklung

Prüfe ob die Anwendung im Entwicklungsmodus läuft:

```shell script
./mvnw quarkus:dev
```

## Pact Tests ausführen

Die Pact-Tests können mit folgendem Befehl ausgeführt werden:

```shell script
mvn test
```

## Pact-Verträge zum Broker veröffentlichen

Um die generierten Pact-Verträge zum konfigurierten Pact-Broker zu veröffentlichen, verwenden Sie folgenden Befehl:


```shell script
 pact:publish
```
