@Library('uni-pipeline-libs') _
// Properties can be set on a global or per branch level....

// Credentials:
// - bindCredentialsId (Jenkins user credentials, determined automatically)
// - bindSSHCredentialId (Jenkins SSH credentials, determined automatically)

// maven options
// - mvnSettings:  point to a settings file, default devops/maven/maven-settings.xml
// - mavenXms:     Maven Memory Size, 256m
// - mavenXmX:     Maven Max Memory Size, 1024m
// - mvnExtraArgs: Add these args to *all* maven stages
// - mvnProfiles:  Maven profiles enabled on *all* maven stages

// Openshift deployment (Using mvn fabric8:build fabric8:deploy)
// - deployable:         Is this artifact deployable on openshift (Default false)
// - openshiftNamespace: Openshift namespace to use (default o3p-t)
// - replicaCount:       Default amount of replicas on pods
// - deployProfiles:     Add these profiles on deployment
// - deployExtraArgs:    Add these args to deployment

// Overridable global properties (Should not be necessary though)
// - branch:               The name of the branch we are on (Automatically determined, or set to 'default')
// - allowedNexusBranches: Branches from where we deploy to Nexus (Default is master, develop, default)
configMap = [
        master: [
                deployable    : true,
                deployProfiles   : "openshift,o3p-repository"
        ]
]
uniPipeline.buildApplication(configMap)
