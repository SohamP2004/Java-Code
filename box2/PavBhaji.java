package box2;

public class PavBhaji {
  public static void main(String[] args) {
	
	  int a = 10;
	  int b = -5;
	  int c = (a+=50)+(b-=30);
	  int d = (a+b+(c*=2));
	  int e = (a+=b)+(b-=d)+ 500;
	  int f = (e%=2)+(d/=50)+(c*=10);
	  
	  System.out.println(a);
	  System.out.println(b);
	  System.out.println(c);
	  System.out.println(e);
	  System.out.println(f);
	  
}
}
