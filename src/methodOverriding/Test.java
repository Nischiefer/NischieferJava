package methodOverriding;

public class Test {
	public static void main(String[] args) {
		
		
		//STATIC OR EARLY BINDING of object
		NabilBank pb = new NabilBank();
		pb.getInterestRate();
		pb.getBankName();
		
		
		//baccha haruko kaam parents le garna sakcha 
		//child ko object le 
		//upcasting
		CentralBank bank = new LaxmiBank();
		bank.getBankName();
		
	} 
	
	// dynamic or late binding of an object
	//runtime polymorphism
	
	
	//central le aafnai ni diyo aaru bank ko object aayo bhane 
	//tiniharuko ni yei method le dina milyo
	
	
	void printBankInfo(CentralBank b) {
		b.getBankName();
		b.getInterestRate();
	}
	void printBankInfo(NabilBank b) {
		b.getBankName();
		b.getInterestRate();
	}
	
	
	
	
}
