public class AnimalUtils {
    private Animal animal;
    public AnimalUtils(Animal animal) {
        this.animal = animal;
        }

    public void addAnimal() {
        if (animal instanceof Cat) {
            Cat cat = (Cat) animal;
            System.out.println(animal.getName() + " of age " + animal.getAge() + " was added to Utils");
            cat.jumping();
        }
    }
}