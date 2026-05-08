package classobjects;

public class Animal {
    String name;

    void show() {
        System.out.println(name);
    }

    public static void main(String[] args) {
        Animal animal;
        // System.out.println(animal); // java: variable animal might not have been initialized

        animal = new Animal();
        System.out.println(animal); // classobjects.Animal@4517d9a3
        System.out.println(animal.getClass().getName()); // classobjects.Animal

        animal = null;              // dereference the animal object
        System.out.println(animal); // null
    }
}


