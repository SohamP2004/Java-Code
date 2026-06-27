package box1;

public class Rose {
   public static void main(String[] args) {
	
	   int a = 70;
	   int b = 50;
	   int c = 30;
	   String s = "Sujata";
	   
	   System.out.println(a+b+c);  //150
	   System.out.println(a+b+c+s); //150Sujata
	   System.out.println(a+b+c+s+a+b+c); //150Sujata705030
	      
	   System.out.println("Num is "+a);
	   System.out.println(30+80+"Rajesh"+80+90+70); 
	                    //110Rajesh809070
	   
}
}
