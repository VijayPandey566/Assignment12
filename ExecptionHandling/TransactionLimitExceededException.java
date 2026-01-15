package ExecptionHandling;

public class TransactionLimitExceededException extends Exception {

    /**
	 * 
	 */
	private static final long serialVersionUID = 3725140753155986182L;

	public TransactionLimitExceededException(String msg) {
        super(msg);
    }
}
