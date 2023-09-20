# Card Trade

A small JavaFX app that deals a set of Pokémon cards out to a group of people and shows each person's collection, as the start of a card trading app.

![Demo](docs/demo.gif)

## Screenshots

| Pick who you trade as | A person's cards |
| --- | --- |
| ![People list](docs/people.png) | ![Cards tab](docs/cards.png) |

## Features

- 8 people, each with an experience level (low, medium, high)
- 15 cards with a name, price and rarity, dealt out at random on every start
- A list of all people with their level and how many cards they own
- One tab per person showing their name, level and cards
- Picking who you trade as greys out that person's own tab
- The trade step itself was not built

`cardProjectButBad/` is an earlier first attempt in plain Java.

## Built with

- Java 20
- JavaFX 20 (FXML)
- Maven

## Running it

Needs JDK 20 or newer.

```sh
cd trade
./mvnw clean javafx:run
```
