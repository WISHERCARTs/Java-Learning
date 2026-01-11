

import java.time.LocalTime;

//Name: Wish Nakthong
//ID: 6787074
//Section: 2

/**
 * 
 * FOR TESTING ONLY, DO NOT MODIFY
 * 
 * ****** EXPECTED OUTPUT ******
 * 
 * Product is created ...
 * Product Information
 * Name: Candy, price: 25.0
 * == Update product info ==
 * Name: Big Candy, price: 20.99
 * ------------------------------------------------
 * Product is created ...
 * Age-restricted product is created ...
 * Age-Restricted Product Information
 * Name: Wine, price: 999.0, Minimum Age: 21
 * Age 20 is NOT eligible
 * Age 35 is eligible
 * == Update product info ==
 * Name: Red Wine, price: 1010.0, Minimum Age: 21
 * ------------------------------------------------
 * Membership-restricted product is created ...
 * Membership Product Information
 * Name: Gym Pass, price: 500.0, Requires Membership: true
 * Can non-member buy? false
 * Can member buy? true
 * ------------------------------------------------
 * Time-restricted product is created ...
 * Time-Restricted Product Information
 * Name: Lunch Special, price: 150.0, Available from: 12:00 to 14:00
 * Can buy at 11:30? false
 * Can buy at 13:00? true
 * 
 * *****************************
 */

public class ProductTester {

    public static void main(String[] args) {
        
        Product candy = new Product("Candy", 25.00);
        System.out.println("Product Information");
        System.out.println(candy.toString());
        
        System.out.println("== Update product info ==");
        candy.setName("Big Candy");
        candy.setPrice(20.99);
        System.out.println(candy.toString());
        System.out.println("------------------------------------------------");
        
        
        AgeRestrictedProduct wine = new AgeRestrictedProduct("Wine", 999, 21);
        System.out.println("Age-Restricted Product Information");
        System.out.println(wine.toString());
        checkAge(wine, 20);
        checkAge(wine, 35);
        
        System.out.println("== Update product info ==");
        wine.setName("Red Wine");
        wine.setPrice(1010);
        System.out.println(wine.toString());
        
        System.out.println("------------------------------------------------");
        
        // Testing MembershipProduct
        MembershipProduct gymPass = new MembershipProduct("Gym Pass", 500.00, true);
        System.out.println("Membership Product Information");
        System.out.println(gymPass.toString());
        System.out.println("Can non-member buy? " + gymPass.canPurchase(false));
        System.out.println("Can member buy? " + gymPass.canPurchase(true));
        
        System.out.println("------------------------------------------------");
        
        // Testing TimeRestrictedProduct
        TimeRestrictedProduct lunchSpecial = new TimeRestrictedProduct("Lunch Special", 150.00, LocalTime.of(12, 0), LocalTime.of(14, 0));
        System.out.println("Time-Restricted Product Information");
        System.out.println(lunchSpecial.toString());
        
        LocalTime testTime1 = LocalTime.of(11, 30);
        System.out.println("Can buy at " + testTime1 + "? " + lunchSpecial.isAvailable(testTime1));
        
        LocalTime testTime2 = LocalTime.of(13, 00);
        System.out.println("Can buy at " + testTime2 + "? " + lunchSpecial.isAvailable(testTime2));
    }
    
    public static void checkAge(AgeRestrictedProduct product, int age) {
        if(product.isEligible(age)) {
            System.out.println("Age " + age + " is eligible");
        } else {
            System.out.println("Age " + age + " is NOT eligible");
        }
    }
}
