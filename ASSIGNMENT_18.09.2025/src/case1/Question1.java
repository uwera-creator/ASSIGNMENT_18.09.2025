//19.SEPTEMBER.2025
//Josianne UWERA 223002615
//Yemima NIYONSHUTI 223016292
//Djamila NIYIGENA 223017067
//Erina  NIYONSABA 223007511
//Monique UWASE 223005990
package case1;

import java.util.Scanner;

public class Question1 {

    // Instance variables
    private double length;
    private double width;

    // Getters and Setters
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    // Method to calculate area
    public double calArea() {
        return this.length * this.width;
    }

    // MAIN FUNCTION
    public static void main(String[] args) {
        Scanner q1 = new Scanner(System.in);

        // Create object of Question1 class (not Rectangle!)
        Question1 nn = new Question1();

        // Input values
        System.out.print("Enter the length: ");
        nn.setLength(q1.nextDouble());

        System.out.print("Enter the width: ");
        nn.setWidth(q1.nextDouble());

        // CALCULATION
        double area = nn.calArea();
        System.out.println("The area of rectangle is: " + area);

        // Check if square
        if (nn.getLength() == nn.getWidth()) {
            System.out.println("This is a square.");
        } else {
            System.out.println("This is a rectangle.");
        }

        q1.close();
    }
}