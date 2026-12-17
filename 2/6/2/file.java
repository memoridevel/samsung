interface Moveable {
    void move(float dx, float dy);

    void resize(float koeff);
}

abstract class Figure {
    float x;
    float y;

    Figure(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public abstract float getArea();

    public abstract float getPerimeter();
}

class Circle extends Figure implements Moveable {
    float radius;

    Circle(float x, float y, float radius) {
        super(x, y);
        this.radius = radius;
    }

    @Override
    public float getArea() {
        return (float) (Math.PI * radius * radius);
    }

    @Override
    public float getPerimeter() {
        return (float) (2 * Math.PI * radius);
    }

    @Override
    public void move(float dx, float dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public void resize(float koeff) {
        this.radius *= koeff;
    }

    @Override
    public String toString() {
        return "Circle\n" +
                "Center: (" + x + ", " + y + ")\n" +
                "Radius: " + radius;
    }
}

class Rectangle extends Figure implements Moveable {
    float height;
    float width;

    Rectangle(float x, float y, float height, float width) {
        super(x, y);
        this.height = height;
        this.width = width;
    }

    @Override
    public float getArea() {
        return height * width;
    }

    @Override
    public float getPerimeter() {
        return 2 * (height + width);
    }

    @Override
    public void move(float dx, float dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public void resize(float koeff) {
        this.height *= koeff;
        this.width *= koeff;
    }

    @Override
    public String toString() {
        float centerX = x + width / 2.0f;
        float centerY = y + height / 2.0f;

        return "Rectangle\n" +
                "Center: (" + centerX + ", " + centerY + ")\n" +
                "Height: " + height + "\n" +
                "Width: " + width;
    }
}