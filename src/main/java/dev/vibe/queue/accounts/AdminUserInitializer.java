package dev.vibe.queue.accounts;

import dev.vibe.queue.utils.props.AdminUserProps;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@RequiredArgsConstructor
class AdminUserInitializer implements CommandLineRunner {

    private final AccountRepo accountRepo;
    private final AdminUserProps props;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String @NonNull ... args) throws Exception {
        if (accountRepo.count() == 0L) {
           var account = new Account();
           account.setEmail(props.email());
           account.setName(props.name());
           account.setPassword(passwordEncoder.encode(props.password()));
           account.setRole(AccountRole.ADMIN);
           account.setPhone(props.phone());
           accountRepo.save(account);
        }
    }
}
