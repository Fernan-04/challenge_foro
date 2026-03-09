# 🗣️ Foro Hub — API REST con Spring Boot

## 📌 Descripcion

API REST de backend que simula el sistema interno de un foro de preguntas
y respuestas, similar al foro de Alura. Permite gestionar topicos mediante
operaciones CRUD completas, con autenticacion JWT y persistencia en MySQL.

---

## 🛠️ Tecnologias utilizadas

| Tecnologia           | Version  | Funcion                          |
|----------------------|----------|----------------------------------|
| Java                 | 17       | Lenguaje de programacion         |
| Spring Boot          | 4.0.3    | Framework principal              |
| Spring Security      | 6.x      | Autenticacion y autorizacion     |
| Spring Data JPA      | 3.x      | Persistencia ORM                 |
| Hibernate            | 6.x      | Implementacion JPA               |
| MySQL                | 8.x      | Base de datos relacional         |
| Flyway               | 9.x      | Migraciones de base de datos     |
| JWT (Auth0)          | 4.4.0    | Tokens de autenticacion          |
| Lombok               | 1.18.x   | Reduccion de codigo boilerplate  |

---

## 📁 Estructura del proyecto
```
src/
└── main/
    ├── java/
    │   └── med/voli/challenge_foro_/API/
    │       ├── ChallengeForoApiApplication.java
    │       ├── controller/
    │       │   ├── TopicoController.java
    │       │   └── AutenticacionController.java
    │       ├── domain/
    │       │   ├── topico/
    │       │   │   ├── Topico.java
    │       │   │   ├── TopicoRepository.java
    │       │   │   ├── StatusTopico.java
    │       │   │   ├── DatosRegistroTopico.java
    │       │   │   ├── DatosActualizarTopico.java
    │       │   │   ├── DatosRespuestaTopico.java
    │       │   │   └── DatosListadoTopico.java
    │       │   └── usuario/
    │       │       ├── Usuario.java
    │       │       └── UsuarioRepository.java
    │       └── infra/
    │           ├── security/
    │           │   ├── SecurityConfigurations.java
    │           │   ├── SecurityFilter.java
    │           │   ├── TokenService.java
    │           │   ├── AutenticacionService.java
    │           │   ├── DatosAutenticacion.java
    │           │   └── DatosTokenJWT.java
    │           └── errores/
    │               └── TratadorDeErrores.java
    └── resources/
        ├── application.properties
        └── db/
            └── migration/
                ├── V1__crear_tabla_topicos.sql
                └── V2__crear_tabla_usuarios.sql
```
