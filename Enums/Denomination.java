package Enums;

public enum Denomination {
    ONE(100), TWO(200), FIVE(500), TEN(1000), TWENTY(2000), FIFTY(5000), HUNDRED(10000), FIVE_HUNDRED(50000), INVALID(0);

    private final int paiseValue;

    public static int[] denominationArray = {100, 200, 500, 1000, 2000, 5000, 10000, 50000};

    Denomination(int paiseValue) { 
        this.paiseValue = paiseValue; 
    }

    public int getValue() { 
        return paiseValue; 
    }

    public static Denomination fromPaise(int paise) {
        for (Denomination d : values()) {
            if (d.paiseValue == paise) return d;
        }
        return INVALID;
    }
}
