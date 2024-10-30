package com.tco.misc;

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
