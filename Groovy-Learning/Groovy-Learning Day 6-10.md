Day-6:
=====

Groovy Methods, Parameters and Return Values

Today's goal: Learn how to create reusable methods in Groovy and understand how to pass information into a method and receive results back.

This is an important topic because later, in Phase 2, we'll use these concepts to build reusable Jenkins Shared Library steps inside vars/ files.

What is a method?
----------------

* A method is a reusable block of code that performs a specific operation.

* Imagine you have five microservices and need to print a build message for each one.

      def buildApplication() {
          println("Building application")
      }
      
      buildApplication()
      buildApplication()
      buildApplication()

Methods with parameters:
-------------------------

* A parameter allows us to pass information into a method.

* Consider our microservices example.

      def buildApplication(service) {
          println("Building ${service}")
      }
      
      buildApplication("user-service")
      buildApplication("payment-service")
      buildApplication("order-service")

<img width="681" height="342" alt="image" src="https://github.com/user-attachments/assets/5fc40e21-330b-48d0-b113-5d16244e0214" />

Methods with multiple parameters:
---------------------------------

* A method can accept multiple parameters.

* Real Jenkins example: building a Docker image using a service name and image version.

      def buildDockerImage(service, version) {
      
          println("Building Docker image")
      
          println("Image: ${service}:${version}")
      }
      
      buildDockerImage("user-service", "v1.0")
      buildDockerImage("payment-service", "v2.0")

* The first argument is assigned to service, and the second to version.

Methods with return values:
--------------------------

* So far, our methods have only printed messages.

* But sometimes we need a method to calculate or generate a value and return it to the calling code.

Example:

    def getDockerImageName(service, version) {
    
        def imageName = "${service}:${version}"
    
        return imageName
    }
    
    def image = getDockerImageName("user-service", "v1.0")
    
    println("Docker image: ${image}")

<img width="766" height="277" alt="image" src="https://github.com/user-attachments/assets/fb518be1-730e-428a-b7be-1ac998f410b0" />

Difference between println and return:
--------------------------------------

* This is very important for writing reusable pipeline logic.

Example A – Using println

    def getImageName(service) {
    
        println("${service}:latest")
    }
    
    def image = getImageName("user-service")
    
    println("Result: ${image}")

Example B – Using return

    def getImageName(service) {
    
        return "${service}:latest"
    }
    
    def image = getImageName("user-service")
    
    println("Result: ${image}")

Real Jenkins CI/CD example:
--------------------------

* Let's create reusable methods for a simple CI/CD workflow.

      def checkoutCode(service) {
          println("Checking out ${service}")
      }
      
      def buildApplication(service) {
          println("Building ${service}")
      }
      
      def runTests(service) {
          println("Running tests for ${service}")
      }
      
      def deployApplication(service, environment) {
          println("Deploying ${service} to ${environment}")
      }
      
      def services = ["user-service", "payment-service"]
      
      services.each { service ->
      
          checkoutCode(service)
      
          buildApplication(service)
      
          runTests(service)
      
          deployApplication(service, "dev")
      }
      
