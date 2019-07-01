### Subscription-sandbox app

The subscription-sandbox microservice:

- Published a simple "catch-all" Subscription that allows Notifications to work in the sandbox mode.

#### Running locally

Will be listening on port 8085.

#### Release

Releases are now done on Openshift.


#### Deploy to openshift


Prerequisite: Login to openshift

```bash
oc login https://paas-api-test.bbsas.no:8443
```

To deploy resources, use:

```bash
mvn -Popenshift-config 
```

To deploy a new image, use:
```bash
mvn -Popenshift-image 
```

Optionally specify another namespace than default with _uniconfig.environment_ parameter, e.g.

````bash
mvn -Duniconfig.environment=uni-qt -Popenshift-image
````

