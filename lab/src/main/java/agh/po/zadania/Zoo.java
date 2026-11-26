package agh.po.zadania;

import java.util.ArrayList;
import agh.po.animals.*;
import java.util.Random;

public class Zoo {
    Animal[] animals = new Animal[100];
    private void makeAnimals()
    {
        Random random = new Random();
        for (int i = 0; i < 100; i += 1) {
            int animalType = random.nextInt(1, 4);
            switch (animalType) {
                case 1: {
                    animals[i] = new Dog("Dog" + Integer.toString(i));
                    break;
                }

                case 2: {
                    animals[i] = new Parrot("Parrot" + Integer.toString(i));
                    break;
                }

                case 3: {
                    animals[i] = new Snake("Snake" + Integer.toString(i));
                    break;
                }
            }
        }
    }

    public int countLegs()
    {
        int totalLegs = 0;
        for (Animal animal : animals)
        {
            totalLegs += animal.getLegs();
        }
        return totalLegs;
    }

    public Animal[] getAnimals()
    {
        return animals;
    }

    public static void main(String[] args)
    {
        Zoo zoo = new Zoo();
        zoo.makeAnimals();
        int sumOfLegs = zoo.countLegs();
        System.out.println("Total number of legs: " + sumOfLegs);
        Animal[] animals = zoo.getAnimals();
        System.out.println("Animals in zoo: ");
        for (int i = 0; i < animals.length; i++)
        {
            if (animals[i] != null)
            {
                int legs = animals[i].getLegs();
                System.out.println("Animal " + (i + 1) + " has " + legs + " legs.");
                animals[i].makeSound();
            }
        }
    }
}
