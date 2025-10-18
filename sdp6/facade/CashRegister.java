package sdp6.facade;

public class CashRegister {
    public void createBill(String order, double cost){
        System.out.println("Cash register: generating bill for: "+order+ ": "+ cost);
    }
}
