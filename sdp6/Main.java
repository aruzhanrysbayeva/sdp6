package sdp6;

import sdp6.decorator.CheeseDecorator;
import sdp6.decorator.IFood;
import sdp6.decorator.Pasta;
import sdp6.decorator.SpicyDecorator;
import sdp6.facade.IJob;
import sdp6.facade.OrderFacade;

public class Main {
    public static void main(String[] args){
        IFood food=new CheeseDecorator(new SpicyDecorator(new Pasta()));
        IJob job=new OrderFacade(food);
        System.out.println("Order: "+food.getDescription());
        System.out.println("Total cost: "+food.getCost()+"tg");
        job.orderFood();
    }
}
