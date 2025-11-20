package scripts;

public interface Pricingrule {
    double calculatePrice(int numDevices, boolean hasSubscription);

    default int getRuleType(){
        return -1;
    }
}
