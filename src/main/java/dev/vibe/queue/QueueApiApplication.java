package dev.vibe.queue;

import dev.vibe.queue.utils.props.AdminUserProps;
import dev.vibe.queue.utils.props.JwtProps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource({
		"classpath:admin.properties",
		"classpath:jwt.properties"
})
@EnableConfigurationProperties({AdminUserProps.class, JwtProps.class})
public class QueueApiApplication {

	static void main(String[] args) {
		SpringApplication.run(QueueApiApplication.class, args);
	}

}
