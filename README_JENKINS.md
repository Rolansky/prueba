# Guía Rápida: Configuración y Ejecución de Pruebas Automatizadas en Jenkins

## Opciones disponibles

Esta guía describe cómo ejecutar tus pruebas automatizadas Selenium + Java + Cucumber con Maven en dos variantes populares de Jenkins:

- **A) Jenkins Pipeline con Jenkinsfile** (configurado en la raíz del proyecto, ya listo para versionar).
- **B) Freestyle Job clásico** (configuración guiada paso a paso para equipos que prefieren interfaz gráfica).

---

## A) Jenkins Pipeline (Jenkinsfile)

1. Sube este repositorio a tu control de versiones asegurando que el archivo `Jenkinsfile` esté en la raíz.
2. En Jenkins, selecciona "Nuevo Item" > "Pipeline" y vincula tu repo (configura acceso a GIT si corresponde).
3. Jenkins detectará automáticamente el Jenkinsfile y usará la definición para compilar, ejecutar y publicar resultados de pruebas.
4. **Reportes:**
   - JUnit: configurado por defecto (`target/surefire-reports/*.xml`).
   - Puedes activar publicación de reportes Cucumber (requiere plugin), Allure, etc., personalizando el Jenkinsfile.
5. Para ambientes/tags puedes parametrizar el pipeline editando la sección de `environment` o agregando parámetros.

---

## B) Configuración Freestyle Job Clásica

### 1. Crear el Job

- En Jenkins, haz clic en “Nuevo Item”.
- Pon un nombre representativo (ej: `Automated-UI-Tests`).
- Selecciona “Proyecto tipo Freestyle”.

### 2. Control de versiones

- En la sección “Código fuente”, selecciona:
  - **Git**
  - URL de tu repositorio.
  - Configura credenciales si es necesario.

### 3. Ejecución de pruebas

- Ve a la sección “Compilar/Build”.
- Elige **Invocar objetivos de Maven** (o “Invoke top-level Maven targets”).
- Comando para ejecución completa:
  ```
  clean test
  ```
- Si usas tags o perfiles:
  ```
  clean test -Dcucumber.filter.tags="@smoke" -PseleccionaPerfil
  ```

### 4. Reportes post-ejecución

- **JUnit:**  
  Añade acción post-build “Publicar resultados de pruebas de JUnit” apuntando a:
  ```
  **/target/surefire-reports/*.xml
  ```

- **Cucumber Report (opcional):**
  - Instala y agrega el plugin "Cucumber Reports" en Jenkins.
  - Añade acción post-build “Publish Cucumber Results” apuntando a:
    ```
    **/target/cucumber-reports/*.json
    ```

- **Allure Report (opcional):**
  - Instala plugin Allure.
  - Añade acción post-build “Allure Report” con path de resultados (usualmente `target/allure-results`).

- **Screenshots o logs:**
  - Agrega “Archivar los artefactos” (`Archive the artifacts`):
    ```
    target/**/*.png
    target/**/*.log
    ```
---

## Buenas Prácticas

- Valida que PATH a Maven y Java estén correctos (ver “Global Tool Configuration” en Jenkins).
- Mantén tus reportes accesibles desde Jenkins (útil para auditoría y debugging.)
- Documenta cualquier perfil/tag requerido en tu README principal.
- Si usas datos parametrizados, asegúrate de que Jenkins/servidor acceda a los archivos necesarios (.csv/.xlsx/etc).
- Considera añadir notificaciones por correo, Slack u otros canales.

---

## Referencias Útiles

- [Jenkins Pipeline Syntax](https://www.jenkins.io/doc/book/pipeline/syntax/)
- [Plugin Cucumber Reports](https://plugins.jenkins.io/cucumber-reports/)
- [Plugin Allure Jenkins](https://plugins.jenkins.io/allure-jenkins-plugin/)

---

*Archivo generado automáticamente para guiar la integración continua dependiendo de las necesidades y preferencias del equipo. Cualquier consulta, contactar al equipo de QA Automation.*
