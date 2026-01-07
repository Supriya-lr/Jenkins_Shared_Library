def call(){
    stage('Build'){
        echo 'Starting Maven Build...'
        sh 'mvn clean install'
    }
}