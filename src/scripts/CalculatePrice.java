package scripts;

public class CalculatePrice implements Pricingrule {
    private final int ruleType;
    private final int a, b, c, d;

    public CalculatePrice(int ruleType, int a, int b, int c, int d) {
        this.ruleType = ruleType;
        this.a = a;  // nonSubAbove (6-elements) | priceAbove (5-elements) | nonSubPricePerDevice (4-elements) | fixedPrice (3-elements)
        this.b = b;  // nonSubBelow (6-elements) | priceBelow (5-elements) | subscriptionPricePerDevice (4-elements)
        this.c = c;  // deviceLimit (6/5-elements)
        this.d = d;  // subscriptionPrice (6-elements)
    }

    @Override
    public double calculatePrice(int numDevices, boolean hasSubscription) {
        switch (ruleType) {
            case 6:
                if (hasSubscription) {
                    return numDevices * d;
                }
                if (numDevices <= c)      {
                    return numDevices * b;
                }
                return numDevices * a;
            case 5:
                if (numDevices <= c)      {
                    return numDevices * b;
                }
                return numDevices * a;
            case 4:
                if(hasSubscription) {
                    return numDevices * b;
                }
                return numDevices * a;
            case 3:
                return a;
            default:
                return -1;
        }
    }

    @Override
    public int getRuleType() {
        return ruleType;
    }
}
