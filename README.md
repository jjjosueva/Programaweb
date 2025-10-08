# MVC CRUD + Login (Spring Boot, Thymeleaf, H2)

Aplicación demo con:
- MVC + Thymeleaf
- CRUD de **Libros**
- **Login** con Spring Security
- Rutas `/books/**` protegidas (no accesibles sin autenticación)
- Base de datos **H2 en memoria**

## Credenciales
- **Usuario**: `admin`
- **Contraseña**: `admin123`

## Requisitos
- JDK 17
- Maven 3.9+
- IntelliJ IDEA

## Ejecutar
1. Abrir el proyecto en IntelliJ: *File → Open…* y seleccionar `pom.xml`.
2. Correr la app con el botón **Run** (o `mvn spring-boot:run`).
3. Navegar a `http://localhost:8080` → verás el **Login**.
4. Tras iniciar sesión, accedes a `/books` (lista, crear, editar, eliminar).

> La consola H2 está en `/h2-console` (JDBC URL: `jdbc:h2:mem:demo`).

## Qué mostrar en el video (≤ 3 min)
1. Intentar abrir `http://localhost:8080/books` sin login → redirige a `/login`.
2. Iniciar sesión con `admin/admin123` → entra a `/books`.
3. Crear un libro, editarlo y eliminarlo.
4. Cerrar sesión y comprobar que `/books` ya no es accesible.

## Estructura
- `src/main/java/com/example/mvccrudlogin/...`
  - `auth/` entidad y repositorio de usuarios
  - `books/` entidad y repositorio de libros
  - `security/` configuración de Spring Security
  - `config/` datos iniciales
  - `web/` controladores MVC
- `src/main/resources/templates/` vistas Thymeleaf

## Licencia
MIT
