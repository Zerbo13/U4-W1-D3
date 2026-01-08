import entities.Rectangle;

public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(2.5, 3.0);
        System.out.println(r1.getArea());
        System.out.println(r1.getPerimeter());

        Rectangle r2 = new Rectangle(2.8, 7.4);
        System.out.println(r2.getArea());
        System.out.println(r2.getPerimeter());

        stampaDueRettangoli(r1, r2);
    }

    public static void stampaDueRettangoli(Rectangle r1, Rectangle r2) {

        double sommaAree = r1.getArea() + r2.getArea();
        double sommaPerimetri = r1.getPerimeter() + r2.getPerimeter();

        System.out.println("Somma delle aree: " + sommaAree);
        System.out.println("Somma dei perimetri: " + sommaPerimetri);
    }
}

