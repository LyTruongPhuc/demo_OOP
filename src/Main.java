// File: Main.java

// ======= 1. Trừu tượng (Abstraction) =======
// Lớp trừu tượng mô tả khuôn mẫu chung cho các loại động vật
abstract class Animal {
    protected String name;

    // Constructor
    public Animal(String name) {
        this.name = name;
    }

    // Phương thức trừu tượng (chưa định nghĩa)
    public abstract void makeSound();

    // Phương thức bình thường
    public void eat() {
        System.out.println(name + " đang ăn...");
    }
}

// ======= 2. Kế thừa (Inheritance) =======
// Dog kế thừa từ Animal
class Dog extends Animal {
    private String breed; // ======= 3. Đóng gói (Encapsulation) =======

    // Constructor
    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    // Getter và Setter thể hiện tính đóng gói
    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    // ======= 4. Đa hình (Polymorphism) =======
    // Ghi đè phương thức makeSound() của lớp cha
    @Override
    public void makeSound() {
        System.out.println(name + " sủa: Gâu gâu!");
    }
}

// Lớp Cat cũng kế thừa từ Animal
class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " kêu: Meo meo!");
    }
}

// ======= Lớp chính để chạy chương trình =======
public class Main {
    public static void main(String[] args) {
        // Tạo các đối tượng (Object)
        Dog dog = new Dog("Milo", "Golden Retriever");
        Cat cat = new Cat("Kitty");

        // Gọi phương thức của đối tượng
        dog.eat();         // Kế thừa từ Animal
        cat.eat();         // Kế thừa từ Animal

        // Thể hiện đa hình
        dog.makeSound();   // Gâu gâu!
        cat.makeSound();   // Meo meo!

        // Thể hiện đóng gói qua getter/setter
        System.out.println("Giống chó: " + dog.getBreed());
        dog.setBreed("Husky");
        System.out.println("Giống chó mới: " + dog.getBreed());

        // Thể hiện tính trừu tượng: không thể tạo trực tiếp Animal
        // Animal a = new Animal("Vô danh"); // ❌ Lỗi biên dịch (Abstraction)
    }
}
