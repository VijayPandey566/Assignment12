package ExecptionHandling;

public class LoginAttemptExceededException extends Exception {

    /**
	 * 
	 */
	private static final long serialVersionUID = 3843643391548350141L;

	public LoginAttemptExceededException(String msg) {
        super(msg);
    }
}
