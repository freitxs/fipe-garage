# FIPE Garage (Android, Kotlin, Compose)

App simples para consultar a Tabela FIPE (marcas → modelos → anos → preço) e salvar veículos na **Minha Garagem**.

## Stack
- Kotlin + Jetpack Compose (Material3)
- Retrofit + Moshi
- Room (Minha Garagem)
- Navigation Compose

## API
Usa o espelho público da FIPE: `https://parallelum.com.br/fipe/api/v1/carros/`.

## Como rodar
1. Abra o projeto no **Android Studio** (Giraffe+).
2. Sincronize o Gradle.
3. Execute no emulador ou dispositivo (SDK 24+).

## Recursos
- Pull-to-refresh em Marcas
- Compartilhar cotação (Android Sharesheet)
- Salvar/Excluir na garajem (Room)

> Este projeto é didático e não afiliado à FIPE.