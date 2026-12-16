# Tutor Virtual ESUCAR

Aplicación Android y microservicio REST desarrollados para la asignatura DSY1105 (Desarrollo de Aplicaciones Móviles, Duoc UC). La app permite seguir las etapas de un trabajo de título y revisar su avance. Las etapas se guardan en una base local (Room) y también se consultan desde un backend propio en Spring Boot. La pantalla de inicio muestra el clima actual de Santiago de Chile consumiendo una API pública.

## Funcionalidades

- **Registro e inicio de sesión** con validación visual: correo con "@", contraseña de mínimo 6 caracteres, y mensajes de error en rojo. No se permite registrar dos veces el mismo correo.
- **Roles:** al registrarse, la persona elige Estudiante o Tutor. El estudiante ve la sección Entregas en modo solo lectura; el tutor puede gestionarlas.
- **Guía de etapas** con datos guardados en Room (base local).
- **Consulta de etapas** al microservicio Spring Boot (GET `/api/etapas`).
- **Clima actual** de Santiago de Chile con la API pública Open-Meteo.
- **Recordatorio de fecha límite** con notificación del sistema.

## Arquitectura

El proyecto tiene dos partes:

1. **App Android (Kotlin, Jetpack Compose, Material 3, MVVM)**, en `app/`.
2. **Microservicio Spring Boot (Kotlin, Spring Web, Spring Data JPA, H2)**, en `backend/`.

Capas de la app:

- **`data/local`**: base de datos local con Room (versión 2). Contiene `EtapaEntity`, `PautaEntity`, `UsuarioEntity`, los DAO `EtapaDao` y `UsuarioDao`, y la clase `AppDatabase`.
- **`data/remote`**: consumo de APIs con Retrofit.
  - `OpenMeteoApi`, `ClimaDto` y `RetrofitClient`: API pública de clima.
  - `EtapasApi`, `EtapaRemotaDto` y `TutorBackendClient`: microservicio propio.
- **`data/repository`**: `EtapaRepository` (base local) y `EtapaRemotaRepository` (backend).
- **`viewmodel`**: `TutorViewModel`, que expone el estado con `mutableStateOf` y ejecuta las llamadas en `viewModelScope`.
- **`ui/screens`**: pantallas con Jetpack Compose y Material 3.

Capas del backend:

- **`EtapaEntidad`**: entidad JPA que se guarda en la tabla `etapas`.
- **`EtapaRepository`**: interfaz de Spring Data JPA que resuelve las consultas a la base.
- **`EtapaController`**: controlador REST con los endpoints `/api/etapas`.
- **`application.properties`**: puerto 8080 y base H2 en archivo (`./data/tutordb`).

## Requisitos

- Android Studio (compatible con AGP 9.x) con el JDK incluido (JBR).
- Android 7.0 (API 24) o superior.
- JDK 17 o superior para el backend.

## Cómo ejecutar el proyecto

### 1. Backend (microservicio)

1. Abrir la carpeta `backend/` en IntelliJ IDEA o Android Studio.
2. Ejecutar `TutorBackendApplication`, o desde consola:

```bash
.\gradlew.bat bootRun
```

3. El servicio queda disponible en `http://localhost:8080`. La base H2 se crea en `backend/data/tutordb`.

Para que el emulador o un celular en la misma red accedan al backend, el firewall de Windows debe permitir el tráfico entrante en el puerto **8080 (TCP)**.

### 2. App Android

1. Abrir la carpeta raíz del proyecto en Android Studio.
2. Esperar a que termine la sincronización de Gradle.
3. Revisar `data/remote/TutorBackendClient.kt`: `BASE_URL` debe apuntar al backend.
   - Emulador: `http://10.0.2.2:8080/`.
   - Dispositivo físico o emulador sin acceso a `10.0.2.2`: `http://<IP de tu PC>:8080/`.
4. Seleccionar un emulador o dispositivo y presionar **Run**.

También se puede compilar desde consola:

```bash
.\gradlew.bat assembleDebug
```

## Endpoints

### Microservicio propio (Spring Boot)

Base: `http://<host>:8080/api/etapas`

| Método | Ruta | Descripción | Respuesta esperada |
|--------|------|-------------|--------------------|
| GET | `/api/etapas` | Lista todas las etapas | `200 OK` |
| GET | `/api/etapas/{id}` | Obtiene una etapa por id | `200 OK` o `404` |
| POST | `/api/etapas` | Crea una etapa (body JSON) | `200 OK` con el `id` asignado |
| PUT | `/api/etapas/{id}` | Reemplaza una etapa existente | `200 OK` o `404` |
| DELETE | `/api/etapas/{id}` | Elimina una etapa | `204 No Content` o `404` |

Ejemplo de body para POST y PUT:

```json
{
  "titulo": "Planteamiento del problema",
  "descripcion": "Identifica el problema, a quién afecta y por qué es importante investigarlo.",
  "formatoRequerido": "Documento escrito",
  "fechaLimite": "Por definir"
}
```

Las pruebas manuales de los cuatro métodos se hicieron con Postman. La app Android consume el GET desde `EtapasApi`.

### API pública Open-Meteo (sin clave de acceso)

```
GET https://api.open-meteo.com/v1/forecast?latitude=-33.4489&longitude=-70.6693&current_weather=true
```

Devuelve el clima actual de Santiago de Chile: temperatura, velocidad del viento y hora de la medición.

## Pruebas unitarias

Las pruebas están en `app/src/test/java/com/example/tutorvirtualesucar/`. Se usan JUnit 4, MockK y kotlinx-coroutines-test.

La clase `EtapaRepositoryTest` valida que el repositorio:

- inserta las etapas iniciales cuando la tabla está vacía;
- no inserta nada cuando ya existen datos.

Para ejecutarlas:

```bash
.\gradlew.bat testDebugUnitTest
```

## APK firmado

- **APK firmado:** `apk/app-release.apk`
- **Keystore (.jks):** `keystore/tutor-release.jks`
- **Alias de la clave:** `tutor`
- **Configuración de firma:** `keystore.properties` (raíz del proyecto) y el bloque `signingConfigs` en `app/build.gradle.kts`

Las contraseñas del keystore están en `keystore.properties`.

Para generar el APK nuevamente:

```bash
.\gradlew.bat assembleRelease
```

El APK queda en `app/build/outputs/apk/release/app-release.apk` y se copia a la carpeta `apk/`.

## Limitaciones conocidas

- No se implementó el tablero de Trello con actividad real.
- No está implementada la recuperación de contraseña ni la pantalla de perfil de usuario.
- El tutor no puede crear etapas desde la app; solo las consulta y gestiona las entregas.
- Las contraseñas se guardan en texto plano en la base local. Es solo para desarrollo: en producción se usaría hash y un servicio de autenticación.
- La conexión al backend usa HTTP en red local, sin cifrado (solo para desarrollo).

## Autoría

Proyecto individual de Alejandra Ramírez para DSY1105.
