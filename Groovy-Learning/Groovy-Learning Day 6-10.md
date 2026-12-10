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



Day 7 – Groovy Closures and Collection Methods:
-----------------------------------------------

This topic is important because we'll use these concepts when developing Jenkins Shared Libraries in Phase 2.

<img width="997" height="867" alt="image" src="https://github.com/user-attachments/assets/2339876f-19c0-4919-9d12-a8af21ba9608" />

<img width="1000" height="755" alt="image" src="https://github.com/user-attachments/assets/8938c9d1-1482-4cc6-81ef-96640d7dd5a9" />

2. Closure with parameters:

Suppose you want to build different microservices.

You can pass parameters into a closure.

      def buildApplication = { service ->
      
          println("Building ${service}")
      
      }
      
      buildApplication("user-service")
      buildApplication("payment-service")


Output:

      Building user-service
      Building payment-service



<img width="975" height="418" alt="image" src="https://github.com/user-attachments/assets/d1934195-2957-42a3-82ad-0b51820ce019" />

<img width="983" height="846" alt="image" src="https://github.com/user-attachments/assets/89f8445e-c365-498a-9b84-971f154fcd2a" />

<img width="982" height="688" alt="image" src="https://github.com/user-attachments/assets/40415112-435b-481b-9753-b8f7b1509daf" />

<img width="980" height="766" alt="image" src="https://github.com/user-attachments/assets/7e649e2b-7760-434d-bf5d-70a8685667d9" />

5. Understanding collect()
   
Now we move to a new and important collection method.

collect() transforms every element in a collection and returns a new List containing the transformed values.

Suppose you have three microservices and want to generate Docker image names.

      def services = [
          "user-service",
          "payment-service",
          "order-service"
      ]
      
      def images = services.collect { service ->
      
          "${service}:latest"
      
      }
      
      println(images)


Output:

      [user-service:latest, payment-service:latest, order-service:latest]


<img width="935" height="515" alt="image" src="https://github.com/user-attachments/assets/a014bfa0-5f6e-4f9f-9962-e985d53a55b6" />

<img width="990" height="843" alt="image" src="https://github.com/user-attachments/assets/6d9e2dc5-ded1-4d6c-ad68-cebc47d785c1" />

Here:

      - find() checks each element.
      - The closure returns true when the service matches.
      - It returns the first matching element.
      - If no element matches, it returns null.

Day-8:
------

* Exception Handling, Null Safety and Groovy Operators

1. Exception handling – try, catch, finally
   
* In a Jenkins pipeline, a command can fail during checkout, build, testing, or deployment.

* Groovy provides exception handling so we can respond to errors instead of letting our script stop unexpectedly.

Syntax:

      try {
          // Code that may fail
      } catch (Exception e) {
          // Handle the error
      } finally {
          // Always executes
      }


- try: Executes the code that may cause an error.
- catch: Executes when an exception occurs.
- finally: Executes whether an exception occurs or not.

Example – Jenkins build stage:

      try {
          println("Starting application build")
      
          // Simulating a build failure
          throw new Exception("Maven build failed")
      
      } catch (Exception e) {
          println("Build failed: ${e.message}")
      
      } finally {
          println("Build stage execution completed")
      }


Expected output:

Starting application build
Build failed: Maven build failed
Build stage execution completed

**throw** manually raises an exception. Here, we use it to simulate a failed build.


<img width="973" height="888" alt="image" src="https://github.com/user-attachments/assets/22e6d297-fd97-4c6e-bfe8-22ff5940778c" />

3. Null safety – avoiding NullPointerException

* A variable contains null when it has no value.

Example:

      def appVersion = null
      
      println(appVersion.length())


* This causes a NullPointerException because we are trying to call .length() on a null value.
* Safe navigation operator ?.
* Use ?. when a variable might be null.

      def appVersion = null
      println(appVersion?.length())

Output:
null

* The script doesn't throw a NullPointerException.

Jenkins example:

      def config = null
      def environment = config?.deployment?.environment
      println("Deployment environment: ${environment}")

* If config or deployment is null, safe navigation prevents an exception.

4. Elvis operator ?:

* The Elvis operator provides a default value when the left-hand value is null or false-like.

      def appVersion = null
      def version = appVersion ?: "1.0"
      println(version)
      
      Output:
      1.0

Jenkins example:

      def appVersion = params.APP_VERSION ?: "latest"
      echo "Building application version: ${appVersion}"
If params.APP_VERSION is empty or null, Jenkins uses latest.

<img width="560" height="631" alt="image" src="https://github.com/user-attachments/assets/e3914de7-2a39-4dd2-9058-366a3d2c627b" />

<img width="982" height="611" alt="image" src="https://github.com/user-attachments/assets/53c4d041-d294-481b-9e49-329de13473ba" />


Day 9 – Jenkins Shared Library Structure and vars/ Fundamentals:
----------------------------------------------------------------

