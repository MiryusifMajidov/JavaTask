public class Student {
    public String name;
    public int age;

    Student (String name,Integer age){
        this.name=name;
        this.age=age;
    }
    void displayInfo() {
        System.out.println("Student Name: " + name + ", Age: " + age);
    }

}
