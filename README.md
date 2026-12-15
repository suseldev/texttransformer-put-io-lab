# TextTransformer

![CI](../../actions/workflows/ci.yml/badge.svg)

## Opis projektu

Dla osób pracujących z danymi tekstowymi nasza aplikacja TextTransformer umożliwi transformacje danych tekstowych (np. zmianę wielkości liter, eliminację duplikatów itd.). Aplikacja będzie dostępna poprzez GUI, a także zdalne API, dzięki czemu będzie można ją zintegrować z istniejącymi narzędziami.

*Projekt realizowany w ramach przedmiotu Inżynieria Oprogramowania na Politechnice Poznańskiej.*

### Diagram klas UML

![Diagram klas TextTransformer](docs/uml-diagram.png)

## Obecne funkcjonalności
- Transformacja tekstu poprzez REST API w formacie JSON, z możliwością wykonywania sekwencji transformacji
- Zmiana wielkości liter (`upper`, `lower`, `capitalize`)
- Odwracanie ciągu znaków z zachowaniem pozycji wielkich i małych liter (`inverse`)
- Zamiana liczb na zapis słowny w języku polskim (`numbertotext`)
- Zamiana wybranych słów i wyrażeń na skróty (`abbreviate`)
- Rozwijanie skrótów do pełnych postaci (`expand`)
- Dostosowywanie znaków specjalnych do formatu LaTeX (`escape`)
- Eliminowanie bezpośrednio powtarzających się wyrazów (`removeduplicates`)

## Planowane funkcjonalności
- Obsługa aplikacji za pomocą graficznego interfejsu użytkownika (GUI)

## Wymagania

- Java 11
- Maven

## Quickstart

### Budowanie i testowanie

```bash
mvn clean verify
```

Podczas budowania projektu generowana jest również dokumentacja (Javadoc), dostępna w `target/reports/apidocs/index.html`.

### Uruchamianie

```bash
mvn spring-boot:run
```

### Testowanie REST API

**Do uruchomienia poniższych przykładów wymagane jest najpierw uruchomienie serwera.**

```bash
curl http://localhost:8080/api/transform -H 'Content-Type: application/json' -d '{"text":"Uwielbiam Text Transformera! <3","transformations":["inverse","upper"]}'
```

**Oczekiwany wynik:**

```json
{"result":"3< !AREMROFSNART TXET MAIBLEIWU"}
```

## CI

Projekt wykorzystuje **GitHub Actions** do budowania aplikacji, uruchamiania testów oraz publikowania (jako artefaktów) raportów z wynikami testów i pokrycia kodu (JaCoCo) oraz dokumentacji technicznej (Javadoc).

## Zasady współpracy

- **Conventional Commits** – commit messages muszą być zgodne z konwencją [Conventional Commits](https://www.conventionalcommits.org/pl/v1.0.0/) i pisane w języku angielskim.
- **Zakaz pushowania na `main`** – wszystkie zmiany wprowadzamy na osobnych gałęziach i integrujemy za pomocą Pull Requests.
- **Poprawny CI** – nie akceptujemy zmian, jeśli pipeline kończy się błędem.
- **Powiązanie z zadaniami** – każdy Pull Request powinien być związany z odpowiednim issue.
- **Liniowa historia** – utrzymujemy liniową historię commitów. Korzystamy z `rebase` przed scaleniem gałęzi do `main`. Nie tworzymy merge commitów.
- **Testowanie** - staramy się w miarę możliwości dodawać testy do rozwijanych przez nas funkcjonalności.
