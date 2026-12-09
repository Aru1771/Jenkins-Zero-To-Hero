Practice playground: https://onecompiler.com/groovy?utm_source=chatgpt.com

Day 1:
======

What is Groovy?

* Groovy is a programming language that runs on the Java Virtual Machine (JVM). It is designed to work closely with Java, but its syntax is generally shorter and more flexible.

Let's write a basic Groovy program:

    println "Welcome to Groovy"
    println "Learning Jenkins Pipeline Coding"

println prints a message and moves to the next line.

<img width="550" height="216" alt="image" src="https://github.com/user-attachments/assets/8588acae-8d7a-43c6-b7d7-15a14232e3e1" />

Day-2:
======

Groovy Variables, Data Types and Strings

<img width="991" height="537" alt="image" src="https://github.com/user-attachments/assets/6b6e07bb-2f10-4667-98c9-fe0a8bc7b966" />

<img width="1010" height="747" alt="image" src="https://github.com/user-attachments/assets/9bde7b98-696d-4b6c-b41c-fcf1f234f947" />

<img width="857" height="445" alt="image" src="https://github.com/user-attachments/assets/30207f50-bc0c-4075-89ef-2dd6a168e66b" />

Remember this Jenkins distinction:

    - Groovy double-quoted strings can interpolate variables.
    - Groovy single-quoted strings don't interpolate variables.
    - Jenkins sh is a pipeline step that executes shell commands.

def appName = 'empower'

Single quotes: println 'Application name is ${appName}' 

Double quotes: println "Application name is ${appName}"

Double-quoted strings support interpolation and produce a GString when interpolation is used.

What is script {}?

* In Declarative Jenkins Pipeline, script {} allows us to write imperative Groovy code inside a stage.

* Remember the distinction:

        - def – declares a Groovy variable.
        - environment – defines environment variables for Jenkins pipeline execution.
        - env.APP_NAME – accesses a Jenkins environment variable from Groovy code.


Day-3:
======

Today we'll learn three important Groovy data structures:
1. List – Store multiple values.
2. Map – Store ddef services = ['user-service', 'payment-service', 'order-service']

services.each { service ->
    echo "Building ${service}"
}ata as key-value pairs.
3. Set – Store unique values without duplicates.

List:

Remember: Groovy Lists use zero-based indexing.

    def services = ['user-service', 'payment-service', 'order-service']

    println services[0]
    println services[1]
    println services[2]


def services = ['user-service', 'payment-service', 'order-service']

services.each { service ->
    echo "Building ${service}"
}

    each iterates through every List element.
    service represents the current element.
    separates the closure parameter from its body.
    echo is a Jenkins Pipeline step.

Important: each {} is a Groovy collection operation. echo is supplied by Jenkins Pipeline.

<img width="1002" height="743" alt="image" src="https://github.com/user-attachments/assets/8486d404-3c66-4002-8614-d47d8482dd39" />

<img width="982" height="851" alt="image" src="https://github.com/user-attachments/assets/69a46ec7-f91f-429c-b9cd-e4f91eb3444d" />

<img width="983" height="887" alt="image" src="https://github.com/user-attachments/assets/d9e707eb-406b-4efe-af4f-4b6a8c8a5edd" />

This is called a nested Map: a Map containing other Maps.

This pattern is especially useful when building reusable deployment functions in vars/deployApp.groovy.

<img width="996" height="767" alt="image" src="https://github.com/user-attachments/assets/30f0272f-241e-41f7-b9ed-bd176a8d61df" />

<img width="883" height="505" alt="image" src="https://github.com/user-attachments/assets/29c3e813-b644-48b4-9cdd-4587a6134133" />

5. Combining List and Map in a Jenkins pipeline
Now let's put everything together.

Imagine an enterprise CI pipeline that builds three microservices. Each service has its own version and Docker image name.

        pipeline {
            agent any
        
            stages {
                stage('Build Microservices') {
                    steps {
                        script {
                            def services = [
                                [name: 'user-service', version: '1.0'],
                                [name: 'payment-service', version: '2.0'],
                                [name: 'order-service', version: '1.5']
                            ]
        
                            services.each { service ->
        
                                def imageName =
                                    "${service.name}:${service.version}"
        
                                echo "Building ${service.name}"
                                echo "Docker Image: ${imageName}"
                            }
                        }
                    }
                }
            }
        }

