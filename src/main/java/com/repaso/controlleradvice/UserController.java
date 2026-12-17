package com.repaso.controlleradvice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

/** Sin try/catch: el controlador lanza excepciones y el advice las traduce. */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public User get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@Valid @RequestBody User user) {
        return service.create(user);
    }

    // Provoca un error no previsto para ver el handler genérico (500)
    @GetMapping("/boom")
    public String boom() {
        throw new IllegalStateException("fallo interno con detalles que no deben llegar al cliente");
    }
}
