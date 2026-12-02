def call(String url, String branch, String sshCredential){
  echo 'Cloning the code'
  git url: "${url}", branch: "${branch}", credentialsId: "${sshCredential}"
}
