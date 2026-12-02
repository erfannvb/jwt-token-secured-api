package nvb.dev.jwttokensecuredapi.dto;

public record TokenResponse(String accessToken, String tokenType, long expiresIn) {
}
