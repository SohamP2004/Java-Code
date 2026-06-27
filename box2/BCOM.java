package box2;

public class BCOM {
  public static void main(String[] args) {
	
	  int m = 15;
	  int n = 10;
	  int p = (m+=50);
	  int r = (m+n+(p-=15));
	  
	  System.out.println(m);
	  System.out.println(n);
	  System.out.println(p);
	  System.out.println(r);
}
}
