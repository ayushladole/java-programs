class Shape {
    String colour;
    int sides;


}


class Triangle extends Shape{
    public void property(){
        System.out.println("The colour of the triangle is " + this.colour + " and it has " + sides + " sides.");
    }
}

public class oops2 {
    public static void main(String[] args) {
        //Inheritance

        Triangle t1 = new Triangle();

        t1.colour = "red";
        t1.sides = 3;

        t1.property();


    }
}
