//19.SEPTEMBER.2025
//Josianne UWERA 223002615
//Yemima NIYONSHUTI 223016292
//Djamila NIYIGENA 223017067
//Erina  NIYONSABA 223007511
//Monique UWASE 223005990
package case4;

import java.util.Scanner;

public class Chooser {


	public static void main(String[] args) {
		

		class RShape {
		    double length, width;

		    double calArea() {
		        return length * width;
		    }
		}

		class CShape {
		    double radius;

		    double calArea() {
		        return 3.14 * radius * radius;
		    }
		}

		
		  
		        Scanner ss = new Scanner(System.in);

		        System.out.println("Choose a shape:");
		        System.out.println("1. Rectangle");
		        System.out.println("2. Circle");
		        int choice = ss.nextInt();

		        switch (choice) {
		            case 1:
		                RShape rect = new RShape();
		                System.out.print("Enter length: ");
		                rect.length = ss.nextDouble();
		                System.out.print("Enter width: ");
		                rect.width = ss.nextDouble();
		                System.out.println("Area of Rectangle = " + rect.calArea());
		                break;

		            case 2:
		                CShape circ = new CShape();
		                System.out.print("Enter radius: ");
		                circ.radius = ss.nextDouble();
		                System.out.println("Area of Circle = " + circ.calArea());
		                break;

		            default:
		                System.out.println("Invalid choice!");
		        }

		        ss.close();
		    }
		
		

	}


