package sdp6.facade;

import sdp6.decorator.IFood;

public class OrderFacade implements IJob{
    private Waiter waiter;
    private Kitchen kitchen;
    private CashRegister cashRegister;
    private IFood food;
    public OrderFacade(IFood food){
        this.food=food;
        this.waiter=new Waiter();
        this.kitchen=new Kitchen();
        this.cashRegister=new CashRegister();
    }

    @Override
    public void orderFood() {
        String description=food.getDescription();
        double cost=food.getCost();
        waiter.takeOrder(description);
        kitchen.prepareOrder(description);
        waiter.serveOrder(description);
        cashRegister.createBill(description,cost);
    }
}
