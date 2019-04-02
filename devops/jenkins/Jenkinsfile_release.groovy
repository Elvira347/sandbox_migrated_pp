@Library('uni-pipeline-libs') _
properties([
        parameters([
                string(name: 'REL_VER', defaultValue: 'next', description: 'Choose the next release version or next for auto-increment'),
        ])
])

// First time guard
if (!params.containsKey('REL_VER')) {
    error "Mis-aligned set of parameters. Please try to run the job again"
}

uni.mavenBuild {

    office.notifyTeamsOnFailure {

        def project = uni.checkout()

        uni.validateBranchBuild(project.version)

        stage("Prepare release") {


            // Pre-release checks
            // Add enforcer plugin in a pre-merge profile?
            // 3.0.0 stuff available, but no release after M2 'mvn enforcer:enforce -Drules=requireReleaseDeps'

            sh "git config --global user.email 'noreply@nets.eu'"
            sh "git config --global user.name 'Jenkins'"
            sh "git config --global push.default simple"


        }

        stage("Create release") {
            def credentials = uniEnvironment.getCurrent().jenkinsSSH
            def relVer = params.REL_VER == 'next' ? '' : "-DreleaseVersion=${params.REL_VER}"

            sshagent([credentials]) {
                uni.mvn "com.amashchenko.maven.plugin:gitflow-maven-plugin:1.11.0:release $relVer " +
                        "-DargLine='-s devops/maven/maven-settings.xml'"
            }
        }

        stage("Build Master Version") {

            sh "git checkout master"
            def pom =  readMavenPom file: 'pom.xml'
            platform.login 'TEST'
            uni.mvn "-Popenshift,image -Dfabric8.namespace=uni-stage"

            if (pom.properties.uniplatform) {
                build job: '/uni-deployments/update-application-version',
                        parameters: [
                                string(name: 'SELECTED_ENV', value: pom.properties.uniplatform),
                                string(name: 'SELECTED_APP', value: pom.artifactId),
                                string(name: 'SELECTED_VERSION', value: pom.version)
                        ], wait: false

            } else {
                echo "No uniplatform specified."
            }

        }


    }
}