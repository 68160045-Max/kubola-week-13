class One {
    One() {
        System.out.println("1");
    }

    public void print1() {
        System.out.println("one");
    }
}

class Two extends One {
    Two() {
        System.out.println("2");
    }

    public void print2() {
        System.out.println("two");
    }
}

class Three extends Two {
    Three() {
        System.out.println("3");
    }

    public void print3() {
        System.out.println("three");
    }
}

public class Test2 {
    public static void main(String[] args) {
        Three t = new Three();

        t.print2();
        t.print1();
        t.print3();
    }
}