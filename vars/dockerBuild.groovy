def call(String projectName, String imageTag, String userName){
    echo 'Building the code with docker'
    sh "docker build -t ${userName}/${projectName}:${imageTag} ."
}
