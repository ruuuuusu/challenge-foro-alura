# Foro Hub API - Challenge Alura

## 📌 Descripción

API REST desarrollada con Spring Boot que permite gestionar tópicos de un foro.

Este proyecto implementa operaciones CRUD completas (crear, listar, actualizar y eliminar tópicos).

---

## 🚀 Funcionalidades

* Crear tópicos
* Listar todos los tópicos
* Obtener un tópico por ID
* Actualizar un tópico
* Eliminar un tópico

---

## 📡 Endpoints

### 📖 Listar tópicos

GET `/topicos`

---

### 🔍 Obtener tópico por ID

GET `/topicos/{id}`

---

### ✏️ Crear tópico

POST `/topicos`

Body:

```json
{
  "titulo": "Ejemplo",
  "mensaje": "Contenido",
  "autor": "Nombre",
  "curso": "Spring"
}
```

---

### 🔄 Actualizar tópico

PUT `/topicos/{id}`

---

### ❌ Eliminar tópico

DELETE `/topicos/{id}`

---

## 🛠️ Tecnologías utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* Base de datos H2

---

## ▶️ Cómo ejecutar el proyecto

```bash
mvnw spring-boot:run
```

---

## 🧪 Pruebas

Los endpoints fueron probados utilizando Thunder Client dentro de Visual Studio Code.

---

## 👨‍💻 Autor

R S