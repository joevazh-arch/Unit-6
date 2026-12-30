public class Shelter {
    public static void main(String[] args) {
        Dog millie = new Dog();
        millie.setName("Millie");
        millie.setAge(3);
        millie.setBreed("beagle");

        System.out.println("This is " + millie.getName() + "!");
        System.out.println("She is a " + millie.getBreed() + " and " + millie.getAge() + " years old.");
        System.out.println("She would be so happy to have a loving home!");
    }
}

