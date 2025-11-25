public class Test2 {

	public static void main(String[] args) {

		Bank bk=new Bank() {
			
			@Override
			void getBalance() {
				System.out.println("I am Main Bank");
			}
		};
		
		BankA a = new BankA();
		a.getBalance();
		
		BankB b = new BankB();
		b.getBalance();
		
		BankC c = new BankC();
		c.getBalance();
	}

}
