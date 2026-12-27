def call(String ImageName, String ImageTag, String DockerHubUser){
  echo 'Build stage'
  sh "docker build -t ${DockerHubUser}/${ImageName}:${ImageTag} ."
}
