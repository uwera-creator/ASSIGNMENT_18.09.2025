//19.SEPTEMBER.2025
//Josianne UWERA 223002615
//Yemima NIYONSHUTI 223016292
//Djamila NIYIGENA 223017067
//Erina  NIYONSABA 223007511
//Monique UWASE 223005990
package case2;

import java.util.Scanner;

public class Circle {

   double radius;
   double calarea(){
	   return 3.14*radius*radius;
	   
   }
   double calcircumfrence(){
	   return 2*3.14*radius;
   }
	
//MAIN FUNCTION
	
	public static void main(String[] args) {
		Scanner rr=new Scanner(System.in);
		 Circle q2=new Circle();
    
		 System.out.println("Enter the radius of the circle :");
		 q2.radius=rr.nextDouble();
		 
		 System.out.println("Choose an option");
		 System.out.println("1.Calculate Area");
		 System.out.println("2.Calculate Circumfrence");
		 
		 int choice=rr.nextInt();
		 
		 //SWITCH CASE
		 switch(choice){
		 case 1:
			 System.out.println("Area =" +q2.calarea());
			 break;
		 }
		 switch(choice){
		 case 1:
			 System.out.println("Circumfrence =" +q2.calcircumfrence());
			 break;
		 
		 default:
			 System.out.println("Invalid choice");
		 }
		 rr.close();
	}

}
