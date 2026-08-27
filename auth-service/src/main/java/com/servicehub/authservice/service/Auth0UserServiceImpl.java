package com.servicehub.authservice.service;

import com.servicehub.authservice.client.Auth0Client;
import com.servicehub.authservice.client.ProviderServiceClient;
import com.servicehub.authservice.dto.LoginRequest;
import com.servicehub.authservice.dto.LoginResponse;
import com.servicehub.authservice.dto.UserRegisterRequest;
import com.servicehub.authservice.dto.UserRegisterResponse;
import com.servicehub.authservice.entity.Role;
import com.servicehub.authservice.entity.User;
import com.servicehub.authservice.mapper.UserMapper;
import com.servicehub.authservice.repository.RoleRepository;
import com.servicehub.authservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class Auth0UserServiceImpl implements Auth0UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final Auth0Client auth0Client;
    private final ProviderServiceClient providerServiceClient;
    private final UserMapper mapper;

//    @Override
//    public UserRegisterResponse sync(Jwt jwt) {
//
//        String auth0Id = jwt.getSubject();
//
//        return userRepository.findByAuth0Id(auth0Id)
//                .orElseGet(() -> createUser(jwt));
//    }

    @Override
    public UserRegisterResponse registerUser(UserRegisterRequest request, String roleName) {

        Role role = roleRepository.findByName(roleName);

        if (role == null) {
            throw new RuntimeException("Role not found: " + roleName);
        }

        // 2. Auth0 Call via Client
        String auth0Id = auth0Client.createUserInAuth0(request);

        // 3. Local Database Save
        User user = new User();

        user.setAuth0Id(auth0Id);
        user.setEmail(request.email());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.getRoles().add(role);

        user = userRepository.save(user);

        if ("PROVIDER".equalsIgnoreCase(roleName))
            providerServiceClient.createProvider(request, auth0Id);

        return mapper.toResponse(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        return auth0Client.auth0Login(request);
    }

//    private UserRegisterResponse createUser(Jwt jwt) {
//
//        User user = new User();
//
//        user.setAuth0Id(jwt.getSubject());
//        user.setEmail(jwt.getClaimAsString("email"));
//        user.setActive(true);
//
//        user.setEmailVerified(Boolean.TRUE.equals(
//                        jwt.getClaim("email_verified")
//                )
//        );
//
//        user = userRepository.save(user);
//
//        return mapper.toresponse(user);
//    }
}
