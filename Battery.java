package KI_305_Lashta_Lab2;

public class Battery {
	private int capacity; // ємність у mAh
    private int charge;   // поточний заряд %

    public Battery(int capacity) {
        this.capacity = capacity;
        this.charge = 100;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCharge() {
        return charge;
    }

    public void discharge(int percent) {
        charge = Math.max(0, charge - percent);
    }

    public void recharge() {
        charge = 100;
    }
}
