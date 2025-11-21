/*Q.1 Write a Java Program to implement Abstract Factory Pattern for Shape interface.  */
interface Shape {
    void draw();
}

class Rectangle implements Shape {
    public void draw() {
        System.out.println("Inside Rectangle::draw()");
    }
}

class Square implements Shape {
    public void draw() {
        System.out.println("Inside Square::draw()");
    }
}

class RoundedRectangle implements Shape {
    public void draw() {
        System.out.println("Inside RoundedRectangle::draw()");
    }
}

class RoundedSquare implements Shape {
    public void draw() {
        System.out.println("Inside RoundedSquare::draw()");
    }
}

abstract class AbstractFactory {
    abstract Shape getShape(String shapeType);
}

class ShapeFactory extends AbstractFactory {
    Shape getShape(String shapeType) {
        if (shapeType.equalsIgnoreCase("RECTANGLE")) return new Rectangle();
        if (shapeType.equalsIgnoreCase("SQUARE")) return new Square();
        return null;
    }
}

class RoundedShapeFactory extends AbstractFactory {
    Shape getShape(String shapeType) {
        if (shapeType.equalsIgnoreCase("RECTANGLE")) return new RoundedRectangle();
        if (shapeType.equalsIgnoreCase("SQUARE")) return new RoundedSquare();
        return null;
    }
}

class FactoryProducer {
    static AbstractFactory getFactory(boolean rounded) {
        if (rounded) return new RoundedShapeFactory();
        return new ShapeFactory();
    }
}

public class Q1 {
    public static void main(String[] args) {
        AbstractFactory normalFactory = FactoryProducer.getFactory(false);
        Shape rect = normalFactory.getShape("RECTANGLE");
        rect.draw();

        AbstractFactory roundedFactory = FactoryProducer.getFactory(true);
        Shape roundedSq = roundedFactory.getShape("SQUARE");
        roundedSq.draw();
    }
}
