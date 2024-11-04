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
}
