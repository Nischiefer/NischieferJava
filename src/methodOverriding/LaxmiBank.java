package methodOverriding;

public class LaxmiBank extends CentralBank{
	@Override
	void getBankName() {
		// TODO Auto-generated method stub
		System.out.println("Laxmi Bank");
	}
	@Override
	void getInterestRate() {
		// TODO Auto-generated method stub
		System.out.println("16%");
	}

}
