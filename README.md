# WeatherHub - Backend

Este proyecto es la **parte backend** de WeatherHub, una aplicación que permite consultar el clima actual en cualquier ubicación a partir de coordenadas de latitud y longitud.

## Descripción

WeatherHub utiliza **Spring Boot** y **WebClient** para conectarse a la API de Open-Meteo y devolver información meteorológica en tiempo real. El backend expone endpoints REST que el frontend (Angular) consume para mostrar los datos al usuario.

Entre los datos que devuelve el backend se incluyen:

- Hora de la medición
- Temperatura en °C
- Velocidad del viento
- Dirección del viento
- Código meteorológico (weather code)

## Tecnologías utilizadas

- **Java 20+**  
- **Spring Boot 3.3+**  
- **Spring WebFlux** (para peticiones reactivas con WebClient)  
- **Maven** como gestor de dependencias  
- **Reactor / Mono** para programación reactiva

## Estructura del proyecto

- `com.weatherhub.weather_service.api`  
  Contiene los **controladores REST** (`WeatherController`) que exponen los endpoints `/api/v1/weather/current` y `/api/v1/ping`.

- `com.weatherhub.weather_service.service`  
  Contiene la lógica de negocio (`WeatherService` y `WeatherServiceImpl`) que consulta la API externa y transforma los datos a `WeatherDTO`.

- `com.weatherhub.weather_service.domain`  
  DTOs y clases de dominio. Por ejemplo `WeatherDTO` para representar la información meteorológica.

- `com.weatherhub.weather_service.config`  
  Configuraciones de Spring, como:
  - `WebClientConfig`: configuración de WebClient para hacer peticiones HTTP externas.
  - `CorsConfig`: configuración de CORS para permitir peticiones desde el frontend (Angular).
