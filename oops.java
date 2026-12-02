class Pen{
    String colour;
    String brand;
    String type;

    public void write(){
        System.out.println("Pen can write");

    }

    public void property(){
        System.out.println("It is a " + type + " pen of " + colour + " colour.");
    }
}

class Car{
    String name;
    String colour;
    String brand;
    int horsepower;
    int doors; //2-door or 4 door
    String bodytype;

    public void details(){
        System.out.print("The name of the car is " + this.name + " and the colour of the car is " + 
            colour + " and the brand of the car is " + brand + " and it has " + horsepower + " horsepwoer.\n");
    }

    
}

public class oops {
    public static void main(String[] args) {
    // Pen pen1 = new Pen();
    // pen1.colour = "red";
    // pen1.type = "gel";

    // pen1.write();
    // pen1.property();

    // Pen pen2 = new Pen();

    // pen2.colour = "black";
    // pen2.type = "ballpoint";

    // pen2.property();


    Car Mustang = new Car();

    Mustang.name = "Mustang";

    Mustang.colour = "red";
    Mustang.horsepower = 700;
    Mustang.doors = 2;
    Mustang.bodytype = "sedan";
    Mustang.brand = "Ford";


    Car Swift = new Car();
    Swift.name = "Swift";
    Swift.colour = "grey";
    Swift.horsepower = 90;
    Swift.doors = 4;
    Swift.bodytype = "Hatchback";
    Swift.brand = "Suzuki";


    Mustang.details();
    Swift.details();


    }
}
