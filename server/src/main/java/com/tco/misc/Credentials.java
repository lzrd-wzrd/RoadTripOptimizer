package com.tco.misc;

/**
 * The `Credentials` class provides constants and methods to configure database connection credentials
 * and determine the appropriate database URL based on the environment in which the application is running.
 * 
 * This class is designed to work with a MariaDB database and handles different deployment environments,
 * such as a local tunnel, Docker container, or the default server on `faure.cs.colostate.edu`.
 */

public class Credentials {
    public static final String USER = "cs314-db";
    public static final String PASSWORD = "eiK5liet1uej";

    public static String url() {
        String useTunnel = System.getenv("CS314_USE_DATABASE_TUNNEL");
        String onDocker = System.getenv("CS314_DOCKER");

        if ("true".equals(useTunnel)) {
            return "jdbc:mariadb://127.0.0.1:56247/cs314";
        } else if ("true".equals(onDocker)) {
            return "jdbc:mariadb://127.0.0.1:3306/cs314";
        } else {
            return "jdbc:mariadb://faure.cs.colostate.edu/cs314";
        }
    }
}
