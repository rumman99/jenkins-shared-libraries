def call(String dockerHubToken, String projectName, String imageTag){
  echo 'Pushing the code to Docker Hub'
    withCredentials([usernamePassword(credentialsId: "${dockerHubToken}",
            usernameVariable: 'U', passwordVariable: 'P')]){
                sh "docker login -u $U -p $P"
                sh "docker image tag django-notes-app:latest $U/${projectName}:latest"
                sh "docker image tag django-notes-app:latest $U/${projectName}:${env.BUILD_NUMBER}"
                sh "docker push ${U}/django-notes-app:${env.BUILD_NUMBER}" // for tag
                sh "docker push ${U}/${projectName}:latest" // for latest
    }
}
