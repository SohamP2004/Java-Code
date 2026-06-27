package box3;

public class Blinkit {
  public static void main(String[] args) {
	
	  char gen = 65;
	  
	  if(gen == 'M' || gen =='m' || gen ==65)
	  {
		  System.out.println("Mard..");
	  }
	  else if(gen == 'F' || gen=='f'  )
	  {
		  System.out.println("Stree..");
	  }
	  else if(gen == 'O' || gen =='o')
	  {
		  System.out.println("Orry Wale Log..");
	  }
	  else
	  {
		 System.out.println("Invalid Gender");  
	  }
	  
}
}
