package entities;

public class Rectangle {
    public double h;
    public double l;

    public Rectangle(double h, double l) {
        this.h = h;
        this.l = l;
    }

    public double getArea(){
        return this.l * this.h;
    }

    public double getPerimeter(){
        return 2 * (this.l + this.h) ;
    }

}
