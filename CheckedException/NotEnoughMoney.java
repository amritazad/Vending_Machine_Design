package CheckedException;

public class NotEnoughMoney extends Exception {
    public NotEnoughMoney(String message) {
        super("Not enough amount of change present in system! " +message);
    }
    public NotEnoughMoney(){
        this("");
    }
}
