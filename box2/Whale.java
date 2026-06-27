package box2;

public class Whale {
  public static void main(String[] args) {
	
	  int g = 5;
	  int h = -3;
	  int a = g++ - h-- + g++ - --h;
	  int b = ++g + a++ - h-- + ++a ;
	  int p = (g+h+a+b)+30;
	  p+=20;
	  p*=2;
	  
	  System.out.println(g+" "+h+" "+a+" "+b+" "+p);
	  
}
}
