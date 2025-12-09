package org.example.demo;

import javafx.beans.property.SimpleStringProperty;

public class Person {

    private SimpleStringProperty PIB = new SimpleStringProperty("");
    private SimpleStringProperty PHONE = new SimpleStringProperty("");

    public Person() {}

    public Person(String pib, String phone) {
        this.PIB = new SimpleStringProperty(pib);
        this.PHONE = new SimpleStringProperty(phone);
    }

    public String getPIB() {
        return PIB.get();
    }

    public void setPIB(String pib) {
        this.PIB.set(pib);
    }

    public SimpleStringProperty PIBProperty() {
        return PIB;
    }

    public String getPHONE() {
        return PHONE.get();
    }

    public void setPHONE(String phone) {
        this.PHONE.set(phone);
    }

    public SimpleStringProperty PHONEProperty() {
        return PHONE;
    }

    @Override
    public String toString() {
        return "Person{" +
                "PIB=" + PIB +
                ", PHONE=" + PHONE +
                '}';
    }
}
