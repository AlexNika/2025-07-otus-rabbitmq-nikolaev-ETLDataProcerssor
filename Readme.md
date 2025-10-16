# Проектная работа по курсу OTUS "RabbitMQ для разработчиков и администраторов"

___

## Студент:  Александр Николаев

## Тема проектной работы:  Разработка поисковой B2B-платформы, связывающей поставщиков и потребителей, на основе микросервисной архитектуры и RabbitMQ

## Микросервис ETLDataProcessor

___

### Описание микросервиса

<b>Микросервис ETLDataProcessor получает S3Events из S3 хранилища MINIO с помощью RabbitMQ и анализирует его тип.
Если ивент имеет PUT тип, то микросервис скачивает прайс-лист из хранилища.
Над прайс-листом производятся следующие операции: валидация, парсинг и сохранение истории.
Далее обработанные данные отправляются в RabbitMQ другому микросервису.</b>

### Упрощенная логическая блок-схема микросервиса

![ETLDataProcessor block diagram](src/main/resources/static/ETLDataProcessorLogicScheme.png)

### Используемые технологии

1. Java Spring Boot 3.5.6
2. PostgreSQL 18
3. RabbitMQ 4.1.3
4. MINIO 2025-04
5. Docker 4.48.0

### Запуска проекта

<i>PostgreSQL, RabbitMQ и MINIO</i> развернуты в docker. Перед запуском микросервиса <i>ETLDataProcessor</i>, необходимо
убедиться, что все вспомогательные сервисы запущены.

Запуск микросервиса и всех вспомогательных сервисов выполняется командой ```docker-compose up -d```

### Ссылки на ресурсы

1. [http://localhost:8080/monitor](http://localhost:8080/monitor) - Health monitor микросервиса
2. [http://localhost:8080/rest](http://localhost:8080/rest) - HAL explorer микросервиса
3. [http://localhost:15672](http://localhost:15672) - RabbitMQ management console
4. [http://localhost:9001/](http://localhost:9001) - S3 MINIO console