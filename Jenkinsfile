pipeline {
    agent any

    options {
        timeout(time: 30, unit: 'MINUTES')
        disableConcurrentBuilds()
    }

    environment {
        GRADLE_OPTS = '-Dorg.gradle.daemon=false'
    }

    stages {
        stage('Static analysis') {
            steps {
                sh './gradlew spotlessCheck detekt'
            }
        }
        stage('Build') {
            steps {
                sh './gradlew assembleDebug'
            }
        }
        stage('Unit tests') {
            steps {
                sh './gradlew testDebugUnitTest'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'app/build/test-results/testDebugUnitTest/*.xml'
            archiveArtifacts allowEmptyArchive: true, artifacts: 'app/build/outputs/apk/debug/*.apk, build/reports/detekt/*'
        }
    }
}
