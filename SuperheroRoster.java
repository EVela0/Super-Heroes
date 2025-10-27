// Main class
public class SuperheroRoster {

    public static void main(String[] args) {
        // Declare and fill arrays
        String[] heroNames = {
            "Superman", "Batman", "Wonder Woman", "The Flash", "Aquaman", "Green Lantern", "Cyborg"
        };

        String[] abilities = {
            "Super-Strength, Flight, Frost-Breath, Laser-Eyes",
            "Brains, Martial-Arts, Aura, Gadgets",
            "Super-Strength, Divinty, Lasso-of-Truth, God-Braces",
            "Super Speed, Time-Travel, Super-Healing, Super-Thought-Speed",
            "Can-Breathe-Underwater, The Clear, Super-Strength",
            "Power-Ring-Constructs, Flight, Protective-Barrier",
            "Cybernetic-Enhancements, Techno-Intel, Super-Durable"
        };

        int[] powerLevels = {99, 100, 95, 100, 85, 90, 85};

        // Print all heroes
        System.out.println("=== DC Superhero Roster ===");
        for (int i = 0; i < heroNames.length; i++) { // Loop through heroes
            System.out.println("Name: " + heroNames[i]);
            System.out.println("Ability: " + abilities[i]);
            System.out.println("Power Level: " + powerLevels[i]);
            System.out.println("------------------------------");
        }

        // Search for heroes
        System.out.println("\n=== Hero Search ===");
        searchHero(heroNames, abilities, powerLevels, "Batman"); // Found
        searchHero(heroNames, abilities, powerLevels, "Joker");  // Not found

        // Show average power
        double averagePower = calculateAveragePower(powerLevels);
        System.out.println("\nAverage Power Level: " + averagePower);

        // Create objects and show heroes
        System.out.println("\n=== Superhero Objects ===");
        Superhero[] heroes = new Superhero[heroNames.length]; // Array of objects
        for (int i = 0; i < heroNames.length; i++) { // Fill object array
            heroes[i] = new Superhero(heroNames[i], abilities[i], powerLevels[i]);
            heroes[i].displayHero(); // Display hero info
        }

        // Sort heroes by power (high to low)
        System.out.println("\n=== Heroes Sorted by Power Level (High to Low) ===");
        sortHeroesByPower(heroes); // Call sort
        for (Superhero hero : heroes) { // Print sorted list
            hero.displayHero();
        }
    }

    // Find hero by name
    public static void searchHero(String[] names, String[] abilities, int[] powerLevels, String target) {
        boolean found = false; // Track if hero found
        for (int i = 0; i < names.length; i++) { // Loop all names
            if (names[i].equalsIgnoreCase(target)) { // Match found
                System.out.println("A is Hero Found!");
                System.out.println("Name: " + names[i]);
                System.out.println("Ability: " + abilities[i]);
                System.out.println("Power Level: " + powerLevels[i]);
                found = true;
                break; // Stop loop
            }
        }
        if (!found) { // Not found message
            System.out.println("A Hero \"" + target + "\" not found in roster.");
        }
    }

    // Calculate average power
    public static double calculateAveragePower(int[] powerLevels) {
        int sum = 0; // Start sum
        for (int power : powerLevels) { // Add all powers
            sum += power;
        }
        return (double) sum / powerLevels.length; // Return average
    }

    // Sort heroes by power (descending)
    public static void sortHeroesByPower(Superhero[] heroes) {
        for (int i = 0; i < heroes.length - 1; i++) { // Outer loop
            for (int j = 0; j < heroes.length - i - 1; j++) { // Inner loop
                if (heroes[j].getPowerLevel() < heroes[j + 1].getPowerLevel()) { // Compare
                    Superhero temp = heroes[j]; // Swap heroes
                    heroes[j] = heroes[j + 1];
                    heroes[j + 1] = temp;
                }
            }
        }
    }
}
