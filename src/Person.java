import java.util.ArrayList;
import java.util.List;

public class Person {
    private String name;
    private String middleName;
    private String lastName;
    private String gender;
    private int age;
    private Person mother;
    private Person father;
    private List<Person> children = new ArrayList<>();
    private List<Person> siblings = new ArrayList<>();
    private List<Pet> pets = new ArrayList<>();


    //region Constructors
    public Person() {
    }

    public Person(String name, String middleName, String lastName) {
        this.name = name;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    public Person(String name, String middleName, String lastName, String gender, int age) {
        this.name = name;
        this.middleName = middleName;
        this.lastName = lastName;
        this.gender = gender;
        this.age = age;
    }
    //endregion

    //region BasicGetterAndSetters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Person getMother() {
        return mother;
    }

    public void setMother(Person mother) {
        this.mother = mother;
    }

    public Person getFather() {
        return father;
    }

    public void setFather(Person father) {
        this.father = father;
    }

    public List<Person> getSiblings() {
        return siblings;
    }

    public void setSiblings(List<Person> siblings) {
        this.siblings = siblings;
    }

    public List<Person> getChildren() {
        return children;
    }

    public void setChildren(List<Person> children) {
        this.children = children;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
    //endregion

    //region AddMethods
    public void addParents(Person mother, Person father){
        this.mother = mother;
        this.father = father;

        //ensure children are always added to both parents
        if (mother != null && !mother.children.contains(this)) {
            mother.children.add(this);
        }
        if (father != null && !father.children.contains(this)) {
            father.children.add(this);
        }
    }

    public void addChild(Person child){
        children.add(child);
    }

    public void addPet(Pet pet){
        pets.add(pet);
    }

    public void addSibling(Person sibling){
        siblings.add(sibling);
    }
    //endregion

    //region CustomGetter
    public List<Person> getGrandChildren() {
        //create a list to save the results in if any
        List<Person> result = new ArrayList<>();

        //iterate through the list of children
        for (Person childItem : children) {
            //if a person does not have any children, continue the loop
            if (childItem == null) {
                continue;
            }

            //iterate through the list of grandkids (children of childItem if they have them
            for (Person grandChildItem : childItem.getChildren()) {
                if (grandChildItem != null) {
                    //grandchild found, add it to the result we need to return
                    result.add(grandChildItem);
                }
            }
        }
        return result; //could be nothing when there are no grandkids yet
    }
    //endregion


    //region Bonus assignments
    public List<Pet> getPetsFromGrandchildren() {
        //create a list to save the results in if any
        List<Pet> result = new ArrayList<>();

        //iterate through the list of children
        for (Person childItem : children) {
            //if a person does not have any children, continue the loop
            if (childItem == null) {
                continue;
            }

            //iterate through the list of grandkids (children of childItem and get the pets if any
            for (Person grandChildItem : childItem.getChildren()) {
                //if nothing found, continue the loop
                if (grandChildItem == null) {
                    continue;
                }

                result.addAll(grandChildItem.getPets());
            }
        }
        return result; //could be nothing when there are no pets yet
    }


    public List<Person> getAllNieces() {
        //create a list to save the results in if any
        List<Person> result = new ArrayList<>();

        //iterate through the list of siblings
        for (Person sibling : siblings) {
            //if a sibling is null, continue the loop
            if (sibling == null) {
                continue;
            }

            //iterate through the list of siblings
            for (Person childItem : sibling.getChildren()) {
                if (childItem == null) {
                    continue;
                }

                //test to see if childItem is not null and is Female
                if (childItem.getGender() != null && childItem.getGender().equalsIgnoreCase("female")) {
                    result.add(childItem);
                }
            }
        }

        return result;
    }

    @Override
    public String toString() {
        return name + ", age " + age + "years old";
    }
    //endregion
}
