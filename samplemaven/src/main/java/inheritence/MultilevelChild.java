package inheritence;

public class MultilevelChild extends MultilevelParent{
	
	public void display2()
	{
		System.out.println("child");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MultilevelChild obj = new MultilevelChild();
		obj.display();
		obj.display2();
		obj.show();
	}

}
