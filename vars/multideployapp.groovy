def call(Map config) {

    def services = config.services

    services.each { service ->

    echo "Building ${service}"

    echo "Build completed for ${service}"

    }


}
