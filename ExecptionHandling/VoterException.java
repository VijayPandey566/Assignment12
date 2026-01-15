package ExecptionHandling;

public class VoterException {
	public static void main(String[] args) {
		int age = 18;
		
		try {
			
			if(age < 18) {
				throw new VoterExp("Not Eligible");
			}
			System.out.println("Voter is Eligible");
		}
		catch(VoterExp ob) {
			ob.printStackTrace();
		}
	}

}
class VoterExp extends RuntimeException{
	public VoterExp(String msg) {
		super(msg);
	}
}