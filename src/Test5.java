class Person {
    int id;
    String firstname;
    String lastname;
}

class Employee extends Person {
    double salary;
}

class Customer extends Person {
    String tel;
}

public class Test5 {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        Customer c1 = new Customer();

        e1.id = 111;
        e1.firstname = "Robert";
        e1.lastname = "Peterson";
        e1.salary = 20000;

        c1.id = 101;
        c1.firstname = "Jane";
        c1.lastname = "Smith";
        c1.tel = "0879208767";

        System.out.println(c1.id + " " + c1.firstname + " " + c1.lastname + " " + c1.tel);
        System.out.println(e1.id + " " + e1.firstname + " " + e1.lastname + " " + e1.salary);
    }
}