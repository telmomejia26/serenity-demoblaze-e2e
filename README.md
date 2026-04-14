# 🚀 Proyecto de Automatización - Demoblaze

## 📌 Descripción

Este proyecto contiene la automatización de pruebas funcionales E2E (UI) y pruebas de servicios REST (API) para la aplicación **Demoblaze**.

Se implementaron dos tipos de pruebas:

* ✅ **Pruebas E2E (UI)** usando **Serenity BDD + Screenplay**
* ✅ **Pruebas API** usando **Karate Framework**

---

## 🧰 Tecnologías utilizadas

* Java 17
* Maven
* Serenity BDD (Screenplay)
* Cucumber
* Selenium WebDriver
* Karate (API Testing)
* ChromeDriver

---

## 📁 Estructura del proyecto

```
src
 ├── test
 │   ├── java
 │   │   ├── com.demoblaze
 │   │   │   ├── runners
 │   │   │   ├── stepdefinitions
 │   │   │   ├── tasks
 │   │   │   ├── questions
 │   │   │   └── userinterfaces
 │   │   └── api
 │   │       └── runners
 │   └── resources
 │       ├── features (UI - Cucumber)
 │       └── api (Karate features)
```

---

## 🧪 Escenarios implementados

### 🔹 UI (E2E)

* Agregar productos al carrito
* Visualizar carrito
* Completar formulario de compra
* Finalizar compra

---

### 🔹 API (Karate)

#### Signup

* Crear nuevo usuario
* Intentar crear usuario existente

#### Login

* Login con credenciales correctas
* Login con credenciales incorrectas

---

## ⚙️ Configuración previa

1. Tener instalado:

   * Java 17
   * Maven
   * Google Chrome

2. Configurar ChromeDriver compatible con tu versión de Chrome

---

## ▶️ Ejecución de pruebas

### ✅ Ejecutar SOLO pruebas E2E (UI)

```bash
mvn -Dtest=CompraDemoblazeRunner test
```

---

### ✅ Ejecutar SOLO pruebas API (Karate)

```bash
mvn -Dtest=DemoblazeApiRunner test
```

---

### ✅ Ejecutar TODO el proyecto (UI + API)

```bash
mvn clean verify
```

---

## 📊 Reportes

### 🔹 Serenity (UI)

```
target/site/serenity/index.html
```

---

### 🔹 Karate (API)

```
target/karate-reports/karate-summary.html
```

---

## 📌 Buenas prácticas aplicadas

* Patrón Screenplay
* Separación de responsabilidades (Tasks, Questions, UI)
* Data Driven Testing (DataTable)
* Manejo de esperas explícitas
* Automatización desacoplada

---

## 👨‍💻 Autor

Proyecto desarrollado como ejercicio técnico de automatización QA.
