public class Person {

    private static int MAX_PEOPLE = 10;
    private static Person[] allPeople = new Person[MAX_PEOPLE];
    private static int personCount = 0;

    private String name = "Unnamed person";
    private int ID = 0;
    private Person bestFriend = null;

    public static Person[] getAllPeople() {
        return allPeople;
    }

    public Person() {
        if (personCount < MAX_PEOPLE) {
            ID = personCount;
            allPeople[personCount] = this;
            personCount++;
        } else {
            System.out.println("Too many people!");
        }
    }

    public Person(String name) {
        this();
        setName(name);
        System.out.println("Name set to " + name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Person getBestFriend() {
        return bestFriend;
    }

    public int getID() {
        return ID;
    }

    public void pickFriend() {
        int friendID = (int)(Math.random() * personCount);

        while (friendID == ID) {
            friendID = (int)(Math.random() * personCount);
        }

        bestFriend = allPeople[friendID];
    }

    public String toString() {
        return ID + " " + name;
    }
}
