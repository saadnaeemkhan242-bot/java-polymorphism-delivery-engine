package overriding;

//Base class
public class Delivery {

    //Method to calculate delivery fee
void deliveryFee(){
    System.out.println("Standard Delivery Fee: $50");
}    
}


//Derived class 2
public class ExpressDelivery extends Delivery{
 
    //Overriding the parent method
    @Override
   void deliveryFee(){      
        System.out.println("Express Delivery Fee: $15");
    }
}


//Derived class 1
public class FreeDelivery extends Delivery {
    
    //Overriding the parent method
    @Override
    void deliveryFee(){
        System.out.println("Free Delivery : $0");
    }
}


//Derived class 3
public class InternationalDelivery extends Delivery {

    //Overriding the parent method
    @Override
    void deliveryFee(){
        System.out.println("International Delivery Fee: $100");
    }
}

//Main class
public class Main {

    public static void main(String[] args) {
        
        //Creating objects using parent reference (Runtime Polymorphism) 
     
        Delivery d1 = new FreeDelivery();
      
        Delivery d2 = new ExpressDelivery();
        
        Delivery d3 = new Delivery();
        
        Delivery d4 = new InternationalDelivery();
        
        //Calling overridden methods
          d1.deliveryFee(); //Calls FreeDelivery version
          d2.deliveryFee(); //Calls ExpressDelivery version
          d3.deliveryFee(); //Calls Calls base class version
          d4.deliveryFee(); //Calls InternationalDelivery version
          
    }
}
