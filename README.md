# Selenium Cucumber Automation Framework

Framework de automatización de pruebas usando **Selenium WebDriver**, **Cucumber** y el patrón **Page Object Model (POM)**.

## Estructura del Proyecto

```
src/
├── test/
│   ├── java/
│   │   └── com/example/
│   │       ├── pages/          # Page Object Model classes
│   │       │   ├── BasePage.java
│   │       │   └── GooglePage.java
│   │       ├── steps/          # Cucumber step definitions
│   │       │   └── GoogleSteps.java
│   │       ├── runners/        # Test runners
│   │       │   └── TestRunner.java
│   │       └── utils/          # Utilidades (Driver Manager, etc.)
│   │           └── DriverManager.java
│   └── resources/
│       └── features/           # Archivos .feature de Cucumber
│           └── Google.feature
```

## Requisitos Previos

- Java 11 o superior
- Maven 3.6 o superior
- Google Chrome instalado (para ejecutar las pruebas)

## Dependencias Principales

- **Selenium WebDriver 4.15.0** - Automatización del navegador
- **Cucumber 7.14.0** - Framework BDD
- **WebDriverManager 5.6.3** - Gestión automática de drivers
- **JUnit 4.13.2** - Framework de testing
- **Log4j 2.21.0** - Logging

## Configuración

### 1. Instalar Dependencias

```bash
mvn clean install
```

### 2. Ejecutar las Pruebas

```bash
mvn test
```

O ejecutar un archivo .feature específico:

```bash
mvn test -Dtest=TestRunner
```

## Estructura POM

### BasePage
Clase base que contiene métodos comunes para interactuar con elementos web:
- `click()` - Clica en un elemento
- `type()` - Escribe en un campo
- `getText()` - Obtiene el texto de un elemento
- `waitForElementVisibility()` - Espera a que un elemento sea visible

### GooglePage
Clase que representa la página de Google:
- `navigateToGoogle()` - Navega a Google
- `searchFor()` - Realiza una búsqueda
- `getSearchBoxValue()` - Obtiene el valor del campo de búsqueda

## Archivos Feature (Cucumber)

Los archivos `.feature` están ubicados en `src/test/resources/features/` y definen los escenarios de prueba en Gherkin:

```gherkin
Feature: Google Search Functionality
  Scenario: User performs a basic search on Google
    Given User navigates to Google
    When User searches for "Selenium WebDriver"
    Then Search results should be displayed
```

## Patrón Page Object Model

El patrón POM se utiliza para:
- **Encapsular** los elementos de la página
- **Reutilizar** métodos de interacción
- **Facilitar** el mantenimiento del código
- **Separar** la lógica de prueba de la lógica de interacción con la UI

## Ejecutar Pruebas con Maven

```bash
# Limpiar y ejecutar
mvn clean test

# Solo compilar
mvn clean compile

# Generar reporte
mvn clean test
```

## Reports

Los reportes de Cucumber se generan en:
- `target/cucumber-reports.html`

## Agregar Nuevas Pruebas

1. Crear un nuevo archivo `.feature` en `src/test/resources/features/`
2. Crear una nueva Page Object class en `src/test/java/com/example/pages/`
3. Crear los step definitions en `src/test/java/com/example/steps/`
4. Ejecutar con Maven

## Notas

- Los drivers se manejan automáticamente con WebDriverManager
- Se utiliza WebDriverWait para esperas implícitas
- Las pruebas se ejecutan en modo headless por defecto (modificable en DriverManager)

## Autor

Automation Framework Example
