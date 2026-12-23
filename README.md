# Smart Home Technologies

**Система сбора телеметрии умного дома** · Учебный проект Яндекс Практикума

`Java 21` · `Spring Boot 3.3` · `Apache Kafka` · `Apache Avro` · `Maven` · `Docker Compose`

Сервис **Collector** принимает события датчиков и хабов по HTTP в формате JSON, проверяет входные данные и публикует сообщения в Apache Kafka в бинарном формате Apache Avro.

## Поддерживаемые события

Collector обрабатывает пять типов событий датчиков и четыре типа событий хабов.

| Метод и путь | События | Топик Kafka |
| --- | --- | --- |
| `POST /events/sensors` | Показания датчиков температуры, климата, освещённости и движения, состояние выключателя | `telemetry.sensors.v1` |
| `POST /events/hubs` | Добавление и удаление устройств, создание и удаление сценариев | `telemetry.hubs.v1` |

Сервис определяет тип события по полю `type`. Если поле `timestamp` отсутствует, сервис использует текущее серверное время. При добавлении сценария Collector также проверяет вложенные условия и действия. Ключом каждого сообщения Kafka служит идентификатор хаба `hubId`.

[OpenAPI](./http-api-spec.json) · [Схема событий датчиков](./telemetry/serialization/avro-schemas/src/main/avro/telemetry/SensorEvent.avdl) · [Схема событий хабов](./telemetry/serialization/avro-schemas/src/main/avro/telemetry/HubEvent.avdl)

## Локальный запуск

Для запуска требуются JDK 21, Maven и Docker с поддержкой Compose. Команды выполняются из корневого каталога проекта.

```bash
docker compose up -d kafka kafka-init-topics
mvn -pl telemetry/collector -am package
java -jar telemetry/collector/target/collector-1.0-SNAPSHOT.jar
```

После запуска Collector доступен по адресу `http://localhost:8080`, брокер Kafka — по адресу `localhost:9092`. Контейнер `kafka-init-topics` завершает работу после создания топиков.

### Интеграционная проверка

В ветке `1-collector-json` для интеграционной проверки используется Hub Router. Скрипт запускается из корневого каталога проекта в отдельном терминале при работающем Collector.

```bash
(cd hub-router && bash run-tests.sh)
```

Проверку рекомендуется проводить до отправки запросов вручную. Ранее опубликованные сообщения могут повлиять на результаты тестов.

### Пример передачи показаний датчика температуры

```bash
curl -i http://localhost:8080/events/sensors \
  -H 'Content-Type: application/json' \
  -d '{
    "type": "TEMPERATURE_SENSOR_EVENT",
    "hubId": "hub-1",
    "id": "sensor.temperature.1",
    "temperatureC": 25,
    "temperatureF": 77
  }'
```

При успешном приёме события Collector возвращает `200 OK` без тела ответа. Публикация в Kafka выполняется асинхронно. Для подтверждения доставки следует проверить наличие сообщения с ключом `hub-1` и идентификатором датчика `sensor.temperature.1` в топике `telemetry.sensors.v1`.

## Следующий этап

Планируется реализовать **gRPC-интерфейс** для приёма событий датчиков и хабов в Collector. Методы сервиса и форматы сообщений будут описаны с помощью **Protocol Buffers (Protobuf)**.
