def call(String ImageName, String ImageTag, String DockerHubUser){
  withCredentials([usernamePassword(
            credentialsId: "dockerHubCred",
            passwordVariable: "dockerHubPass",
            usernameVariable: "dockerHubUser"
        )]) {
            sh "docker login -u ${dockerHubUser} -p ${dockerHubPass}"
        }
        sh "docker push ${dockerHubUser}/${ImageName}:${ImageTag}"
}
