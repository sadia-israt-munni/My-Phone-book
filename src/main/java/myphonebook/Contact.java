package myphonebook;

public class Contact extends Person {

    public Contact(String name, String phone) {
        super(name, phone);
    }

    @Override
    public String getRole() { return "Contact"; }

    @Override
    public String toFile() {
        return getName() + "|" + getPhone();
    }
}