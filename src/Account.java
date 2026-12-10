public record Account(String name, String password) {
    public Account {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name can't be null!");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password can't be null!");
        }
    }
}
