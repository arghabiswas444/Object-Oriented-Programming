//package Notes ;


/*
Topics Covered here ---
    1. Basic of Inheretence
    2. Overriding 

*/

//-----------------------------------------Part 01 & Part 02-------------------------------------------------------
class Animal{
    int status ;
    Animal(){
        System.out.println("HI ! this a animal from national zoo of Singapore") ;
    }
    Animal(int x){
        System.out.println("Welcome to the water part of the ZOO !!! ") ;
    }
    void Food(){
        System.out.println("Eats grass  !!!") ;
    }
    String get(){
        return "this is an animal" ; 
    }
    int set(int x){
        if(x/2 ==0){
            System.out.println("Dead :( ") ;
            status = 0 ;
        }
        else{
            System.out.println("Alive :) ") ;
            status = 1 ;
        }
        return status ;
    }
}

/*Here "extends" is the key word this means --
        class A extends B ---> here "B" is the parent class and "A" is the child class
    ** this means A will inherit All the method and variables [ if access modifier supports ] of B 
*/


class Lion extends Animal{       // Inheretence ( Part 01 )

    //Inheretance of constructors
    Lion(){
        System.out.println("This loin is African Jungle breed !!! ") ;
    }       

    void getX(){
        System.out.println("ROARRR !!!") ;
    }

    /*
    Here if we want our to act differently than animal in case of Food compared to lion then we will
    use method overiding ---> 
        * Same method name + parameters + return typr
        * Can change freely inside the body
        * then the output will be of child class's
    */


    void Food(){
        System.out.println("Eats Meat !!!") ;
    }

}

public class Inheretence{
    public static void main(String[] args) {
        //Animal dear = new Animal();
        Lion l1 = new Lion();
        //dear.set(9);

        // Accessing the methods and construtors of Animal class using Lion class 
       l1.get() ; // method of Animal class 
       l1.set(3) ; // method of Animal class 
       l1.Food() ;  // overriding

    }

}