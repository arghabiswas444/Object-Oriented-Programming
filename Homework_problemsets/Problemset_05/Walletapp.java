class Wallet{
    private int balance ;
    static int count = 0 ;
    int i = 100 ;
    private final int id ;
    Wallet(){
        this.balance = 0 ;
        id = i + count ;
        count++ ;
    }
    Wallet( int amount){
        this.balance = amount ;
        id = i + count ;
        count++ ;
    }
    public int GetID(){
        return id ;
    }
    public int GetBalance(){
        return balance ;
    }
    public int deposit( int amount){
        this.balance = balance + amount ;
        return balance ;
    }
    public int widraw( int amount){
        if(balance >= amount){
            this.balance = balance - amount ;
            return balance ;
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
        balance_01.display(balance_01.deposit(12000)) ;
        balance_01.display(balance_01.widraw(200)) ;
        balance_02.display(balance_02.deposit(2000)) ;
        balance_02.display(balance_02.widraw(200)) ;
        balance_02.display(balance_02.GetID()) ;
        balance_01.display(balance_01.GetID()) ;
    }
}
