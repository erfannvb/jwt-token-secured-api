package nvb.dev.jwttokensecuredapi.entity;

public enum Role {
    USER, ADMIN;

    public static Role getByName(String name) {
        for (Role role : values()) {
            if (role.name().equalsIgnoreCase(name)) {
                return role;
            }
        }

        throw new IllegalArgumentException("Invalid role: " + name);
    }
}
