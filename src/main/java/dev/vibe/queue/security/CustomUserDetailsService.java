package dev.vibe.queue.security;

import dev.vibe.queue.accounts.Account;
import dev.vibe.queue.security.queries.AccountQuery;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class CustomUserDetailsService implements UserDetailsService {

    private final AccountQuery accountQuery;

    @Override
    @NonNull
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        return accountQuery.findByEmail(username, this::map).orElseThrow(() -> new UsernameNotFoundException("User not found."));
    }

    private CustomUserDetails map(Account account) {
        var user = User.withUsername(account.getEmail())
                .password(account.getPassword())
                .disabled(account.isDisabled() || account.isDeleted())
                .roles(account.getRole().name())
                .build();

        return new CustomUserDetails(account.getId(), user);
    }

}