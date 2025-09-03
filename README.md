# pact-consumer quarkus example

Dieses Project dient als Übungsbeispiel für die Verwendung von [Pact](https://docs.pact.io/) in einem Quarkus Projekt.

Es enthält einen einfachen Consumer, der einen externen Service konsumiert. 

Aufgabe ist es einen Pact Test zu implementieren, der den externen Service simuliert.

https://docs.quarkiverse.io/quarkus-pact/dev/consumer-index.html

## Entwicklung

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

### Windows PowerShell:
```powershell
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStore=NUL -Djavax.net.ssl.trustStoreType=Windows-ROOT -Djavax.net.ssl.keyStoreType=Windows-MY -Dmaven.wagon.http.ssl.insecure=true -Dmaven.wagon.http.ssl.allowall=true -Dtrust_all_cert=true"; mvn pact:publish
```

### Windows CMD:
```cmd
set MAVEN_OPTS=-Djavax.net.ssl.trustStore=NUL -Djavax.net.ssl.trustStoreType=Windows-ROOT -Djavax.net.ssl.keyStoreType=Windows-MY -Dmaven.wagon.http.ssl.insecure=true -Dmaven.wagon.http.ssl.allowall=true -Dtrust_all_cert=true
mvn pact:publish
```

### Linux/macOS:
```bash
export MAVEN_OPTS="-Djavax.net.ssl.trustStore=/dev/null -Dmaven.wagon.http.ssl.insecure=true -Dmaven.wagon.http.ssl.allowall=true -Dtrust_all_cert=true"
mvn pact:publish
```

## Konfiguration

- **Consumer Name**: playground-consumer-quarkus
- **Provider Name**: playground-provider-quarkus  
- **Pact Broker URL**: https://pact-baseimage-dt-zd-mpsbetrieb.apps.dt.ocp.tc.corp/

Die MAVEN_OPTS sind notwendig, um SSL-Zertifikatsprobleme beim Veröffentlichen zum Pact-Broker zu umgehen.
