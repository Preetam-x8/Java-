interface DogEat {
   void eat();
}
interface DogBark {
   void bark();
}
class Animal implements DogEat, DogBark {
   public void eat() {
      System.out.println("Dog is eating");
   }
   public void bark() {
      System.out.println("Dog is barking");
   }
}
public class MultipleInheritance {
   public static void main(String args[]) {
      Animal a = new Animal();
      a.eat();
      a.bark();
   }
}
