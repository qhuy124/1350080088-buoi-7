
class Car {
    public void move() {
        System.out.println("Car is moving...");
    }
}

class LandRover extends Car {
    @Override
    public void move() {
        System.out.println("LandRover is moving on rough road");
    }
}

class Ford extends Car {
    @Override
    public void move() {
        System.out.println("Ford is moving on highway");
    }
}

class Honda extends Car {
    @Override
    public void move() {
        System.out.println("Honda is moving in city");
    }
}

public class Main {
    public static void main(String[] args) {

        Car c1 = new LandRover();
        Car c2 = new Ford();
        Car c3 = new Honda();

        c1.move();
        c2.move();
        c3.move();
    }
}