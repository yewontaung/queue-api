# QUEUE-API

SaaS queue management system, backend REST API.

### Tech stacks

- JDK 25
- Spring Boot 4
- Spring Data Jpa
- Lombok
- H2 Database

### Project Structure

```text
// package by feature
// dev.vibe.queue
accounts/
    |- AccountController.java
    |- AccountService.java
    |- Account.java
    |- AccountRepo.java
    |- AccountSearch.java
    |- AccountItem.java
    |- AccountForm.java
    |- queries/
```

### How to code

- every class in a package is package private.
- queries is for defining ports to access and communicate with other modules

```java
import dev.vibe.queue.utils.model.BaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("accounts")
class AccountController {

    private final AccountService accountService;

    @GetMapping
    List<AccountItem> index(AccountSearch search) {
        return accountService.search(search);
    }
}

@Service
@RequiredArgsConstructor
class AccountService {
    private final AccountRepo accountRepo;

    List<AccountItem> search(AccountSearch search) {
        // do logics
        return List.of();
    }
}

```

### Repositories

Every repository extends BaseRepository<T, ID>
```java
interface AccountRepo extends BaseRepository<Account, Integer> {}
```