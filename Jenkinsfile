pipeline {
    agent any

    stages {
        stage('Préparation') {
            steps {
                echo 'Début du pipeline'
                bat 'echo Workspace : %WORKSPACE%'
            }
        }

        stage('Build') {
            steps {
                echo 'Étape de construction'
                bat 'dir'
            }
        }

        stage('Test') {
            steps {
                echo 'Étape de test'
                bat 'echo Tests OK'
            }
        }
    }

    post {
        always {
            echo 'Pipeline terminé (succès ou échec)'
        }
        success {
            echo 'Bravo, tout s\'est bien passé !'
        }
        failure {
            echo 'Le pipeline a échoué.'
        }
    }
}
