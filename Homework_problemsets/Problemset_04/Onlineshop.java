import java.util.Scanner ;

class FilterProducts{
    void filterproducts(String category){
        System.out.println("Customer is searchig for " + category + " category products.") ;
    }
    void filterproducts(double minprice , double maxprice){
        System.out.println("Customer is searchig for products between $" + minprice + " to $" + maxprice) ;
    } 
    void filterproducts(String category , double minprice , double maxprice){
        System.out.println("Customer is searchig for " + category + " category products and price in between of $" + minprice + " to $" + maxprice ) ;
    }
    void filterproducts(String brand , String category , double minprice , double maxprice){
        System.out.println("Customer is searchig for " + category + " category products and price in between of $" + minprice + " to $" + maxprice + " of " + brand ) ;
    }
}
public class Onlineshop{
    public static void main(String[] args){
        FilterProducts filter = new FilterProducts() ;
        filter.filterproducts("shoes") ;
        filter.filterproducts(3000.00 , 9000.00) ;
        filter.filterproducts("shoes" , 5000.00 , 7000.00 ) ;
        filter.filterproducts("Air Jordan" ,"shoes" , 15000.00 , 23000.00 ) ;
    }
    
}