def call(Map config) {

    for (service in config.services) {

        if (service.enabled == true) {

            echo "Building ${service.name}"

            echo "Build completed for ${service.name}"
        }
    }
}
