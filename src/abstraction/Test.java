package abstraction;

public class Test {
	public static void main(String[] args) {
		CentralBank bn = new AsianBank();
		bn.getBankName();
		bn.getInterestRate();
		bn.moneyExRate();
		
	}

}
