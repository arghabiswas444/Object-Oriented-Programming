class Wallet{
    int balance ;
    int deposit(int balance , int amount){
        return (balance += amount) ;
    }
    int widraw(int balance , int amount){
        if(balance >= amount){
            return (balance -= amount) ;
        }
        else{
            return -1 ;
        }
    }
    void display(int balance){
        System.out.println(balance) ;
    }
}

public class Walletapp {
    public static void main(String[] args){
        Wallet balance_01 = new Wallet() ;
        Wallet balance_02 = new Wallet() ;
        balance_01.display(balance_01.widraw(500,200)) ;
        balance_02.display(balance_01.deposit(5300,2000)) ;
    }
}
