package inheritanceEncapPractice;

public class Q1main {
	public static void main(String[] args) {
		Q1parent p = new Q1parent();
		Q1child c = new Q1child();
		
		p.print();
		c.Pprint();
		c.print();
	}

}
