package sdp6.decorator;

public abstract class FoodDecorator implements IFood {
    protected IFood food;
    public FoodDecorator(IFood food){
        this.food=food;
    }

    @Override
    public String getDescription() {
        return food.getDescription();
    }
    public double getCost(IFood food){
        return food.getCost();
    }
}
