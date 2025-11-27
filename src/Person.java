public class Person {
    private String name;
    private double height;

    void setName(String name) {
        this.name = name;
    }

    void setHeight(double height) {
        this.height = height;
    }

    String getName() {
        return name;
    }

    double getHeight() {
        return height;
    }

    void printInfo() {
        System.out.println("Person Name: " + name + ", Height: " + height);
    }


}
