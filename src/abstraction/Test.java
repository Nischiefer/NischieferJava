package abstraction;

public class Test {
	public static void main(String[] args) {
		CentralBank bn = new AsianBank();
		bn.getBankName();
		bn.getInterestRate();
		bn.moneyExRate();
		
		
		
		UserService us = new UserServiceImpl();
		
		us.addUser();
		us.deleteUser();
		
//		
//		CommonService cs = new UserServiceImpl();
//		cs.print();
//		
		
		us.print();
		UserService.email();
		
	}

}
