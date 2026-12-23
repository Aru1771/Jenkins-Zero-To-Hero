def call(Map config) {
    
    def app_Name= config.app_name ?. 'Lims'
    def environment = config.environment

    if (!app_name) {
        echo "App_Name will not be blank"
    }

    if (environment != 'prod' && environment != 'stage' && environment != 'dev') {
        echo "Invalid Environment"
    }

    if (environment == 'prod') {
        echo "Deployed ${app_Name} in Production"
    } else if (environment == 'stage') {
        echo "Deployed ${app_Name} in stage"
    } else if (environment == 'dev') {
        echo "Deployed ${app_Name} in dev"
    } else {
        echo "Invalid environment"
    } 


}
