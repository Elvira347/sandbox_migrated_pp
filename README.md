### Subscription-sandbox app

The subscription-sandbox microservice:

- Published a simple "catch-all" Subscription that allows Notifications to work in the sandbox mode.

#### Running locally

Will be listening on port 8085.

#### Release

Releases are now done on Openshift.


#### Deploy to openshift


Deploy the image and the openshift configuration separately:

```bash
mvn -Popenshift,image -Dfabric8.namespace=<namespace>
mvn -Popenshift,config [-Dspring.profiles.active=cloud,sandbox} -Dfabric8.namespace=<namespace>
```

NOTE, that the spring profiles are optional, default value is cloud.