def call(Map config) {

    def services = config.services 

    if (!services) {
        error "No services provided for deployment."

    }

    services.each { service ->

        def service_name = service.name?.toString()?.trim()
        def environment = service.environment?.toString()?.trim()

        if (environment != 'prod' && environment != 'stage' && environment != 'dev') {
            error "Invalid Environment for service ${service_name}"
        } 



        if (environment == 'prod') {
            echo "Build ${service_name}"
            echo "Production build completed" 
        }
        else {
            echo "Build ${service_name}"
            echo "Non-production build completed for ${environment}"
        }



    }

}