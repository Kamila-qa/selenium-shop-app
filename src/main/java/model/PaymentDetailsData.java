package model;

public class PaymentDetailsData {
    public String name;
    public String number;
    public String cvc;
    public String month;
    public String year;

    public PaymentDetailsData(String name, String number, String cvc, String month, String year) {
        this.name = name;
        this.number = number;
        this.cvc = cvc;
        this.month = month;
        this.year = year;
    }
}
