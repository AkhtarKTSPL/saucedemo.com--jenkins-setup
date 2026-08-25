pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
                checkout scm
            }
        }

        stage('Clean') {
            steps {
                echo 'Cleaning previous build...'
                bat 'mvn clean'
            }
        }

        stage('Run Tests') {
            steps {
                echo 'Running Selenium TestNG tests...'
                bat 'mvn test'
            }
        }
    }

    post {

        always {
            echo 'Publishing test results...'
            junit 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Automation tests executed successfully!'
        }

        failure {
            echo 'Automation tests failed!'
        }
    }
}