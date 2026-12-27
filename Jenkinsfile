pipeline {
    agent any

    parameters {
        choice(name: 'ENVIRONNEMENT', choices: ['dev', 'staging', 'prod'], description: 'Environnement cible')
        booleanParam(name: 'SKIP_TESTS', defaultValue: false, description: 'Sauter les tests')
        string(name: 'VERSION_SUFFIX', defaultValue: 'local', description: 'Suffixe de version')
    }

    environment {
        APP_NAME = 'jenkins-demo'
        VERSION  = "1.0.${env.BUILD_NUMBER}"
        GITHUB_CREDENTIALS = credentials('github-token')
    }


    stages {
        stage('Build') {
          steps {
              echo "Construction de ${APP_NAME} version ${VERSION}"
              bat 'mvn clean package -DskipTests'
          }
        }

        stage('Test') {
            when { expression { !params.SKIP_TESTS } }
            steps {
                bat 'mvn test'
            }
        }

        stage('Archive') {
                    steps {
                        archiveArtifacts artifacts: "target/*.jar", fingerprint: true
                    }
                }

                stage('Deploy (simulé)') {
                    when {
                        branch 'main'
                    }
                    steps {
                    echo "Déploiement vers ${params.ENVIRONNEMENT} — ${APP_NAME} ${VERSION}-${params.VERSION_SUFFIX}"
                        bat '''
                            if not exist deploy mkdir deploy
                            copy target\\*.jar deploy\\
                        '''
                    }
                }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
        success {
            echo "Build ${env.BUILD_NUMBER} réussi — ${APP_NAME} ${VERSION}"
        }
        failure {
            echo "Build ${env.BUILD_NUMBER} échoué"
        }
    }
}
