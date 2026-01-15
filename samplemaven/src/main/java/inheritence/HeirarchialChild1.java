package inheritence;

public class HeirarchialChild1 extends HeirarchialParent{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HeirarchialChild1 obj = new HeirarchialChild1();
		obj.display();
		obj.child1();
	}
	
	public void child1()
	{
		System.out.println("Child1");
	}
}
