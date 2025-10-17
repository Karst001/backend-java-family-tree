import java.util.List;

public class Main {
    public static void main(String[] args) {
        //assign mother and father
        Person mother = new Person("Annemarie", "Catherina", "van Dijk","Female", 44);
        Person father = new Person("Tom","", "van Dijk", "Male", 48);

        System.out.println("Who is the mother?: " + mother.getName());
        System.out.println("Who is the father?: " + father.getName());


        //add children
        Person son = new Person("Piet", "", "van Dijk", "Male", 2);
        Person daughter = new Person("Janneke", "", "van Dijk", "female", 0);

        System.out.println("Who is the son?: " + son.getName());
        System.out.println("Who is the daughter?: " + daughter.getName());


        //assign parents to the child
        son.addParents(mother, father);
        daughter.addParents(mother, father);

        System.out.println("The father of " + son.getName() + " is: " + son.getFather().getName());
        System.out.println("The mother of " + daughter.getName() + " is: " + daughter.getMother().getName());


        //add grandparents
        Person grandMother = new Person("Frouwke", "", "van Dijk", "Female", 79);
        Person grandFather = new Person("Bertus", "", "van Dijk", "Male", 83);

        System.out.println("Who is the grandmother?: " + grandMother.getName());
        System.out.println("Who is the grandFather?: " + grandFather.getName());


        //assign parents (the grandparents) to mother/father
        mother.addParents(grandMother, grandFather);
        father.addParents(grandMother, grandFather);
        System.out.println("Who is " + son.getName() + "'s grandfather? " + grandFather.getName());
        System.out.println("Who is " + daughter.getName() + "'s grandmother? " + grandMother.getName());


        //add pets
        Pet cat = new Pet("Wiskers", 2, "Cat");
        grandFather.addPet(cat);

        Pet dog = new Pet("Snoopy", 5, "Golden retriever");
        son.addPet(dog);
        System.out.println(son.getName() + " has a pet, it is a " + dog.getSpecies() + " , age " + dog.getAge() + " named " + dog.getName());

        //bonus (1), get the list of pets
        System.out.println("List of pets from the grandkids: " + grandFather.getPetsFromGrandchildren());

        //bonus (2), get a list with all nieces
        Person personAli = new Person("Ali", "", "Koekebakker", "Female", 12);
        Person personBob = new Person("Bob", "", "de Bouwer", "Male", 14);

        //mark the persons as sibling to each other
        personAli.addSibling(personBob);
        personBob.addSibling(personAli);

        // Bob has children, they are Ali's nieces and nephews
        Person niece1 = new Person("Emma", "", "de Bouwer", "Female", 5);
        Person nephew = new Person("Tommie", "", "de Bouwer", "Male", 3);

        //add them to Bob as he is the parent
        personBob.addChild(niece1);
        personBob.addChild(nephew);

        System.out.println("Ali's nieces: " + personAli.getAllNieces());
    }
}
