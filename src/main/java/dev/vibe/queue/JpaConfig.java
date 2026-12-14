package dev.vibe.queue;

import dev.vibe.queue.utils.model.BaseRepositoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.Optional;
import java.util.UUID;

@Configuration
@EnableJpaAuditing
@EnableJpaRepositories(repositoryBaseClass = BaseRepositoryImpl.class)
class JpaConfig {

    @Bean
    AuditorAware<UUID> auditorAware() {
        return () -> Optional.of(UUID.randomUUID());
    }
}
