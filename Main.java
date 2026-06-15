public class Main {
    Dog pet1 = new Dog("Bobby", "Husky");
    Cat pet2 = new Cat("Garfield", "Persian");
    Snake pet3 = new Snake("Python", "Anaconda");
    Dog pet4 = new  Dog("Luna", "Poodle");

    public static void main(String[] args) {
        Main main = new Main();
        System.out.println(main.pet1.name + " is a " + main.pet1.breed + " and has " + main.pet1.limbs + " limbs.");
        System.out.println(main.pet2.name + " is a " + main.pet2.breed + " and has " + main.pet2.limbs + " limbs.");
        System.out.println(main.pet3.name + " is a " + main.pet3.breed + " and has " + main.pet3.limbs + " limbs.");
        System.out.println(main.pet4.name + " is a " + main.pet4.breed + " and has " + main.pet4.limbs + " limbs.");
    }
}
