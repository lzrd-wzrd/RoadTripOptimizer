import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.tco.misc.Credentials;
import org.junit.jupiter.api.DisplayName;

public class TestCredentials {

    private String originalUseTunnel;
    private String originalOnDocker;

    @BeforeEach
    public void setUp() {
        originalUseTunnel = System.getenv("CS314_USE_DATABASE_TUNNEL");
        originalOnDocker = System.getenv("CS314_DOCKER");
    }

    @AfterEach
    public void tearDown() {

        if (originalUseTunnel != null) {
            System.setProperty("CS314_USE_DATABASE_TUNNEL", originalUseTunnel);
        } else {
            System.clearProperty("CS314_USE_DATABASE_TUNNEL");
        }

        if (originalOnDocker != null) {
            System.setProperty("CS314_DOCKER", originalOnDocker);
        } else {
            System.clearProperty("CS314_DOCKER");
        }
    }

    @Test
    @DisplayName("mallpass: test default")
    public void testUrlDefault() {
        System.clearProperty("CS314_USE_DATABASE_TUNNEL");
        System.clearProperty("CS314_DOCKER");

        String expectedUrl = "jdbc:mariadb://faure.cs.colostate.edu/cs314";
        assertEquals(expectedUrl, Credentials.url());
    }

    @Test
    @DisplayName("mckone52: testing when docker is enabled")
    public void testUrlWithDockerEnabled() {
        System.clearProperty("CS314_USE_DATABASE_TUNNEL");
        System.setProperty("CS314_DOCKER", "true");

        String expectedUrl = "jdbc:mariadb://faure.cs.colostate.edu/cs314";
        assertEquals(expectedUrl, Credentials.url(), "Docker URL should be used when CS314_DOCKER is set to true.");
    }
    @Test
    @DisplayName("kjoshi01 - Test URL defaults when no environment variables are set")
    public void testDefaultUrlBehavior() {
        System.clearProperty("CS314_USE_DATABASE_TUNNEL");
        System.clearProperty("CS314_DOCKER");
        String expectedUrl = "jdbc:mariadb://faure.cs.colostate.edu/cs314";
        assertEquals(expectedUrl, Credentials.url(), "Default URL should be used when no environment variables are set.");
}
@Test
@DisplayName("mckone52:Test URL when database tunnel is enabled")
public void testUrlWithTunnelEnabled() {
    System.setProperty("CS314_USE_DATABASE_TUNNEL", "true");
    System.clearProperty("CS314_DOCKER");

    String expectedUrl = "jdbc:mariadb://faure.cs.colostate.edu/cs314";
    assertEquals(expectedUrl, Credentials.url(), "Tunnel URL should be used when CS314_USE_DATABASE_TUNNEL is set to true.");
}

@Test
@DisplayName("nolschro-TestEmptyEnvironmentVariables")
public void testEmptyEnvironmentVariables() {
    System.clearProperty("CS314_USE_DATABASE_TUNNEL");
    System.clearProperty("CS314_DOCKER");

    String expectedUrl = "jdbc:mariadb://faure.cs.colostate.edu/cs314";
    assertEquals(expectedUrl, Credentials.url());
}

@Test
@DisplayName("nolschro-TestInvalidTunnelValue")
public void testInvalidTunnelValue() {
    System.setProperty("CS314_USE_DATABASE_TUNNEL", "invalid");
    System.clearProperty("CS314_DOCKER");

    String expectedUrl = "jdbc:mariadb://faure.cs.colostate.edu/cs314";
    String actualUrl = Credentials.url();

    if (!expectedUrl.equals(actualUrl)) {
        throw new RuntimeException("Expected URL: " + expectedUrl + ", but got: " + actualUrl);
    }
}



}
