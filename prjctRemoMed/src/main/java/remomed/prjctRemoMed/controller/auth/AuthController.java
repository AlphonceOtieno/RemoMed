package remomed.prjctRemomed.controller.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import remomed.prjctRemomed.dto.RegistrationRequest;
import remomed.prjctRemomed.model.User;
import remomed.prjctRemomed.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegistrationRequest registrationRequest) {
        try {
            User registeredUser = userService.registerNewUser(registrationRequest);
            return ResponseEntity.ok("User registered successfully with ID: " + registeredUser.getUserId());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}