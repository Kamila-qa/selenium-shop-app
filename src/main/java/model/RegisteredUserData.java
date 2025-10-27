package model;

public class RegisteredUserData {

    public String name;
    public String email;
    public String password;
    public String firstName;
    public String lastName;
    public String address;
    public String country;
    public String state;
    public String city;
    public String zipcode;
    public String mobile;

    public RegisteredUserData(String name, String email, String password, String firstName, String lastName,
                    String address, String country, String state, String city, String zipcode, String mobile) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.country = country;
        this.state = state;
        this.city = city;
        this.zipcode = zipcode;
        this.mobile = mobile;
    }
}
