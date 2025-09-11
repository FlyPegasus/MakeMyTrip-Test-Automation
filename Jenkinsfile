pipeline {
    agent any

    tools {
        // Jenkins will install JDK & Maven automatically if configured
        jdk 'JDK21'  // Use the name from Jenkins Global Tool Config
        maven 'Maven3.9' // Optional if not using mvnw
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/FlyPegasus/MakeMyTrip-Test-Automation.git'
            }
        }

        stage('Build & Test') {
            steps {
                // If using mvnw (recommended)
                bat 'mvn clean install'
                bat 'mvn clean test'
                // On Windows agents use: bat 'mvnw.cmd clean test'
            }
        }

        stage('Archive Reports') {
            steps {
                junit '/target/surefire-reports/*.xml'
                publishTestNGResults testNGPattern: '/test-output/testng-results.xml'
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