<p align="center">
  <img src="frontend/public/MDA-LOGO.png" alt="Logo Misión de Avivamiento" width="140">
</p>

<h1 align="center">MDA Conecta</h1>

<p align="center">
  <b>Plataforma centralizada de ministerios y eventos para la iglesia Misión de Avivamiento (Vitoria)</b><br>
  Proyecto final de 2º de DAW · UNIR FP
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Angular-22-DD0031?logo=angular&logoColor=white" alt="Angular">
  <img src="https://img.shields.io/badge/TypeScript-6-3178C6?logo=typescript&logoColor=white" alt="TypeScript">
  <img src="https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-4-6DB33F?logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white" alt="MySQL">
  <img src="https://img.shields.io/badge/estado-en%20desarrollo-FF6B00" alt="Estado">
</p>

<!-- AQUÍ VA LA CAPTURA DE LA PÁGINA DE INICIO -->

## 💡 El problema

La iglesia Misión de Avivamiento coordina **11 ministerios** (alabanza, jóvenes, escuela dominical…) con papel, hojas de Excel sueltas y grupos de WhatsApp. Eso provoca:

- **Datos duplicados** de voluntarios que sirven en varios ministerios a la vez.
- **Horarios que se solapan** al no haber un calendario común.
- **Material interno sin un sitio seguro** para cada ministerio.
- **Inscripciones a eventos a mano**, que consumen mucho tiempo.

Los programas de gestión de iglesias que existen están en inglés, son complejos y se pagan por suscripción en dólares. **MDA Conecta** es una solución a medida, en español y fácil de usar.

## 👥 Roles y casos de uso

La aplicación usa control de acceso por roles, con permisos que se van sumando:

| Rol | Qué puede hacer |
|---|---|
| **Visitante** | Ver horarios y eventos públicos, inscribirse a eventos sin cuenta y enviar consultas |
| **Miembro** | Iniciar sesión, ver sus turnos de servicio, descargar el material de sus ministerios e inscribirse a eventos |
| **Líder de ministerio** | Asignar turnos a su equipo, subir material y ver los miembros de su ministerio |
| **Administrador** | Gestionar usuarios, roles, ministerios y eventos de toda la iglesia |


## ✨ Estado del proyecto

**✅ Hecho**
- API REST completa con 9 recursos: usuarios, roles, ministerios, pertenencias, eventos, inscripciones, turnos, materiales y consultas
- Subida y descarga de archivos (materiales) y documentación de la API con Swagger
- Página de inicio con vídeo de cabecera, horarios, emisión en directo y próximos eventos
- Registro, inicio de sesión y perfil de usuario
- Rutas protegidas con *guards* (usuario con sesión y administrador)
- Panel de administración de usuarios (cambio de rol) y de ministerios (asignar y dar de baja miembros)

**🚧 En desarrollo**
- Pantallas de eventos e inscripciones, contacto, turnos y materiales
- Seguridad con Spring Security y contraseñas cifradas con BCrypt
- Despliegue en un servidor

## 🛠️ Tecnologías

| Parte | Tecnologías |
|---|---|
| Frontend | Angular 22 (componentes standalone, *signals*, *lazy loading*, guards, interceptor HTTP), TypeScript, CSS |
| Backend | Java 25, Spring Boot 4, Spring Data JPA / Hibernate, Bean Validation, Lombok, Swagger (springdoc-openapi) |
| Base de datos | MySQL 8 (MariaDB compatible), diseñada con MySQL Workbench |
| Metodología | Scrum en 3 sprints, Git y GitHub con ramas por desarrollador y Pull Requests |

## 🏗️ Arquitectura

Arquitectura cliente-servidor en tres capas: **Angular (SPA)** → **API REST en Spring Boot** → **MySQL**.

```
backend/    API REST en Spring Boot
            entidades → repository → service → restcontroller (con DTOs)
frontend/   Aplicación Angular
            core/ (modelos, servicios, guards, interceptor)
            features/ (auth, usuarios, admin, publico)
            shared/ (navbar, footer)
database/   Scripts SQL: creación, datos de prueba y consultas
docs/       Diagramas y diseño
```

## 🗄️ Base de datos

9 tablas normalizadas. Algunas decisiones de diseño:

