public class Person {

    public boolean checkUser(String username) {
        if (username == null || username.length() <= 8) {
            return false;
        }
        return username.matches("^[a-zA-Z0-9]+");
    }

    public boolean checkPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        return password.matches(".*[A-Za-z].*") &&
               password.matches(".*\\d.*") &&
               password.matches(".*[\\\\p{Punct}].*");
    }
}
