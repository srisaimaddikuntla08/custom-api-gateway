package com.gatekeeper.api_management_service.service;


import com.gatekeeper.api_management_service.dto.requestDto.LoginRequest;
import com.gatekeeper.api_management_service.dto.responseDto.LoginResponse;
import com.gatekeeper.api_management_service.entity.ManagementUser;
import com.gatekeeper.api_management_service.entity.OrganizationStatus;
import com.gatekeeper.api_management_service.exception.ApiException;
import com.gatekeeper.api_management_service.repository.ManagementUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AuthService {

    private final ManagementUserRepository managementUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;
    private final long expirationSeconds;




    public AuthService(ManagementUserRepository managementUserRepository,
                       PasswordEncoder passwordEncoder,
                       JwtEncoder jwtEncoder,
                       @Value("${security.jwt.expiration-seconds}") long expirationSeconds){
        this.managementUserRepository = managementUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
        this.expirationSeconds = expirationSeconds;
    }





    @Transactional()
    public LoginResponse login(LoginRequest loginRequest){

        ManagementUser user = managementUserRepository.findByusername(loginRequest.getUsername())
                .orElseThrow(() -> new ApiException(HttpStatus.FORBIDDEN, "user not found"));

        if(!user.isEnabled() || !passwordEncoder.matches(loginRequest.getPassword(),user.getPasswordHash())){
            throw invalidCredentials();
        }


        if(user.getOrganization() != null && user.getOrganization().getStatus() != OrganizationStatus.ACTIVE ){
            throw new ApiException(HttpStatus.FORBIDDEN,"Organisation is not active");
        }

        Instant issuedAt = Instant.now();
        String role = user.getRole().getName();
        Long organizationId = user.getOrganization() == null ? null : user.getOrganization().getId();


        JwtClaimsSet.Builder claims =  JwtClaimsSet.builder()
                .issuer("gateKeeper-api-maagement")
                .issuedAt(issuedAt)
                .expiresAt(issuedAt.plusSeconds(expirationSeconds))
                .subject(user.getUsername())
                .claim("role",role);


        if(organizationId != null){
            claims.claim("organizationId",organizationId);
        }


        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims.build())).getTokenValue();

        return new LoginResponse(token, "Bearer", expirationSeconds, role, organizationId);
    }


    public RuntimeException invalidCredentials(){
        return new ApiException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
    }

}
