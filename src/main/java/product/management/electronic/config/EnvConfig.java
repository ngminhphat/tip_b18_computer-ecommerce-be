package product.management.electronic.config;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

import java.util.Objects;

@Configuration
public class EnvConfig {
    static {
        // This static block runs when the class is loaded, before Spring context starts
        try {
            Dotenv dotenv = Dotenv.load();

            // Set system properties from .env file
            System.setProperty("DB_URL", dotenv.get("DB_URL"));
            System.setProperty("DB_USER", dotenv.get("DB_USER"));
            System.setProperty("DB_PASSWORD", dotenv.get("DB_PASSWORD"));
            System.setProperty("APP_NAME", dotenv.get("APP_NAME"));

            // Print loaded values for debugging (remove in production)
            System.out.println("Environment variables loaded: DB_URL=" + System.getProperty("DB_URL"));
        } catch (Exception e) {
            System.err.println("Failed to load environment variables: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Keep the @PostConstruct method as a backup
    @PostConstruct
    public void loadEnv() {
        // This is a backup in case the static block fails
        if (System.getProperty("DB_URL") == null) {
            try {
                Dotenv dotenv = Dotenv.load();
                System.setProperty("DB_URL", dotenv.get("DB_URL"));
                System.setProperty("DB_USER", dotenv.get("DB_USER"));
                System.setProperty("DB_PASSWORD", dotenv.get("DB_PASSWORD"));
            } catch (Exception e) {
                System.err.println("Failed to load environment variables in PostConstruct: " + e.getMessage());
            }
        }
    }
}
