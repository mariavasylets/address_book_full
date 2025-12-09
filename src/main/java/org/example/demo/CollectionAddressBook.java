package org.example.demo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CollectionAddressBook implements AddressBook{

    private ObservableList<Person> personList = FXCollections.observableArrayList();

    @Override
    public void add(Person person){
        personList.add(person);
    }

    @Override
    public void edit(Person person){

    }

    @Override
    public void delete(Person person){
        personList.remove(person);
    }

    public ObservableList<Person> getPersonList() {
        return personList;
    }

    public void setPersonList(ObservableList<Person> personList) {
        this.personList = personList;
    }

    void testData(){
        personList.add(new Person("dddd","ss"));
        personList.add(new Person("dddd","ss"));
        personList.add(new Person("dddd","ss"));
    }
}
