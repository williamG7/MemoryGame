# MemoryGame

Una aplicación de memoria de cartas multiplataforma desarrollada en Kotlin con Compose Multiplatform, compatible con Android, Desktop y Web.

## Descripción

MemoryGame es un juego de cartas clásico en el que el jugador debe encontrar todas las parejas del tablero antes de que se acabe el tiempo. Las cartas están boca abajo y se voltean de dos en dos — si coinciden, permanecen descubiertas; si no, se voltean de nuevo.

La app ofrece tres niveles de dificultad y tres temáticas distintas, cargando las imágenes de las cartas en tiempo real desde APIs públicas. Al finalizar cada partida, la puntuación se guarda en un ranking global en Supabase, donde cada jugador conserva únicamente su mejor resultado por dificultad.

## Características

- UI adaptativa construida con Compose Multiplatform y Material 3
- Tres niveles de dificultad: Fácil (8 parejas), Normal (10 parejas) y Difícil (14 parejas)
- Tres temáticas: Pokémon, Dragon Ball y Rick & Morty, con imágenes cargadas desde APIs públicas
- Animación de volteo de cartas con flip 3D
- Tablero adaptativo que se ajusta al tamaño de pantalla sin necesidad de scroll
- Barra de tiempo con indicador de color (verde / amarillo / rojo) según el tiempo restante
- Sistema de puntuación con multiplicador por dificultad y bonus de tiempo
- Ranking global en Supabase con Top 10 por dificultad
- Solo se guarda la mejor puntuación por jugador y dificultad
- Al terminar, el ranking se abre directamente en la pestaña de la dificultad jugada
- Diseño responsive centrado para pantallas web anchas
- Navegación simplificada con Navigation3

## Tecnologías y librerías

### Core
- Kotlin Multiplatform (KMP)
- Compose Multiplatform
- Material Design 3

### Arquitectura y ciclo de vida
- ViewModel (AndroidX Lifecycle)
- Kotlin Coroutines
- Compose State

### Backend y datos
- Supabase Postgrest (ranking)
- Ktor Client (llamadas a APIs)
- kotlinx.serialization

### UI y recursos
- Coil 3 (carga de imágenes KMP)
- Navigation3 (androidx.navigation3)
- Compose Resources (imágenes locales)

### Logging
- Napier

## Requisitos

- Android SDK mínimo: API 24 (Android 7.0)
- Compile SDK: 36
- Target SDK: 36
- JVM Target: 11

## Instalación

Clona el repositorio:

```bash
git clone <url-del-repositorio>
cd MemoryGame
```

Crea el archivo `local.properties` en la raíz del proyecto con tus credenciales de Supabase:

```properties
SUPABASE_URL=https://tu-proyecto.supabase.co
SUPABASE_KEY=tu-anon-key
```

Sincroniza Gradle y ejecuta en la plataforma deseada.

## Estructura del proyecto

```
MemoryGame/
├── androidApp/         # Punto de entrada Android
├── desktopApp/         # Punto de entrada Desktop (JVM)
├── webApp/             # Punto de entrada Web (Wasm/JS)
└── shared/             # Código KMP compartido
    ├── data/
    │   ├── model/      # DTOs de APIs y entidades de Supabase
    │   ├── mapper/     # Conversión API response → dominio
    │   ├── network/    # Clientes Ktor y Supabase
    │   └── repository/ # Implementaciones de repositorios
    ├── domain/
    │   ├── model/      # Modelos de dominio
    │   ├── repository/ # Interfaces de repositorios
    │   └── usecase/    # Casos de uso
    ├── navigation/     # Rutas y NavigationWrapper
    ├── screens/        # Pantallas Composable
    └── viewModel/      # HomeViewModel, GameViewModel, ResultViewModel
```

## Arquitectura

El proyecto sigue el patrón MVVM con separación clara de capas:

- **Model**: Entidades de Supabase, respuestas de APIs, mappers y modelos de dominio
- **View**: Pantallas y componentes construidos con Composables
- **ViewModel**: Lógica de presentación y gestión de estado con Compose State

## Uso

1. Abre la aplicación e introduce tu nombre en el campo de texto.
2. Selecciona la dificultad: Fácil, Normal o Difícil.
3. Selecciona la temática: Pokémon, Dragon Ball o Rick & Morty.
4. Pulsa **Jugar** para iniciar la partida.
5. Voltea las cartas de dos en dos intentando encontrar las parejas.
6. Cuando termines (o se acabe el tiempo), verás tu puntuación y el ranking global.
7. El ranking se abre automáticamente en la pestaña de la dificultad que jugaste.
8. Pulsa **Volver al inicio** para jugar de nuevo.

## Ejecutar por plataforma

**Android:**
```bash
./gradlew :androidApp:assembleDebug
```

**Desktop:**
```bash
./gradlew :desktopApp:run
```

**Web:**
```bash
./gradlew :webApp:wasmJsBrowserRun
```

## Configuración de Supabase

Crea la siguiente tabla en tu proyecto de Supabase:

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

Activa las siguientes políticas RLS para el rol `anon`:

```sql
create policy "allow public select" on "topUsers"
  for select to anon using (true);

create policy "allow public insert" on "topUsers"
  for insert to anon with check (true);

create policy "allow public delete" on "topUsers"
  for delete to anon using (true);
```

## Autor

williamG7
