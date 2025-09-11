pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3.9'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/FlyPegasus/MakeMyTrip-Test-Automation.git'
            }
        }

        stage('Build & Test') {
            steps {
                bat 'mvn clean test'
            }
        }

        stage('Archive Reports') {
            steps {
                junit '/target/surefire-reports/*.xml'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target//*.jar', fingerprint: true
        }
        success {
            echo '✅ Build & Tests passed!'
        }
        failure {
            echo '❌ Build failed. Check reports.'
        }
    }
}