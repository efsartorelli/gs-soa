package br.edu.unifg.monitoring.controller;

import br.edu.unifg.monitoring.domain.User;
import br.edu.unifg.monitoring.dto.AuthRequest;
import br.edu.unifg.monitoring.dto.AuthResponse;
import br.edu.unifg.monitoring.security.JwtUtils;
import br.edu.unifg.monitoring.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        Optional<User> u = userService.findByUsername(req.getUsername());
        if (u.isEmpty()) return ResponseEntity.status(401).body("Invalid credentials");
        User user = u.get();
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        var roles = user.getRoles().stream().map(Enum::name).collect(Collectors.toSet());
        String token = jwtUtils.generateToken(user.getUsername(), roles);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    // simple register endpoint for testing (not production-ready)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        User created = userService.createUser(req.getUsername(), req.getPassword(), java.util.Set.of(br.edu.unifg.monitoring.domain.Role.ROLE_USER));
        return ResponseEntity.ok(created.getUsername());
    }
}
