abstract class Bank
{
	abstract void getBalance();
	
}
class  BankA extends Bank
{

	@Override
	void getBalance() {
		System.out.println("$100");		
	}
	
}
class BankB extends Bank
{

	@Override
	void getBalance() {
		System.out.println("$150");
	}
	
}
class BankC	extends Bank
{

	@Override
	void getBalance() {
		System.out.println("$200");
	}
	
}
