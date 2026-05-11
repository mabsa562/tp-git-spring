package org.example.tpgitspring.controller;


import org.example.tpgitspring.entity.User;
import org.example.tpgitspring.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    // Ajouter un utilisateur
    @PostMapping
    public User createUser(@RequestBody User user) {
        return repository.save(user);
    }

    // Afficher tous les utilisateurs
    @GetMapping
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    // Rechercher un utilisateur par id
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
