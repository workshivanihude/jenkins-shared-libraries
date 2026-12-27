def call(String ImageName, String ImageTag, Stging DockerHubUser){
  echo 'Build stage'
  sh "docker build -t ${DockerHubUser}/${ImageName}:${ImageTag} ."
}
