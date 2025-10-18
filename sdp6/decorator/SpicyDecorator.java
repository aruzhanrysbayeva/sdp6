package sdp6.decorator;

public class SpicyDecorator extends FoodDecorator{
    public SpicyDecorator(IFood food){
        super(food);
    }

    @Override
    public String getDescription() {
        return food.getDescription()+" (spicy)";
    }

    @Override
    public double getCost() {
        return food.getCost()+150;
    }
}
