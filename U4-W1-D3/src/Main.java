import entities.Rectangle;

public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(2.5, 3.0);
        Rectangle r2 = new Rectangle(2.8, 7.4);
        Rectangle r3 = new Rectangle(8.5, 6.7);

        stampaRettangolo(r1);
        stampaDueRettangoli(r2, r3);
    }

    public static void stampaRettangolo(Rectangle r1) {
        //PERIMETRO E AREA DI R1
        System.out.println("L'area del rettangolo è: " + r1.getArea());
        System.out.println("Il perimetro del rettangolo è: " + r1.getPerimeter());
    }

    public static void stampaDueRettangoli(Rectangle r2, Rectangle r3) {
        
        double sommaAree = r2.getArea() + r3.getArea();
        double sommaPerimetri = r2.getPerimeter() + r3.getPerimeter();

        //PERIMETRO E AREA DI R2
        System.out.println("L'area del 1 rettangolo è: " + r2.getArea());
        System.out.println("Il perimetro 1 del rettangolo è: " + r2.getPerimeter());

        //PERIMETRO E AREA DI R3
        System.out.println("L'area del 2 rettangolo è: " + r3.getArea());
        System.out.println("Il perimetro 2 del rettangolo è: " + r3.getPerimeter());

        //SOMMA DELLE DUE AREE E DEI DUE PERIMETRI
        System.out.println("Somma delle due aree: " + sommaAree);
        System.out.println("Somma dei due perimetri: " + sommaPerimetri);
    }
}


