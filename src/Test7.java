class Person {
    private int id;
    private String firstname;
    private String lastname;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getLastname() {
        return lastname;
    }
}

class Employee extends Person {
    private double salary;

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

class Customer extends Person {
    private String tel;

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getTel() {
        return tel;
    }
}

public class Test7 {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        Customer c1 = new Customer();

        e1.setId(111);
        e1.setFirstname("Robert");
        e1.setLastname("Peterson");
        e1.setSalary(20000);

        c1.setId(101);
        c1.setFirstname("Jane");
        c1.setLastname("Smith");
        c1.setTel("0879208767");

        System.out.println(c1.getId() + " " + c1.getFirstname() + " " + c1.getLastname() + " " + c1.getTel());
        System.out.println(e1.getId() + " " + e1.getFirstname() + " " + e1.getLastname() + " " + e1.getSalary());
    }
}