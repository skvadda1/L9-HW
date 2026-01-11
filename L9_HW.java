import java.util.Scanner;
interface vehicle {
    void changeGear(int a);
    void accelerate(int a);
    void brake(int a);
}
class Bike implements vehicle{
    int speed = 0;
    int gear = 0;

    @Override 
    public void changeGear(int newGear){
        gear = newGear;
    }

    @Override
    public void accelerate(int increment){
        speed = speed + increment;
    }
    @Override
    public void brake(int decrement){
        speed = speed - decrement;
    }
    public void printStates(){
        System.out.println("Speed:" + speed + "gear: " + gear);
    }
}
class Truck implements vehicle{
    int speed = 0;
    int gear = 0;

    @Override 
    public void changeGear(int newGear){
        gear = newGear;
    }

    @Override
    public void accelerate(int increment){
        speed = speed + increment;
    }
    @Override
    public void brake(int decrement){
        speed = speed - decrement;
    }
    public void printStates(){
        System.out.println("Speed:" + speed + "gear: " + gear);
    }
}
class L9_HW{
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        Bike bike = new Bike();
        bike.changeGear(sc.nextInt());
        bike.accelerate(sc.nextInt());
        bike.brake(sc.nextInt());
        System.out.println("Bike present state:");
        bike.printStates();

        Truck truck = new Truck();
        truck.changeGear(sc.nextInt());
        truck.accelerate(sc.nextInt());
        truck.brake(sc.nextInt());
        System.out.println("Truck present state:");
        truck.printStates();
    }
}

