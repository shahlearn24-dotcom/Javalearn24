package Abstract;

public class Child extends Parent{
	
	public void subscribtion () {
		System.out.println("child subscribtion");
	}
	
	public void convertnrate () {
		System.out.println(" child convertnrate");
	}

	@Override
	public void Onlinestore() {
		System.out.println("Onlinestore--child ");
	}

	@Override
	public void payGateway() {
		System.out.println("payGateway-- child ");
	}

	@Override
	public void checkout() {
		System.out.println("checkout -- child ");
	}

	@Override
	public void shoppingcart() {
		System.out.println("shoppingcart -- child ");
	}

}
