package Vending;
import java.util.Scanner;
public class vending {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
  int trayNo ; 
    int total = 0;
   do{
  System.out.println("0. Exit"); 
  System.out.println("1. Tray1 | Beverages");  
  System.out.println("2. Tray2 | Snacks");  
  System.out.println("3. Tray3 | Chocolates\n");  

  System.out.println("Select your tray by using 0/1/2/3");
  trayNo = sc.nextInt(); 
  switch (trayNo) {
    case 1:{
        char stay;
        do{
            
        System.out.println("A . Coco Cola \tPrice $30");
        System.out.println("B . Sprite    \t Price $60");
        System.out.println("C . Maaza     \t Price $50\n");

        System.out.println("Item to purchase (A/B/C)");
        char prod = sc.next().charAt(0);
        if(prod == 'A')
            total+= 50;
        else if(prod == 'B')
            total += 60;
        else if(prod == 'C')
            total += 50;
        System.out.println("Stsy on Same Tray(y/n) :  ");
    stay = sc.next().charAt(0);
       }while(stay != 'n');
        break;
    } 
    case 2:
        {
        char stay;
        do{
            
        System.out.println("A . Lays      \tPrice $50");
        System.out.println("B . Balaji    \t Price $60");
        System.out.println("C . Haldiram  \t Price $50\n");

        System.out.println("Item to purchase (A/B/C)");
        char prod = sc.next().charAt(0);
        if(prod == 'A')
            total+= 30;
        else if(prod == 'B')
            total += 60;
        else if(prod == 'C')
            total += 50;
        System.out.println("Stsy on Same Tray(y/n) :  ");
    stay = sc.next().charAt(0);
       }while(stay != 'n');
        break;
    } 
    case 3:
        {
            char stay;
        do{
        
        System.out.println("A . Dairy Milk \t Price $20");
        System.out.println("B . kitkat     \t Price $10");
        System.out.println("C . kissMe     \t Price $5\n");

        System.out.println("Item to purchase (A/B/C)");
        char prod = sc.next().charAt(0);
        if(prod == 'A')
            total+= 20;
        else if(prod == 'B')
            total += 10;
        else if(prod == 'C')
            total += 5;
        System.out.println("Stsy on Same Tray(y/n) :  ");
    stay = sc.next().charAt(0);
       }while(stay != 'n');
        break;
    }
    case 0:
        break;

    default:
        break;
  }
}while(trayNo != 0);
System.out.println("Total Amount = $"+total);
}  

}