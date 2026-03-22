class Bicycle {
    int gear;
    int speed;

    public Bicycle(int gear, int speed) {
        this.gear = gear;
        this.speed = speed;
    }

    public void applyBrake(int n) {
        speed -= n;
    }

    public void speedUp(int n) {
        speed += n;
    }

    public String toString() {
        return "No of gears are " + gear +
                ", speed of bicycle is " + speed;
    }
}

class MountainBike extends Bicycle {
    int seatHeight;

    public MountainBike(int gear, int speed, int startHeight) {
        super(gear, speed);
        seatHeight = startHeight;
    }

    public void setHeight(int h) {
        seatHeight = h;
    }

    public String toString() {
        return super.toString() +
                ", seat height is " + seatHeight;
    }
}

public class Test4 {
    public static void main(String[] args) {
        MountainBike mb = new MountainBike(4, 70, 15);

        mb.speedUp(5);
        mb.setHeight(10);
        mb.applyBrake(20);

        System.out.println(mb.toString());
    }
}