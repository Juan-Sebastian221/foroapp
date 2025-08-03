# ForoApp

Esta es una API REST para un foro de discusión, hecha con Java, Spring Boot y MySQL. Este proyecto es parte de un curso de Alura Latam.

## ¿Qué hace esta API?

Permite:

- Crear nuevos temas o preguntas (tópicos).
- Ver la lista de todos los temas.
- Ver un tema por su ID.
- Actualizar un tema.
- Eliminar un tema.
- Proteger las rutas con inicio de sesión usando JWT (JSON Web Token).

## Tecnologías usadas

- Java 17
- Spring Boot 3
- MySQL 8
- Maven
- Spring Security con JWT

## ¿Cómo usar este proyecto?

1. Clona el repositorio.
2. Crea una base de datos en MySQL llamada `foroapp`.
3. Crea un archivo `application.properties` con tus propios datos (usuario y contraseña de la base de datos).
4. Corre la aplicación desde tu IDE (como IntelliJ o Eclipse).
5. Usa Insomnia o Postman para probar las rutas.
