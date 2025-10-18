package sdp6.decorator;

public class CheeseDecorator extends FoodDecorator{
    public CheeseDecorator(IFood food){
        super(food);
    }

    @Override
    public String getDescription() {
        return food.getDescription()+" with extra cheese";
    }

    @Override
    public double getCost() {
        return food.getCost()+350;
    }
}
