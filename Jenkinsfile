pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3.9'
    }
    
    parameters {
        choice(
            name: 'SUITE',
            choices: ['-Psmoke', '-Pregression', 'testng.xml'],
            description: 'Choose which TestNG suite to run'
        )
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/FlyPegasus/MakeMyTrip-Test-Automation.git'
            }
        }

        stage('Build & Test') {
            steps {
                bat 'mvn clean test ${params.SUITE}'
            }
        }

        stage('Archive Reports') {
            steps {
                junit '/target/surefire-reports/*.xml'
            }
        }
    }

    post {
        success {
            echo '✅ Build & Tests passed!'
        }
        failure {
            echo '❌ Build failed. Check reports.'
        }
    }
}