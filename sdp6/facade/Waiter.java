package sdp6.facade;

public class Waiter {
    public void takeOrder(String order){
        System.out.println("Waiter: taking order for "+order);
    }
    public void serveOrder(String order){
        System.out.println("Waiter: serving "+order);
    }
}
