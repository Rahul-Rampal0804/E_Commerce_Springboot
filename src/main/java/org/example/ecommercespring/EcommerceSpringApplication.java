package org.example.ecommercespring;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommerceSpringApplication {

    public static void main(String[] args) {
        // Load .env if present, but don't fail if missing
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

        // Do not override existing env vars or system properties
        dotenv.entries().forEach(entry -> {
            String key = entry.getKey();
            String existingSysProp = System.getProperty(key);
            String existingEnv = System.getenv(key);
            if (existingSysProp == null && existingEnv == null) {
                System.setProperty(key, entry.getValue());
            }
        });

        SpringApplication.run(EcommerceSpringApplication.class, args);
    }

}
