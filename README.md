### Subscription-sandbox app

The subscription-sandbox microservice:

- Published a simple "catch-all" Subscription that allows Notifications to work in the sandbox mode.

#### Running locally

Will be listening on port 8085.

#### Release


To generate a new release:

Stash and push everything to develop branch.

````
mvn verify

mvn:gitflow:release

Verify and enter the version number.
````

This will push 3 commits if everything is as it should be. 
