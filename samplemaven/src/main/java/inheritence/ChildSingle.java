package inheritence;

public class ChildSingle extends SimpleParent {
	public static void main(String args[])
	{
		ChildSingle obj = new ChildSingle();
		obj.print();
		obj.display();
		
	}
	
	public void print()
	{
		System.out.println("child");
	}

}
