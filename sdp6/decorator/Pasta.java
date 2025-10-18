package sdp6.decorator;

public class Pasta implements IFood{
    public String getDescription(){
        return "Pasta";
    }

    @Override
    public double getCost() {
        return 3490;
    }
}
