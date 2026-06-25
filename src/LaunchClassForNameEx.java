
public class LaunchClassForNameEx {

	public static void main(String[] args) throws ClassNotFoundException {
		//Demo d=new Demo();//This works for both blocks
		Class.forName("Demo");//Only used to execute the static block
	}

}

class Demo
{
	static//gets executed whilst class loading
	{
		System.out.println("Static block");
	}
	
	
	{//executed when we instantiate the class; using object
		System.out.println("Instance block => Non-static");
	}
}