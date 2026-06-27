package box2;

public class Shark {
  public static void main(String[] args) {
	
	  int v = 6;
	  int m = 8;
	  int p = v++ - --m + v++ - m--;
	  int q = p++ - v++ - m-- + p++;
	  
	  System.out.println(v);
	  System.out.println(m);
	  System.out.println(p);
	  System.out.println(q);
	  
}
}
