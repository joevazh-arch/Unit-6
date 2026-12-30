public class Octopus {
    int tentacles = 8;
    public static void main(String[] args) {
        Octopus daniel = new Octopus();
        System.out.println("Fredrick has " + daniel.tentacles + " tentacles!");
        daniel.tentacles -= 2;
        System.out.println("Now he has " + daniel.tentacles + " tentacles :(");
    }
}
