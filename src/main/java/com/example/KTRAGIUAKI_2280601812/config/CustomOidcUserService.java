package com.example.KTRAGIUAKI_2280601812.config;

import com.example.KTRAGIUAKI_2280601812.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomOidcUserService extends OidcUserService {
    private final StudentService studentService;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) {
        OidcUser oidcUser = super.loadUser(userRequest);

        try {
            String oauth2Id = oidcUser.getSubject();
            String email = oidcUser.getEmail();
            String name = oidcUser.getFullName();
            String provider = userRequest.getClientRegistration().getRegistrationId();

            studentService.createOrUpdateOAuth2Student(oauth2Id, email, name, provider);
        } catch (Exception e) {
            throw new RuntimeException("OAuth2 user loading failed: " + e.getMessage());
        }

        return new DefaultOidcUser(
                oidcUser.getAuthorities(),
                oidcUser.getIdToken(),
                oidcUser.getUserInfo()
        );
    }
}
