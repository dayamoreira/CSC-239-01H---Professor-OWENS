public class App {
    public static void main(String[] args) throws Exception {
        String[] names = {"Althea", "Brahim", "Carol", "David", "Elise", "Fatima", "Gordon", "Hassan", "Indira", "Johann" };
        for (String name : names) {
            Person p = new Person(name);
            System.out.println ("Created person " + p.getName() + " with ID " + p.getID());
        }
        // wait until all people are in the system before picking friends
        for (Person  p : Person.getAllPeople()) { // ok to redeclare p because this block is not nested in the block above
            p.pickFriend();
            System.out.println(p + " with best friend " + p.getBestFriend()); // This will invoke the toString method

        }
    }
}
