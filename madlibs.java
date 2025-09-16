/*
This program generates a mad libbed story.
Author: Sumaiya
Date: 9/16/2025
*/

public class MadLibs {
    public static void main(String[] args) {

        // Characters
        String name1 = "Alex";
        String name2 = "Jaime";

        // Adjectives
        String adjective1 = "spooky";
        String adjective2 = "gigantic";
        String adjective3 = "sparkly";

        // Verb
        String verb1 = "jumped";

        // Nouns
        String noun1 = "dragon";
        String noun2 = "castle";
        String noun3 = "broomstick";
        String noun4 = "treasure";
        String noun5 = "alien";
        String noun6 = "rainbow";

        // Number
        int number = 7;

        // Place
        String place1 = "Moonville";

        // The story
        String story = "Once upon a time, " + name1 + " was walking through a " + adjective1 + " forest. " +
                "Suddenly, they saw a " + adjective2 + " " + noun1 + " who " + verb1 + " over a " + noun2 + ". " +
                name1 + " and " + name2 + " decided to chase it using a " + noun3 + ". " +
                "After " + number + " hours, they discovered a " + adjective3 + " " + noun4 + " guarded by a " + noun5 + ". " +
                "Everyone cheered as a " + noun6 + " appeared in " + place1 + " to celebrate their victory!";

        // Print story
        System.out.println(story);
    }
}
