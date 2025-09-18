//19.SEPTEMBER.2025
//Josianne UWERA 223002615
//Yemima NIYONSHUTI 223016292
//Djamila NIYIGENA 223017067
//Erina  NIYONSABA 223007511
//Monique UWASE 223005990
package case3;

import java.util.Scanner;

public class Shapes {

    double length, width;
    double calculateArea() {
        return length * width;
    }

	

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shapes[] rects = new Shapes[3];

        for (int i = 0; i < 3; i++) {
            rects[i] = new Shapes();
            System.out.println("\nRectangle " + (i + 1));
            System.out.print("Enter length: ");
            rects[i].length = sc.nextDouble();
            System.out.print("Enter width: ");
            rects[i].width = sc.nextDouble();

            System.out.println("Area of Rectangle " + (i + 1) + " = " + rects[i].calculateArea());
        }

        sc.close();
    }
}

