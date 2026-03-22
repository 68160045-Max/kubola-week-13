class One {
    public void print1() {
        System.out.println("one");
    }
}

class Two extends One {
    public void print2() {
        System.out.println("two");
    }
}

class Three extends Two {
    public void print3() {
        System.out.println("three");
    }
}

public class Test {
    public static void main(String[] args) {
        Three t = new Three();

        t.print2();
        t.print1();
        t.print3();
    }
}