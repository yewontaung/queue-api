package dev.vibe.queue.accounts;

import dev.vibe.queue.utils.model.BaseRepository;

import java.util.Optional;
import java.util.UUID;

interface AccountRepo extends BaseRepository<Account, UUID> {
    Optional<Account> findByEmail(String email);
}
