package KI_305_Lashta_Lab2;

public class Screen {
	 private double size;   // розмір у дюймах
	    private String type;   // тип екрану (OLED, LCD, IPS)

	    public Screen(double size, String type) {
	        this.size = size;
	        this.type = type;
	    }

	    public double getSize() {
	        return size;
	    }

	    public String getType() {
	        return type;
	    }
}
