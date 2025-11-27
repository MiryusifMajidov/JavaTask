public class task8 {
     public  static void main(String[] args) {

         // 1) Car
         Car car = new Car("BMW", "X5", 2020);
         System.out.println(car.brand + " " + car.model + " " + car.year);

         // 2) Students
         Student s1 = new Student("Ali", 20);
         Student s2 = new Student("Veli", 22);
         s1.displayInfo();
         s2.displayInfo();

         // 3) Books
         Book b1 = new Book("1984", "George Orwell", 15.5);
         Book b2 = new Book("Crime and Punishment", "Dostoevsky");
         Book b3 = new Book();
         System.out.println(b1.title + " - " + b1.author + " - " + b1.price);
         System.out.println(b2.title + " - " + b2.author);
         System.out.println(b3.title + " - " + b3.author);

         // 4) Person with setters/getters
         Person p = new Person();
         p.setName("Yusif");
         p.setHeight(1.75);
         p.printInfo();
         System.out.println("Getter name: " + p.getName());

         // 5) Engine + Car
         Engine engine = new Engine(150);
         CarWithEngine car2 = new CarWithEngine(engine);
         car2.startCar();

         // 6) Rectangle
         Rectangle rect = new Rectangle(10, 5);
         System.out.println("Area: " + rect.getArea());
         System.out.println("Perimeter: " + rect.getPerimeter());

         // 7) Employee + Address
         Address a1 = new Address("Baker St", "London", "NW1");
         Employee e1 = new Employee("John", 3000, a1);
         e1.showEmployeeDetails();
     }


}
