def call(String url, String branch){
  echo 'Code stage'
  git url: 'https://github.com/LondheShubham153/django-notes-app.git',branch: 'main'
  echo "Code cloning successful"
}
