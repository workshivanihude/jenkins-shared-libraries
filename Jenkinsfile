@Library("shared") _
pipeline{
    agent {label "local-agent"}
    stages {
        stage('hello'){
            steps{
                 script{
                    hello()
                }
            }
        }
        stage('code') { 
            steps {
                script{
                    clone()
                }
            }
        }

        stage('build') {
            steps {
               script{
                    build("notes-app", "latest", "shivanihude")
                }
            }
        }

        
        stage('push') {
            steps {
               script{
                    push("notes-app", "latest", "shivanihude")
                }
            }
        }


        stage('deploy') {
            steps {
                echo 'Deploy stage'
                sh "docker compose down && docker compose up -d"
            }
        }
    }
}
