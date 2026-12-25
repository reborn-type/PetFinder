# PetFinder

Корневой `pom.xml` объединяет модули и задаёт версии Java и Spring Boot.
У каждого сервиса свой класс запуска, настройки, зависимости и исполняемый JAR.

## Запуск

Используй JDK 21. В IntelliJ IDEA открой корневой `pom.xml` как проект Maven.
IDEA найдёт `user-service` через секцию `<modules>`.

Из корня проекта собери все модули и запусти тесты.

```sh
./mvnw clean verify
```

Для запуска сервиса пользователей выполни

```sh
./mvnw -pl user-service spring-boot:run
```

В IDEA можно запустить `UserServiceApplication`. По умолчанию сервер слушает порт
`8080`. Контроллеров пока нет, поэтому запрос к `/` вернёт HTTP 404.

## Добавление сервиса

1. Создай каталог рядом с `user-service` и добавь его имя в `<modules>` корневого `pom.xml`.
2. По образцу [user-service/pom.xml](user-service/pom.xml) укажи родителя
   `petProject:PetFinder-parent`, уникальный `artifactId` и нужные сервису зависимости.
   Подключи `spring-boot-maven-plugin` для сборки исполняемого JAR.
3. Помести класс с `@SpringBootApplication` в базовый пакет под `src/main/java`.
   В `src/main/resources/application.yaml` задай `spring.application.name`.
   Для одновременного запуска веб-сервисов укажи каждому свой `server.port`.
4. Перезагрузи корневой Maven-проект и выполни `./mvnw clean verify`.
