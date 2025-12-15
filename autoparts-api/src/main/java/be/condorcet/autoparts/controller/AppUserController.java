package be.condorcet.autoparts.controller;

import be.condorcet.autoparts.model.AppUser;
import be.condorcet.autoparts.repository.AppUserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class AppUserController {

    private final AppUserRepository repository;

    public AppUserController(AppUserRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public AppUser create(@RequestBody AppUser user) {
        return repository.save(user);
    }
}