
package alipoyo.prelim;

import java.util.Scanner;

 class AlipoyoPrelim {

    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
                
      
        float total, item, quantity;
        
        System.out.print("Enter price of item:");
        item = input.nextFloat();
        
        System.out.print("Enter quantity:");
        quantity = input.nextInt();
        
        total = item * quantity;
        
        System.out.println("Total Amount:" + total);
    }
    
}
