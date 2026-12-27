def call(String ImageName, String ImageTag, string DockerHubUser){
  echo 'Build stage'
  sh "docker build -t ${DockerHubUser}/${ImageName}:${ImageTag} ."
}
