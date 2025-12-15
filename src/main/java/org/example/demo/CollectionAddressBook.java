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
        personList.add(new Person("Марія","0970384898"));
        personList.add(new Person("Анна","0984324566"));
        personList.add(new Person("Вікторія","0507763422"));
        personList.add(new Person("Романія","0334542796"));
        personList.add(new Person("Анастасія","0501098789"));
        personList.add(new Person("Мар'яна","0670982573"));
    }
}
