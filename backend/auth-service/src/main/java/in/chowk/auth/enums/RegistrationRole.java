package in.chowk.auth.enums;

public enum RegistrationRole {
    BUYER(Role.BUYER),
    SELLER(Role.SELLER);

    private final Role role;

    RegistrationRole(Role role) {
        this.role = role;
    }

    public Role toRole() {
        return role;
    }
}
