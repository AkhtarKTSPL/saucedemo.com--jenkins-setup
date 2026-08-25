pipeline {

    agent any

    tools {
        maven 'Maven-3.9.16'
    }

    stages {

        stage('Check Maven') {
            steps {
                bat '''
                    echo ============================
                    echo Checking Maven
                    echo ============================
                    echo MAVEN_HOME=%MAVEN_HOME%
                    echo PATH=%PATH%
                    where mvn
                    mvn -version
                '''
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