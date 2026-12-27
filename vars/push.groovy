
def call(String ImageName, String ImageTag, String DockerHubUser) {

    withCredentials([usernamePassword(
        credentialsId: 'dockerHubCred',
        usernameVariable: 'dockerHubUser',
        passwordVariable: 'dockerHubPass'
    )]) {

        // Login securely
        sh 'echo "$dockerHubPass" | docker login -u "$dockerHubUser" --password-stdin'

        // Tag image
        sh "docker image tag ${ImageName}:${ImageTag} ${DockerHubUser}/${ImageName}:${ImageTag}"

        // Push image
        sh "docker push ${DockerHubUser}/${ImageName}:${ImageTag}"

        // Logout
        sh 'docker logout'
    }
}