Today's goal: Understand the Shared Library folder structure and create your first reusable Jenkins pipeline step inside the vars/ directory.

Estimated time: 30–45 minutes.

1. What is a Jenkins Shared Library?

* Imagine you have five microservices:

      - user-service
      - order-service
      - payment-service
      - inventory-service
      - notification-service
* Each microservice has a Jenkins pipeline.

Suppose all five pipelines need the same build logic:

      stage('Build') {
          steps {
              sh 'mvn clean package'
          }
      }


* If you write this code separately in five Jenkinsfiles, maintaining it becomes difficult.

* Instead, you can create one reusable function in a Jenkins Shared Library and call it from all five pipelines.

<img width="980" height="805" alt="image" src="https://github.com/user-attachments/assets/df21f07c-c07a-462c-a090-8b8ff59d4e81" />

2. Jenkins Shared Library folder structure

* A standard Jenkins Shared Library has this structure:

      my-shared-library/
      │
      ├── vars/
      │   ├── buildApplication.groovy
      │   ├── deployApplication.groovy
      │   └── runTests.groovy
      │
      ├── src/
      │   └── org/
      │       └── company/
      │           └── BuildUtils.groovy
      │
      ├── resources/
      │   └── config/
      │       └── application.yaml
      │
      └── README.md

<img width="572" height="420" alt="image" src="https://github.com/user-attachments/assets/0af5d001-aef2-41c4-8a75-d0a328801bc2" />

3. Understanding the vars/ directory

* The vars/ directory contains reusable pipeline steps that Jenkins exposes as global variables.

For example:
      
      vars/
          buildApplication.groovy
      

Inside buildApplication.groovy:

      def call() {
          echo "Building application"
          sh 'mvn clean package'
      }


Here:

      - buildApplication.groovy is the file name.
      - call() is the function Jenkins executes when you invoke the global step.
      - echo prints a Jenkins pipeline message.
      - sh executes a shell command.
Important: The file name becomes the step name. So buildApplication.groovy can be called as buildApplication().

4. How to call a vars/ file from Jenkinsfile

* Suppose your Shared Library is configured in Jenkins with the name:

my-shared-library

Your Jenkinsfile:

      @Library('my-shared-library') _
      
      pipeline {
          agent any
      
          stages {
              stage('Build') {
                  steps {
                      buildApplication()
                  }
              }
          }
      }


What happens?

      1. Jenkins loads the configured Shared Library using @Library.
      2. Jenkins finds buildApplication.groovy inside vars/.
      3. Jenkins invokes its call() method when it encounters buildApplication().
      4. The Maven build command executes on the pipeline agent.
Expected console output includes:
Building application


The Maven command then runs.

5. Real-world example – reusable build step

* Let's make the reusable step slightly more realistic.

File: vars/buildApplication.groovy

      def call() {
      
          echo "Starting application build"
      
          sh 'mvn clean package'
      
          echo "Application build completed"
      }


Jenkinsfile:

      @Library('my-shared-library') _
      
      pipeline {
          agent any
      
          stages {
      
              stage('Checkout') {
                  steps {
                      git branch: 'main',
                          url: 'https://github.com/example/app.git'
                  }
              }
      
              stage('Build') {
                  steps {
                      buildApplication()
                  }
              }
          }
      }
      

Notice that the Jenkinsfile does not contain the Maven build implementation. It simply calls the reusable step.

The Git URL above is an example placeholder; replace it with your repository URL when practising.



Day 10 – Understanding call() in Jenkins Shared Libraries:
----------------------------------------------------------

1. What is call()?

* In Jenkins Shared Libraries, call() is the entry-point method commonly used inside a vars/ file.

* Here, call() contains the actual build implementation.

* Jenkins exposes the vars/buildApplication.groovy file as a global pipeline step. Calling buildApplication() invokes its call() method.

<img width="958" height="450" alt="image" src="https://github.com/user-attachments/assets/ca44c0e5-fc5e-4176-9c32-94642368c956" />

3. What happens if we don't use call()?

Consider this file:

vars/buildApplication.groovy

      def build() {
          echo "Building application"
      }


Can you call it like this?

      buildApplication()


No. The file doesn't define a call() method.

You would instead need to invoke its named method:

      buildApplication.build()

For ordinary reusable pipeline steps, using call() is the common convention because it allows a clean invocation:

      buildApplication()

5. Important: call() can contain multiple pipeline steps

* A call() method is not limited to one command.

For example:

      def call() {
          echo "Starting application build"
      
          sh 'mvn clean'
          sh 'mvn compile'
          sh 'mvn package'
      
          echo "Application build completed"
      }


* When Jenkins calls buildApplication(), all these commands execute in sequence.

Also remember: Jenkins pipeline steps such as echo and sh are available in the Shared Library pipeline context. This is not an ordinary standalone Groovy script.
