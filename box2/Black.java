package box2;

public class Black {
	public static void main(String[] args) {

		int a = 20;
		int b = a++;
		System.out.println("A vlaue is " + a);
		System.out.println("B vlaue is " + b);
		
		System.out.println("--------");
		
		int i =5;
		int j = ++i;
		System.out.println("I value is "+i);
		System.out.println("J value is "+j);
		
       System.out.println("--------");
		
		int m =15;
		int n = m--;
		System.out.println("M value is "+m);
		System.out.println("N value is "+n);
		
        System.out.println("--------");
		
		int x =10;
		int y = --x;
		System.out.println("X value is "+x);
		System.out.println("Y value is "+y);	
	}
}
