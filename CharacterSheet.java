class RollForAdvantage {
    private int dice;
    private int roll;

    public RollForAdvantage() {
        dice = 6;
        roll = (int) (Math.random() * dice) + 1;
    }

    public RollForAdvantage(int dice, int roll) {
        this.dice = dice;
        this.roll = roll;
    }

    public int rollDice() {
        roll = (int) (Math.random() * dice) + 1;
        return roll;
    }

    public String toString() {
        return "d" + dice + " (Last Roll: " + roll + ")";
    }
}

class CharacterSheet {
    private String name;
    private String charClass;
    private String race;
    private double intelligence;
    private int movement;
    private boolean poisonImmunity;
    private RollForAdvantage whichDice;

    public CharacterSheet() {
        name = "Carolus";
        charClass = "Wizard";
        race = "Half Elf";
        intelligence = 19.5;
        movement = 35;
        poisonImmunity = false;
        whichDice = new RollForAdvantage();
    }

    public CharacterSheet(String name, String charClass, String race, double intelligence, int movement, boolean poisonImmunity, RollForAdvantage whichDice) {
        this.name = name;
        this.charClass = charClass;
        this.race = race;
        this.intelligence = intelligence;
        this.movement = movement;
        this.poisonImmunity = poisonImmunity;
        this.whichDice = whichDice;
    }

    public CharacterSheet(String name, String charClass, RollForAdvantage whichDice) {
        this.name = name;
        this.charClass = charClass;
        this.race = "Human";
        this.intelligence = 10.0;
        this.movement = 30;
        this.poisonImmunity = false;
        this.whichDice = whichDice;
    }

    //Methoid 1: Display Character Sheet
    public void displayCharacter() {
        System.out.println("Name: " + name);
        System.out.println("Class: " + charClass);
        System.out.println("Race: " + race);
        System.out.println("Intelligence: " + intelligence);
        System.out.println("Movement: " + movement);
        System.out.println("Poison Immunity: " + poisonImmunity);
        System.out.println("Dice: " + whichDice);
        System.out.println(" ");
    }

    // Method 2: Increase intelligence by a certain amount
    public void increaseIntelligence(double amount) {
        if (amount > 0) {
            intelligence += amount;
        }
        System.out.println(name + "'s intelligence increased by " + amount + ". New intelligence: " + intelligence);
    }

    // Method 3: Change movement speed; Allows for Character to move more squares per turn.
    public void setMovement(int newMovement) {
        if (newMovement >= 0) {
            movement = newMovement;
        }
        System.out.println(name + "'s movement speed is now " + movement);
    }

    // Method 4: Toggle poison immunity to true or false.
    public void togglePoisonImmunity() {
        poisonImmunity = !poisonImmunity;
        System.out.println(name + " poison immunity set to: " + poisonImmunity);
    }

    // Method 5: Get intelligence score (returns a value)
    public double getIntelligence() {
        return intelligence;
    }

    public String toString() {
        return "CharacterSheet [Name: " + name + ", Class: " + charClass + ", Race: " + race + ", Intelligence: " + intelligence + ", Movement: " + movement + ", Poison Immunity: " + poisonImmunity + ", Dice: " + whichDice + "]";
    }
}

public class CharacterSheetTester {
    public static void main(String[] args) {
        RollForAdvantage d20 = new RollForAdvantage(20, 15);
        RollForAdvantage d12 = new RollForAdvantage(12, 8);
        System.out.println("Testing RollForAdvantage object: " + d20);
        System.out.println("Rolling d20 again: " + d20.rollDice());

        CharacterSheet defaultChar = new CharacterSheet();
        defaultChar.displayCharacter();
        defaultChar.increaseIntelligence(2.5);
        defaultChar.setMovement(40);
        defaultChar.togglePoisonImmunity();
        System.out.println("Current Intelligence: " + defaultChar.getIntelligence());
        System.out.println(defaultChar);

        CharacterSheet john = new CharacterSheet("John", "Thief", "Tiefling", 15.0, 45, true, d20);
        john.displayCharacter();
        john.increaseIntelligence(1.0);
        System.out.println("Current Intelligence: " + john.getIntelligence());
        System.out.println(john);

        CharacterSheet partialChar = new CharacterSheet("John the Second", "Monk", d12);
        System.out.println(partialChar);
    }
}
