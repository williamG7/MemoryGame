# MemoryGame — Kotlin Multiplatform

Juego de memoria de cartas multiplataforma desarrollado con **Kotlin Multiplatform** y **Compose Multiplatform**, compatible con Android, Desktop (JVM) y Web (JS/WASM).

---

## Mecánica del juego

Encuentra todas las parejas de cartas antes de que se acabe el tiempo. Las cartas están boca abajo en el tablero. Voltea dos cartas — si son pareja se quedan boca arriba. Si no coinciden, se voltean de nuevo. El juego termina cuando encuentras todas las parejas o se agota el tiempo.

### Niveles de dificultad

| Dificultad | Tablero | Cartas | Parejas | Tiempo | Multiplicador |
|------------|---------|--------|---------|--------|---------------|
| Fácil      | 4 × 4   | 16     | 8       | 60 s   | × 1           |
| Normal     | 4 × 5   | 20     | 10      | 45 s   | × 2           |
| Difícil    | 4 × 7   | 28     | 14      | 30 s   | × 3           |

### Fórmula de puntuación

```
puntuación = (parejas_encontradas × 100 + tiempo_restante × 10) × multiplicador
```

> Cada jugador conserva únicamente su mejor puntuación por dificultad en el ranking global.

### Temáticas disponibles

| Temática     | API utilizada                                         |
|--------------|-------------------------------------------------------|
| Pokémon      | [PokéAPI](https://pokeapi.co)                         |
| Dragon Ball  | [Dragon Ball API](https://dragonball-api.com)         |
| Rick & Morty | [Rick and Morty API](https://rickandmortyapi.com)     |

---

## Pantallas

- **HomeScreen** — Introduce tu nombre, elige dificultad y temática, y comienza la partida.
- **GameScreen** — Tablero de juego con barra de progreso de tiempo y animación de volteo de cartas.
- **ResultScreen** — Resumen de tu partida y tabla de ranking global con pestañas por dificultad.

---

## Arquitectura

El proyecto sigue el patrón **MVVM** con separación clara de responsabilidades:

```
shared/
├── data/
│   ├── model/          # DTOs de respuesta de APIs y entidades de Supabase
│   ├── mapper/         # Conversión de respuesta API → modelo de dominio
│   ├── network/        # Cliente HTTP (Ktor), cliente Supabase
│   └── repository/     # Implementaciones de repositorios
├── domain/
│   ├── model/          # Modelos de dominio (Carta)
│   ├── repository/     # Interfaces de repositorios
│   └── usecase/        # Casos de uso (lógica de negocio)
├── navigation/         # Rutas y NavigationWrapper (Navigation3)
├── screens/            # Pantallas Composable
└── viewModel/          # ViewModels (GameViewModel, HomeViewModel, ResultViewModel)
```

---

## Stack tecnológico

| Capa             | Tecnología                               | Versión       |
|------------------|------------------------------------------|---------------|
| Lenguaje         | Kotlin Multiplatform                     | 2.3.21        |
| UI               | Compose Multiplatform                    | 1.11.0        |
| Componentes UI   | Material 3                               | 1.11.0-alpha  |
| Navegación       | Navigation3 (multiplataforma)            | 1.0.0-alpha06 |
| ViewModel        | AndroidX Lifecycle ViewModel Compose     | 2.11.0-beta   |
| Red              | Ktor Client                              | 3.1.3         |
| Carga de imágenes| Coil 3 (KMP)                             | 3.0.4         |
| Base de datos    | Supabase (Postgrest)                     | 3.1.4         |
| Serialización    | kotlinx.serialization                    | 1.10.0        |
| Logging          | Napier                                   | 2.7.1         |
| Android SDK      | compileSdk 36 · minSdk 24 · targetSdk 36 | —             |
| Sistema de build | Gradle (version catalog)                 | 9.1.0         |

---

## Módulos del proyecto

```
MemoryGame/
├── androidApp/     # Punto de entrada Android (Activity + inicialización de Supabase)
├── desktopApp/     # Punto de entrada Desktop (JVM)
├── webApp/         # Punto de entrada Web (JS/WASM)
└── shared/         # Todo el código KMP compartido (UI, lógica, datos)
```

---

## Configuración de Supabase

El sistema de ranking utiliza una tabla `topUsers` en Supabase con Row Level Security (RLS).

### Esquema de la tabla

```sql
create table "topUsers" (
  id              bigint generated always as identity primary key,
  username        text        not null,
  puntuacion      int         not null,
  dificultad      text        not null,
  tematica        text        not null,
  tiempo_restante int         not null,
  created_at      timestamptz default now()
);
```

### Políticas RLS necesarias (rol anon)

```sql
-- SELECT: leer el ranking
create policy "allow public select" on "topUsers"
  for select to anon using (true);

-- INSERT: guardar nueva puntuación
create policy "allow public insert" on "topUsers"
  for insert to anon with check (true);

-- DELETE: eliminar puntuación antigua al superarla
create policy "allow public delete" on "topUsers"
  for delete to anon using (true);
```

---

## Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd MemoryGame
```

### 2. Configurar local.properties

Copia la plantilla y rellena tus credenciales:

```bash
cp local.properties.template local.properties
```

Edita `local.properties` con la URL y la clave anon de tu proyecto Supabase (disponibles en **Supabase Dashboard → Project Settings → API**).

### 3. Ejecutar en Android

Abre el proyecto en **Android Studio** y ejecuta la configuración `:androidApp`, o desde terminal:

```bash
./gradlew :androidApp:assembleDebug
```

### 4. Ejecutar en Desktop

```bash
./gradlew :desktopApp:run
```

### 5. Ejecutar en Web

```bash
./gradlew :webApp:wasmJsBrowserRun
```

---

## Archivos a excluir del control de versiones

Asegúrate de que estos archivos **nunca se suban** al repositorio:

```
local.properties
*.keystore
google-services.json
```
