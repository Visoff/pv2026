# Задание

Создать Maven-проект на Java, написать метод для переворота числа и покрыть его тестами JUnit.

Что нужно сделать:
1. Создать Maven-проект.
2. Запустить «Hello World» и убедиться, что проект собирается и запускается.
3. Написать метод `static int reverse(int number)`, который возвращает число, записанное в обратном порядке в десятичной системе.
4. Переписать `main` для проверки `int reverse(int)`
5. Подключить JUnit и написать unit-тест для `reverse`.

# Создание проекта

В IntelliJ IDEA: `File → New → Project...` → в разделе `Build system` выбрать `Maven`, указать JDK и нажать `Create`.

IntelliJ создаст пустой Maven-проект с `pom.xml`. Классы нужно создать самому:

```text
pom.xml
src/
├── main/
│   └── java/
│       └── <пакет>/
│           └── App.java
└── test/
    └── java/
        └── <пакет>/
            └── AppTest.java
```

- `src/main/java` — здесь лежит код приложения (`App.java` и другие классы).
- `src/test/java` — здесь лежат тесты (`AppTest.java` и другие тестовые классы). Maven запускает их отдельно и не добавляет в итоговую сборку приложения.
- `pom.xml` — файл с настройками проекта и зависимостями, например JUnit.

Папка `<пакет>` соответствует пакету класса: например, для `package com.example.app;` это путь `com/example/app`.

# Метод reverse

Сигнатура: `static int reverse(int number)`.

Число может быть отрицательным и оканчиваться на нули — это нужно учесть. Переполнение `int` обрабатывать не нужно.

# Подсказка
(приятнее додуматься самому, но подсмотреть не стыдно)

Зависимость JUnit 5 в `pom.xml` (внутрь `<dependencies>`, если этого блока ещё нет — создать):

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.11.4</version>
    <scope>test</scope>
</dependency>
```

Пример теста (для `int addOne(int number) {return number+1;}`):

```java
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExampleTest {
    @Test
    void addOneWorks() {
        assertEquals(5, Example.addOne(4));
    }
}
```

# Полезные ссылки

- [Maven in 5 Minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)
- [Maven — IntelliJ IDEA Documentation](https://www.jetbrains.com/help/idea/maven-support.html)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
