package com.example.PruebaSubocol.infrastructure.security;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.jwk.source.RemoteJWKSet;
import com.nimbusds.jose.proc.JWSKeySelector;
import com.nimbusds.jose.proc.JWSVerificationKeySelector;
import com.nimbusds.jose.proc.SecurityContext;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.proc.ConfigurableJWTProcessor;
import com.nimbusds.jwt.proc.DefaultJWTProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URL;

@Slf4j
@Component
public class CognitoJwtValidator {
    @Value("${aws.cognito.userPoolId}")
    private String userPoolId;

    @Value("${aws.cognito.region}")
    private String region;

    public JWTClaimsSet validateToken(String token) {
        try {
            String jwkUrl = String.format(
                    "https://cognito-idp.%s.amazonaws.com/%s/.well-known/jwks.json",
                    region, userPoolId
            );

            ConfigurableJWTProcessor<SecurityContext> jwtProcessor = new DefaultJWTProcessor<>();
            JWKSource<SecurityContext> keySource = new RemoteJWKSet<>(new URL(jwkUrl));
            JWSAlgorithm expectedJWSAlg = JWSAlgorithm.RS256;
            JWSKeySelector<SecurityContext> keySelector = new JWSVerificationKeySelector<>(expectedJWSAlg, keySource);
            jwtProcessor.setJWSKeySelector(keySelector);

            JWTClaimsSet claimsSet = jwtProcessor.process(token, null);

            validateTokenUse(claimsSet);

            log.debug("Token validated successfully for user: {}", claimsSet.getSubject());
            return claimsSet;

        } catch (Exception e) {
            log.error("JWT validation failed", e);
            throw new InvalidTokenException("Invalid JWT token", e);
        }
    }

    private void validateTokenUse(JWTClaimsSet claimsSet) {
        try {
            String tokenUse = claimsSet.getStringClaim("token_use");
            if (!"access".equals(tokenUse) && !"id".equals(tokenUse)) {
                throw new InvalidTokenException("Invalid token_use claim: " + tokenUse);
            }
        } catch (Exception e) {
            throw new InvalidTokenException("Missing or invalid token_use claim", e);
        }
    }

    public String extractUserId(JWTClaimsSet claimsSet) {
        return claimsSet.getSubject();
    }

    public static class InvalidTokenException extends RuntimeException {
        public InvalidTokenException(String message) {
            super(message);
        }

        public InvalidTokenException(String message, Throwable cause) {
            super(message, cause);
        }
    }

}
