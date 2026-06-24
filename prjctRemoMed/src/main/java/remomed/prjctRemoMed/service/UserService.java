package remomed.prjctRemomed.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import remomed.prjctRemomed.dto.RegistrationRequest;
import remomed.prjctRemomed.model.Role;
import remomed.prjctRemomed.model.User;
import remomed.prjctRemomed.repository.RoleRepository;
import remomed.prjctRemomed.repository.UserRepository;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    // Constructor Injection
    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public User registerNewUser(RegistrationRequest request) {
        // 1. Validation Rule: Prevent email duplicates
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Error: Email is already registered!");
        }

        // 2. Instantiate a clean User domain entity
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhoneNumber(request.getPhoneNumber());

        // Note: For now, we store the raw password string.
        // We will wire BCrypt encryption here once we set up Spring Security config later!
        user.setPassword(request.getPassword());
        user.setIsActive(true);

        // 3. Map role strings from request into database Role items
        Set<Role> assignedRoles = new HashSet<>();
        if (request.getRoles() == null || request.getRoles().isEmpty()) {
            // Default role is PATIENT if nothing is specified
            Role defaultRole = roleRepository.findByRoleName("ROLE_PATIENT")
                    .orElseThrow(() -> new RuntimeException("Error: Default Role 'ROLE_PATIENT' not initialized in database."));
            assignedRoles.add(defaultRole);
        } else {
            request.getRoles().forEach(roleStr -> {
                Role foundRole = roleRepository.findByRoleName(roleStr)
                        .orElseThrow(() -> new RuntimeException("Error: Role '" + roleStr + "' does not exist."));
                assignedRoles.add(foundRole);
            });
        }
        user.setRoles(assignedRoles);

        // 4. Save to MySQL and return the entity
        return userRepository.save(user);
    }
}