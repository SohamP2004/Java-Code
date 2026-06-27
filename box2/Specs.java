package box2;

public class Specs {
  public static void main(String[] args) {
	
	  int m = 4;
	  int n = m++ + --m + m++ - m++;
	  
	  System.out.println("M Value is "+m);
	  System.out.println("N Value is "+n);
}
}