<img width="971" height="650" alt="image" src="https://github.com/user-attachments/assets/87b22301-bf5e-4697-b29f-fc9587ce8719" />


Day-4:
======

if , elif and else Topic's
--------------------------

* if: The if condition executes a block of code only when the condition is true.

        def environment = "prod"
        
        if (environment == "prod") {
            println("Deploying to Production")
        }

* if and else: Use else when you want to execute alternative logic if the condition is false.

        def environment = "dev"
        
        if (environment == "prod") {
            println("Deploying to Production")
        } else {
            println("Deploying to Non-Production")
        }

* if, else if and else: Use this when you have multiple conditions.

        def environment = "stage"
        
        if (environment == "dev") {
            println("Deploying to Development")
        
        } else if (environment == "stage") {
            println("Deploying to Staging")
        
        } else if (environment == "prod") {
            println("Deploying to Production")
        
        } else {
            println("Invalid Environment")
        }

<img width="977" height="871" alt="image" src="https://github.com/user-attachments/assets/f66f5831-8aaf-410d-994b-31b8bcba670f" />

* switch condition: When you have several possible values for one variable, switch can make your code cleaner than multiple else if statements.

        def environment = "stage"
        
        switch (environment) {
        
            case "dev":
                println("Deploying to Development")
                break
        
            case "stage":
                println("Deploying to Staging")
                break
        
            case "prod":
                println("Deploying to Production")
                break
        
            default:
                println("Invalid Environment")
        }

Important: break stops execution from continuing into the next case. default runs when no case matches.

When should you use if vs switch?

    - Use if when checking multiple or combined conditions.
    - Use switch when comparing one variable against several possible values.

Let's apply these concepts inside a Declarative Jenkins Pipeline.

        pipeline {
            agent any
        
            parameters {
                string(name: 'BRANCH_NAME', defaultValue: 'main')
                choice(name: 'DEPLOY_ENV',
                       choices: ['dev', 'stage', 'prod'])
            }
        
            stages {
        
                stage('Build') {
                    steps {
                        echo "Building application"
                    }
                }
        
                stage('Deploy') {
                    steps {
                        script {
        
                            if (params.BRANCH_NAME == 'main' &&
                                params.DEPLOY_ENV == 'prod') {
        
                                echo "Deploying to Production"
        
                            } else if (params.DEPLOY_ENV == 'dev') {
        
                                echo "Deploying to Development"
        
                            } else if (params.DEPLOY_ENV == 'stage') {
        
                                echo "Deploying to Staging"
        
                            } else {
        
                                error("Deployment not allowed")
                            }
                        }
                    }
                }
            }
        }

<img width="956" height="317" alt="image" src="https://github.com/user-attachments/assets/f97f5ee0-bac6-42bd-a0c6-918a230408fb" />


Day-5:
=====

Groovy Loops (for, each, while)

# for loop

A for loop executes code repeatedly based on a collection or range.

Basic syntax:

    for (variable in collection) {
        // statements
    }

    def services = ["user-service", "payment-service", "order-service"]
    
    for (service in services) {
        println("Building ${service}")
    }

# each method

Groovy provides a convenient method called each to iterate over collections.

Example:

    def services = ["user-service", "payment-service", "order-service"]
    
    services.each { service ->
        println("Building ${service}")
    }

<img width="982" height="852" alt="image" src="https://github.com/user-attachments/assets/77da5517-474b-42f3-af6a-82785660cdaa" />


# while loop

A while loop executes repeatedly as long as its condition is true.

Example:

    def retryCount = 1
    
    while (retryCount <= 3) {
        println("Deployment attempt: ${retryCount}")
        retryCount++
    }


Output:

    Deployment attempt: 1
    Deployment attempt: 2
    Deployment attempt: 3

You should understand three important things:

    1. while (retryCount <= 3) checks the condition before every iteration.
    2. println() executes when the condition is true.
    3. retryCount++ increases the counter so the loop eventually stops.

