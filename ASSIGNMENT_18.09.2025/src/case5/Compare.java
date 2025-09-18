//19.SEPTEMBER.2025
//Josianne UWERA 223002615
//Yemima NIYONSHUTI 223016292
//Djamila NIYIGENA 223017067
//Erina  NIYONSABA 223007511
//Monique UWASE 223005990
package case5;

import java.util.Scanner;

public class Compare {

	
	    double length, width;

	    double calculateArea() {
	        return length * width;
	    }
	}

	class CircleCompare {
	    double radius;

	    double calculateArea() {
	        return 3.14 * radius * radius;
	    }


	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Rectangle input
	        Compare rect = new Compare();
	        System.out.print("Enter length of rectangle: ");
	        rect.length = sc.nextDouble();
	        System.out.print("Enter width of rectangle: ");
	        rect.width = sc.nextDouble();

	        // Circle input
	        CircleCompare circ = new CircleCompare();
	        System.out.print("Enter radius of circle: ");
	        circ.radius = sc.nextDouble();

	        // Areas
	        double rectArea = rect.calculateArea();
	        double circArea = circ.calculateArea();

	        System.out.println("Rectangle Area = " + rectArea);
	        System.out.println("Circle Area = " + circArea);

	        // Comparison
	        if (rectArea > circArea) {
	            System.out.println("Rectangle has the larger area.");
	        } else if (circArea > rectArea) {
	            System.out.println("Circle has the larger area.");
	        } else {
	            System.out.println("Both shapes have equal area.");
	        }

	        sc.close();
	    }
	}