- **Login por email**, sin DNI obligatorio, para que puedan registrarse también personas extranjeras.
- **Roles en su propia tabla** en vez de un ENUM, para poder añadir roles nuevos sin cambiar la estructura.
- **Relación N:M usuario ↔ ministerio** con la tabla `pertenencia` y una restricción `UNIQUE` para evitar duplicados.
- **Inscripciones para visitantes sin cuenta**: `usuario_id` puede ser `NULL` y se guardan nombre y email.
- **Consultas independientes** de los usuarios, con un campo `consulta_atendida` para el panel de administración.

<p align="center">
  <img src="docs/diagrama-er.png" alt="Diagrama entidad-relación" width="750">
</p>


## 🎨 Diseño (UI/UX)

Sistema de diseño propio, minimalista y responsive (rejilla de 12 / 8 / 4 columnas):

- **Colores** sacados del logo de la iglesia: naranja `#FF6B00` para las acciones, `#E65100` para hover y `#121212` para textos, con un 85 % de espacio en blanco.
- **Tipografías:** Montserrat para títulos e Inter para el texto.
- **Iconos:** Material Symbols Outlined.
- Antes de programar se hicieron **wireframes a mano y wireflows** de los recorridos principales.

<p align="center">
  <img src="docs/paleta-colores.png" alt="Paleta de colores" width="260">
  &nbsp;&nbsp;
  <img src="docs/logo-variantes.png" alt="Variantes del logo" width="420">
</p>

<details>
<summary><b>Ver wireflows y componentes</b></summary>

**Inscripción a un evento**
<img src="docs/wireflow-inscripcion.png" alt="Wireflow de inscripción">

**Formulario de contacto**
<img src="docs/wireflow-contacto.png" alt="Wireflow de contacto">

**Botones y estados**
<img src="docs/componentes-ui.png" alt="Componentes UI">
</details>

## 🔌 Endpoints principales

| Recurso | Ejemplos |
|---|---|
| `/usuarios` | `POST /login`, `POST /registro`, `PUT /cambiarrol/{idUsuario}/{rol}`, `GET /sinMinisterio` |
| `/ministerios` | CRUD de ministerios |
| `/pertenencias` | `POST /asignar/{idUsuario}/{idMinisterio}`, `DELETE /baja/{idUsuario}/{idMinisterio}` |
| `/eventos` | `GET /proximos`, `GET /sin-inscripciones` |
| `/inscripciones` | `GET /evento/{idEvento}`, `GET /evento/{idEvento}/total` |
| `/turnos` | `GET /ministerio/{id}`, `GET /idUsuario/{id}` |
| `/materiales` | `POST /subir` (multipart), `GET /{id}/descargar` |
| `/consultas` | `GET /pendientes`, `PUT /{id}/atendida` |

Con el backend arrancado, la documentación completa está en **Swagger**: http://localhost:8087/swagger-ui.html

## 🚀 Cómo ejecutarlo en local

**Requisitos:** Java 25, Node.js y npm, MySQL o MariaDB (por ejemplo con XAMPP)

1. **Base de datos.** Ejecuta en este orden los scripts de `database/`:
   1. `MDA.sql` (crea la base de datos `mda` y las tablas)
   2. `MDA.DatosInsertados.sql` (datos de prueba)
   3. `CAMBIOS  EN BD DE MDA.sql` (últimos cambios de estructura)
2. **Backend.** Revisa el puerto, usuario y contraseña de MySQL en `backend/src/main/resources/application.properties` (por defecto `localhost:3310`, usuario `root`) y arranca:
   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```
   La API queda en http://localhost:8087
3. **Frontend.**
   ```bash
   cd frontend
   npm install
   npm start
   ```
   Abre http://localhost:4200

## 👩‍💻 Equipo

| | Integrante |
|---|---|
| 👩‍💻 | **Laura Medina** · [GitHub](https://github.com/lauramedina-m) · [LinkedIn](ENLACE_LINKEDIN) |
| 👨‍💻 | **Jorge Toro** · [GitHub](https://github.com/JorgeToroP) |
| 👩‍💻 | **Andrea Corzo** · [GitHub](https://github.com/andreacorzo16) |

Tutores: Tomás Escudero y César Carrión · UNIR FP, 2026
