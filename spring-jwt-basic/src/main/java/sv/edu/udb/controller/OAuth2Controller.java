package sv.edu.udb.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sv.edu.udb.entity.Role;
import sv.edu.udb.entity.User;
import sv.edu.udb.repository.RoleRepository;
import sv.edu.udb.repository.UserRepository;
import sv.edu.udb.security.JwtService;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class OAuth2Controller {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtService jwtService;

    @GetMapping("/oauth2-success")
    public String oauth2Success(@AuthenticationPrincipal OAuth2User oauth2User) {
        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");
        String login = oauth2User.getAttribute("login"); // GitHub username

        String username = (login != null ? login : (name != null ? name : email.split("@")[0]));

        Optional<User> existing = userRepository.findByEmail(email);
        User user;

        if (existing.isPresent()) {
            user = existing.get();
        } else {
            user = new User();
            user.setEmail(email);
            user.setUsername(username);
            user.setPassword(""); // Usuario OAuth2 no tiene contraseña local

            Role role = roleRepository.findByName("USER")
                    .orElseGet(() -> {
                        Role newRole = new Role();
                        newRole.setName("USER");
                        return roleRepository.save(newRole);
                    });

            user.setRole(role);
            user = userRepository.save(user);
        }

        String token = jwtService.generateToken(user.getUsername());

        // Redirecciona al frontend con el token
        return """
            <script>
                localStorage.setItem('token', '%s');
                window.location.href = '/';
            </script>
            """.formatted(token);
    }
}