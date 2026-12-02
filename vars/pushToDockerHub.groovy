def call(String dockerHubToken, String projectName){
  echo 'Pushing the code to Docker Hub'
    withCredentials([usernamePassword(credentialsId: "${dockerHubToken}",
            usernameVariable: 'U', passwordVariable: 'P')]){
                sh "docker login -u $U -p $P"
      
                sh "docker image tag $U/${projectName}:latest $U/${projectName}:latest"
                sh "docker image tag $U/${projectName}:latest $U/${projectName}:${env.BUILD_NUMBER}" // jenkins jobs count
      
                sh "docker push ${U}/django-notes-app:${env.BUILD_NUMBER}" // for tag
                sh "docker push ${U}/${projectName}:latest" // for latest
    }
}
