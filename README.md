# TextTransformer

![CI](../../actions/workflows/ci.yml/badge.svg)

## Opis projektu

Dla osób pracujących z danymi tekstowymi nasza aplikacja TextTransformer umożliwi transformacje danych tekstowych (np. zmianę wielkości liter, eliminację duplikatów itd.). Aplikacja będzie dostępna poprzez GUI, a także zdalne API, dzięki czemu będzie można ją zintegrować z istniejącymi narzędziami.

*Projekt realizowany w ramach przedmiotu Inżynieria Oprogramowania na Politechnice Poznańskiej.*

## Planowane funkcjonalności

- Transformacja tekstu poprzez REST API w formacie JSON, z możliwością wykonywania sekwencji transformacji
- Zmiana wielkości liter (`upper`, `lower`, `capitalize`)
- Odwracanie ciągu znaków z zachowaniem pozycji wielkich i małych liter (`inverse`)
- Zamiana liczb na zapis słowny w języku polskim
- Zamiana wybranych słów i wyrażeń na skróty
- Rozwijanie skrótów do pełnych postaci
- Dostosowywanie znaków specjalnych do formatu LaTeX
- Eliminowanie bezpośrednio powtarzających się wyrazów
- Obsługa aplikacji za pomocą graficznego interfejsu użytkownika (GUI)

## Wymagania

- Java 11
- Maven

## Quickstart

### Budowanie i testowanie

```bash
mvn clean verify
```

### Uruchamianie

```bash
mvn spring-boot:run
```

## CI

Projekt wykorzystuje **GitHub Actions** do budowania aplikacji, uruchamiania testów oraz publikowania (jako artefaktów) raportów z wynikami testów i pokrycia kodu (JaCoCo).

## Zasady współpracy

- **Conventional Commits** – commit messages muszą być zgodne z konwencją [Conventional Commits](https://www.conventionalcommits.org/pl/v1.0.0/) i pisane w języku angielskim.
- **Zakaz pushowania na `main`** – wszystkie zmiany wprowadzamy na osobnych gałęziach i integrujemy za pomocą Pull Requests.
- **Poprawny CI** – nie akceptujemy zmian, jeśli pipeline kończy się błędem.
- **Powiązanie z zadaniami** – każdy Pull Request powinien być związany z odpowiednim issue.
- **Liniowa historia** – utrzymujemy liniową historię commitów. Korzystamy z `rebase` przed scaleniem gałęzi do `main`. Nie tworzymy merge commitów.
- **Testowanie** - staramy się w miarę możliwości dodawać testy do rozwijanych przez nas funkcjonalności.