package fit.iuh.entity;

import java.util.List;

public class Person {
    private String name;
    private int age;
    private List<Address> addresses;
    private List<String> emailes;
    public Person() {
    }
    public Person(String name, int age, List<Address> addresses, List<String> emailes) {
        this.name = name;
        this.age = age;
        this.addresses = addresses;
        this.emailes = emailes;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public List<Address> getAddresses() {
        return addresses;
    }
    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
    }
    public List<String> getEmailes() {
        return emailes;
    }
    public void setEmailes(List<String> emailes) {
        this.emailes = emailes;
    }
    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + ", addresses=" + addresses + ", emailes=" + emailes + "]";
    }

}
