import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonTest {
    @Test
    @DisplayName("Test 001: adding parents")
    public void addParents() {
        //given
        Person father = new Person("Laurens", "Jan", "van Dam", "Man", 23);
        Person mother = new Person("Sanne", "", "Dijkstra", "Vrouw", 22);

        //when
        Person parent = new Person();
        parent.addParents(mother, father);

        //then
        assertSame(mother, parent.getMother());
        assertSame(father, parent.getFather());
    }


    @Test
    @DisplayName("Test 002: adding children")
    public void addChildren() {
        //given
        Person son =  new Person("Laurens", "Jr", "van Dam", "Man", 2);
        Person daughter = new  Person("Loes", "", "van Dam", "Vrouw", 1);

        //when
        Person parent = new Person();
        parent.addChild(son);
        parent.addChild(daughter);

        //then
        assertEquals(2, parent.getChildren().size());
        assertEquals("Laurens", parent.getChildren().get(0).getName());
        assertEquals("Loes", parent.getChildren().get(1).getName());
    }


    @Test
    @DisplayName("Test 003: add pet")
    public void addPet() {
        //given
        Person petOwner = new Person("Jan", "", "Jansen");
        Pet dog = new Pet("Woef", 10, "Labrador");
        Pet cat = new Pet("Miauw", 1, "Krolse kat");

        //when
        petOwner.addPet(dog);
        petOwner.addPet(cat);

        //then
        assertEquals(2, petOwner.getPets().size());
        assertSame(dog, petOwner.getPets().get(0));
        assertSame(cat, petOwner.getPets().get(1));
        assertEquals("Woef", dog.getName());
        assertEquals("Miauw", cat.getName());
    }


    @Test
    @DisplayName("Test 004: add sibling")
    public void addSibling() {
        //given
        Person son =  new Person("Laurens", "Jr", "van Dam", "Man", 2);
        Person daughter1 = new  Person("Loes", "", "van Dam", "Vrouw", 1);
        Person daughter2 = new  Person("Sarah", "", "van Dam", "Vrouw", 3);

        //when
        son.addSibling(daughter1);
        son.addSibling(daughter2);

        //then
        assertEquals(2, son.getSiblings().size());
        assertSame(daughter1.getName(),  son.getSiblings().get(0).getName());
        assertSame(daughter2,  son.getSiblings().get(1));
    }


    @Test
    @DisplayName("Test 005: get all grandskids")
    public void getAllGrandChildren() {
        //given
        Person grandFather = new Person("Tom", "Sr", "Dijkstra", "Man", 80);
        Person father = new Person("Laurens", "Jan", "van Dam", "Man", 23);
        Person mother = new Person("Sanne", "", "Dijkstra", "Vrouw", 22);

        //assign the grandFather to his children
        grandFather.addChild(father);
        grandFather.addChild(mother);

        //when
        Person grandChild1 = new  Person("Loes", "", "van Dam", "Vrouw", 1);
        Person grandChild2 = new  Person("Sarah", "", "van Dam", "Vrouw", 3);

        //assign grandchildren to the father
        father.addChild(grandChild1);
        father.addChild(grandChild2);

        //add grandkids to a list
        List<Person> grandChildren = grandFather.getGrandChildren();

        //then
        //test to get number of children of the grandfather
        assertEquals(2, grandFather.getChildren().size());
        //check to see if
        assertTrue(grandChildren.contains(grandChild1));
        assertTrue(grandChildren.contains(grandChild2));

        //check names of the grandchild
        assertEquals("Loes", grandChild1.getName());
        assertEquals("Sarah", grandChild2.getName());
    }

}
