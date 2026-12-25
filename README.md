# car-sorter-strategy

Java 21, Maven, Gson, JUnit 5.

## Build
mvn compile

## Run
mvn exec:java

## Tests
mvn test

## Формат файла
JSON Lines (`.jsonl`), одна строка — один `Car`:
{"power":150,"model":"Toyota Camry","year":2020}

## Git flow
- main — защищённая ветка
- каждая задача — отдельная ветка feature/<task>
- все ветки мержатся в main через PR