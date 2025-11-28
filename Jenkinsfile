pipeline {
    agent any

    tools {
        maven 'M3'
        jdk 'JDK21'
    }

    environment {
        ARTIFACT_NAME = 'jenkins-demo'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Demonit24/L6.git'
                // Для реального репозитория: url: 'https://github.com/your-repo/jenkins-demo-project.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts 'target/*.jar'
                }
            }
        }

        stage('Code Analysis') {
            steps {
                bat 'mvn checkstyle:checkstyle'
                // или использовать SonarQube если настроен
            }
        }

        stage('Deploy to Staging') {
            when {
                branch 'develop'
            }
            steps {
                echo 'Deploying to staging environment...'
                // Здесь могут быть команды деплоя
                bat 'echo "Staging deployment completed"'
            }
        }

        stage('Production Release') {
            when {
                branch 'main'
            }
            steps {
                echo 'Starting production release...'
                bat '''
                    java -jar target/jenkins-demo-1.0-SNAPSHOT.jar
                    echo "Production release completed"
                '''
            }
        }
    }

    post {
        always {
            emailext (
                subject: "Build Result: ${currentBuild.fullDisplayName}",
                body: "Build ${currentBuild.result}: ${env.BUILD_URL}",
                to: "denis240507b@gmail.com"
            )
        }
        success {
            echo 'Build completed successfully!'
        }
        failure {
            echo 'Build failed!'
        }
    }
}