package KI_305_Lashta_Lab2;

public class SimCard {
	private String operator;
    private String number;

    public SimCard(String operator, String number) {
        this.operator = operator;
        this.number = number;
    }

    public String getOperator() {
        return operator;
    }

    public String getNumber() {
        return number;
    }
}
