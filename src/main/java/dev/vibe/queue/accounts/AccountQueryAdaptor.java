package dev.vibe.queue.accounts;

import dev.vibe.queue.security.queries.AccountQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
class AccountQueryAdaptor implements AccountQuery {

    private final AccountRepo accountRepo;

    @Override
    public <T> Optional<T> findByEmail(String username, Function<Account, T> map) {
        return accountRepo.findByEmail(username).map(map);
    }
}
