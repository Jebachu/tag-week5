# WeatherApp

Yksinkertainen sääsovellus, joka hakee säätiedot OpenWeatherMap API:sta.

## Retrofit

- Käytetään HTTP-pyyntöjen tekemiseen.
- JSON-vastaukset muutetaan Kotlin-dataluokiksi automaattisesti Gsonin avulla.

## Coroutines

- API-kutsut tehdään taustasäikeessä.
- UI päivittyy automaattisesti, kun data saapuu.

## UI-tila

- ViewModel hallitsee `WeatherUiState`-olion (Loading, Success, Error).
- Compose reagoi tilamuutoksiin automaattisesti ja näyttää oikean näkymän.

## API-avain

- Avain tallennettu `local.properties` → luetaan `BuildConfig`iin → käytetään Retrofit-kutsussa.
