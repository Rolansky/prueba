pipeline {
    agent any

    tools {
        // Usa el nombre configurado en Jenkins (Global Tool Configuration)
        // Reemplaza jdk11 y Maven_3_8_1 por los nombres de tus herramientas si difieren
        maven 'Maven_3_8_1'
        jdk 'jdk11'
    }

    environment {
        // Define variables globales si es necesario (tags, ambiente, etc.)
        // TAGS = 'smoke'
    }

    stages {
        stage('Checkout') {
            steps {
                // Cambia la URL y credentialsId por los de tu entorno si es necesario
                checkout scm
            }
        }
        stage('Build & Test') {
            steps {
                // Ejecuta las pruebas, puedes personalizar con -Dcucumber.filter.tags o perfiles
                sh 'mvn clean test'
            }
        }
        stage('Publicar Reportes') {
            steps {
                // Publica los reportes JUnit/Cucumber/Allure según tu configuración

                // Reportes de JUnit (Surefire)
                junit '**/target/surefire-reports/*.xml'

                // Reportes de Cucumber en formato JSON
                // Necesario tener plugin Cucumber Reports si quieres reporte HTML adicional
                // cucumber fileIncludePattern: '**/target/cucumber-reports/*.json', buildStatus: 'UNSTABLE'

                // Reportes de Allure (si los generas)
                // allure results: [[path: 'target/allure-results']]
            }
        }
    }

    post {
        always {
            // Archiva logs y screenshots si es necesario:
            archiveArtifacts artifacts: 'target/**/*.png', allowEmptyArchive: true
        }
        failure {
            // Ejemplo de notificación por email (agrega plugin Mailer y configura en Jenkins)
            // mail to: 'qa@tucorreo.com', subject: "Jenkins build FAILED", body: "Fallo la ejecución automatizada de pruebas. Favor revisar."
        }
    }
}

// ---------------
// Notas breves:
// - Personaliza nombres de herramientas según tu Jenkins (tools>maven y tools>jdk).
// - Para publicar reportes avanzados (Cucumber JSON o Allure), instala y configura los plugins requeridos.
// - Puedes usar parámetros para ambientes, tags, etc., agregando a 'environment' o 'parameters'.
// - La integración se basa en la estructura Maven típica observada en tu proyecto.
