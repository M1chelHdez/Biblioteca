📚 Sistema de Gestión de Biblioteca – Prueba Técnica
📌 Descripción General

Este proyecto corresponde a una prueba técnica para un proceso de entrevista.
Se desarrolló un Sistema de Gestión de Biblioteca que permite administrar de forma integral:

📘 Libros

👤 Estudiantes

🔄 Préstamos

↩️ Devolución de préstamos

El objetivo principal del proyecto fue demostrar conocimientos en:

Diseño de API REST

Modelado relacional de base de datos

Implementación de reglas de negocio

Integración frontend–backend

Aplicación de buenas prácticas de desarrollo

🏗 Arquitectura del Proyecto

El sistema está dividido en backend y frontend, manteniendo una separación clara de responsabilidades.

🔹 Backend

Java 17

Spring Boot

MyBatis

Oracle Database 21c XE

Arquitectura por capas:

Controller

Service

Mapper

DTOs para requests y responses

Manejo de excepciones personalizadas

Uso de transacciones para operaciones críticas

🔹 Frontend

Angular 18

Standalone Components

TypeScript

Reactive Forms

Bootstrap 5

Consumo de API REST

🗄 Modelo de Base de Datos
📘 LIBRO

Contiene la información general del libro (título, autor, disponibilidad, etc.).

👤 ESTUDIANTE

Almacena los datos del estudiante.

🔄 PRESTAMO

Registra los préstamos realizados entre libros y estudiantes.

Características del modelo:

Llaves primarias con IDENTITY

Llaves foráneas para integridad referencial

Estados controlados mediante lógica de negocio

Índices para mejorar el rendimiento

🔌 Endpoints Principales
📘 Libros
GET    /api/libros
POST   /api/libros
PUT    /api/libros/{id}
👤 Estudiantes
GET    /api/estudiantes
POST   /api/estudiantes
🔄 Préstamos
GET    /api/prestamos
POST   /api/prestamos
PUT    /api/prestamos/{id}/devolver
👨‍💻 Autor

Proyecto desarrollado como prueba técnica, enfocado principalmente en:

Integración Full Stack

Validaciones de negocio
