package ge.tsu.app.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app.custom")
@Data
public class AppConfig {
    private String title;
    private String footer;
    private String environment;
}
