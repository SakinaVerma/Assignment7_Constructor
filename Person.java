package constructorassignments;

public class Person {

    String name;
    int age;
    char gender;
    double height;

    public Person(String name, int age, char gender, double height) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.height = height;
    }

    public void printInfo() {

        System.out.println("Name is :" + name);
        System.out.println("Age is : " + age);
        System.out.println("gender:" + gender);
        System.out.println("height :" + height);
    }

    public static void main(String[] args) {

        Person p1 = new Person("Sakina", 32, 'F', 165.5);

        Person p2 = new Person("Eva", 7, 'F', 100.1);

        p1.printInfo();
        p2.printInfo();

    }

}
