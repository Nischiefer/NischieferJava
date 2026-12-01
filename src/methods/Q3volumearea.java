package methods;

import java.util.Scanner;

/*
*  Q> Find area and volume as :
*    a> getArea :
*       ->  pass l and b as parameters
*       ->  calculate area
*       ->  return area
*       ->  call this method in main
*       
*   b> volume :
*      -> pass area and h as parameter
*      -> calculate volume
*      -> print area
*      -> print volume
*      -> call this method in main    
*/    
public class Q3volumearea {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        getVolume();
        sc.close();
    }

    static int getArea() {
        System.out.print("Enter the Length: ");
        int l = sc.nextInt();

        System.out.print("Enter the Breadth: ");
        int b = sc.nextInt();

        return l * b;
    }

    static void getVolume() {
        int area = getArea();

        System.out.print("Enter the Height: ");
        int h = sc.nextInt();

        int volume = area * h;

        System.out.println("The Total Area is: " + area);
        System.out.println("The Total Volume is: " + volume);
    }
}
