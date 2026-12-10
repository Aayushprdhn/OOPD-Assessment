abstract class Appliance {
    public void turnOn() {
        System.out.println("The appliance is now powered on.");
    }

    public abstract void operate();
}

class WashingMachine extends Appliance {
    @Override
    public void operate() {
        System.out.println("Washing clothes: Filling water, agitating, and spinning.");
    }
}

public class Task8 {
    public static void main(String[] args) {
        WashingMachine myWasher = new WashingMachine();

        myWasher.turnOn();
        myWasher.operate();
    }
}