package ExecptionHandling;

public class LoginSystem {

    static int attempts = 0;

    static void login(String password)
            throws LoginAttemptExceededException {

        if (!password.equals("admin")) {
            attempts++;

            if (attempts > 3) {
                throw new LoginAttemptExceededException(
                    "Account locked! Too many invalid login attempts."
                );
            }
            System.out.println("Invalid password. Attempt: " + attempts);
        } else {
            System.out.println("Login successful!");
        }
    }

    public static void main(String[] args) {
        try {
            login("123");
            login("abc");
            login("xyz");
            login("test");
        } catch (LoginAttemptExceededException e) {
            System.out.println(e.getMessage());
        }
    }
}
