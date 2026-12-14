package dev.vibe.queue.security.queries;

import dev.vibe.queue.accounts.Account;

import java.util.Optional;
import java.util.function.Function;

public interface AccountQuery {
    <T> Optional<T> findByEmail(String username, Function<Account, T> map);
}
