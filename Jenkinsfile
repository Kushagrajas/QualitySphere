
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
        allure 'Allure'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out QualitySphere'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Running QualitySphere UI and Database tests'

                withCredentials([
                    string(credentialsId: 'mysql-password',
                           variable: 'MYSQL_PASSWORD')
                ]) {
                    bat 'mvn -B clean test'
                }
            }
        }

        stage('Allure Report') {
            steps {
                allure([
                    includeProperties: false,
                    jdk: '',
                    results: [[path: 'target/allure-results']]
                ])
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }
    }
}
