package box2;

public class PaniPuri {
  public static void main(String[] args) {
	
	  int m = -5;
	  int n = (m-=10);
	  int p =(n+=m);
	  int q = (p*=2)+(m+=30);
	  int r = (m+n+p+q);
	  
	  System.out.println(m);
	  System.out.println(n);
	  System.out.println(p);
	  System.out.println(q);
	  System.out.println(r);
}
}
