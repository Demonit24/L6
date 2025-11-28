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
                git branch: 'develop', url: '/path/to/your/local/repo/jenkins-demo-project'
                // Для реального репозитория: url: 'https://github.com/your-repo/jenkins-demo-project.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts 'target/*.jar'
                }
            }
        }

        stage('Code Analysis') {
            steps {
                sh 'mvn checkstyle:checkstyle'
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
                sh 'echo "Staging deployment completed"'
            }
        }

        stage('Production Release') {
            when {
                branch 'main'
            }
            steps {
                echo 'Starting production release...'
                sh '''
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
                to: "developer@example.com"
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