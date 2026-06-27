package box1;

public class Coffee {
   public static void main(String[] args) {
	
	  int x = 20;
	  int y = 30;
	  int z = 100;
	  char ch = 'A';
	  String s = "Zhill";
	  
	  System.out.println('A');
	  System.out.println('A'+0);  //65
	  System.out.println('#'+100);
	  System.out.println('#');  //#
	  System.out.println('#'+'A'); //100
	  System.out.println(' '+0); //32 space ascii value
	  System.out.println(x+y+z+ch+s+ch+x+y+z);
	                    //215ZhillA2030100
	  System.out.println('R'); //R
	  System.out.println("Rajesh"+0);
}
}
