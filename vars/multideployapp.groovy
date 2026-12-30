
def call(Map config) {

    // Read configuration
    def services = config.services
    def environment = config.environment

    // Validate services
    if (!services) {
        error("Service list is required")
    }

    // Validate environment

    for (service in config.services) {
        if (environment != 'prod' &&
        environment != 'stage' &&
        environment != 'dev') {

        error("Environment is not valid: ${environment}")
    }


   
    // Build each service
    services.each { service ->

        echo "Building ${service.name}"

        // Environment-based condition
        if (environment == 'prod') {

            echo "Production build completed for ${service.name}"

        } else {

            echo "Non-production build completed for ${service.name}"
        }
    }
}
