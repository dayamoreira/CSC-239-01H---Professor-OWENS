public class TestStringArray {

    // The expect method compares expected results with actual results. 
    // Note the use of overloading: it works with int, boolean, and String datatypes
    public static boolean expect(String label, int expected, int actual) {
        boolean OK = (expected == actual);
        System.out.println(label + ": " + (OK ? "PASS" : "FAIL") + ". Expected " + expected + " got " + actual );
        return OK;
    }
    public static boolean expect(String label, boolean expected, boolean actual) {
        boolean OK = (expected == actual);
        System.out.println(label + ": " + (OK ? "PASS" : "FAIL") + ". Expected " + expected + " got " + actual );
        return OK;
    }
    public static boolean expect(String label, String expected, String actual) {
        // note the use of the equals method here rather than the "==" operator.  Think about why....
        boolean OK = (expected.equals(actual));
        System.out.println(label + ": " + (OK ? "PASS" : "FAIL") + ". Expected " + expected + " got " + actual );
        return OK;
    }

    public static boolean test() {
        boolean OK = true;
        StringArray s = new StringArray();
        OK = OK && expect("initial cap", 10, s.getCapacity());
        OK = OK && expect("initialSize", 0, s.getSize());
        s.add("String0");
        OK = OK && expect("added1", 1, s.getSize());
        for (int i=0; i<9; i++) {
            s.add("addString" + i);
        }
        OK = OK && expect("added9MoreSize", 10, s.getSize());
        OK = OK && expect("added9MoreCap", 10, s.getCapacity());
        s.add("lastAddString");
        OK = OK && expect("addedLastSize", 11, s.getSize());
        OK = OK && expect("addedLastCap", 20, s.getCapacity());
        s.insertAt("new0", 0);
        OK = OK && expect("insert", 12, s.getSize());
        OK = OK && expect("new0", "new0", s.itemAt(0));
        OK = OK && expect("new 1 after insert", "String0", s.itemAt(1));
        OK = OK && expect("removebad", -1, s.remove(17));
        OK = OK && expect("remove0", 0, s.remove(0));
        OK = OK && expect("AfterRemove0", "String0", s.itemAt(0));
        OK = OK && expect("removeLast", 10, s.remove(10));
        OK = OK && expect("afterRemoveLastSize", 10, s.getSize());
        // how does insert in the middle work when array is already full:
        s = new StringArray();
        for (int i=0; i<10; i++) {
            s.add("String number " + i);
        }
        // insert one in the middle
        s.insertAt("new String 5", 5);
        OK = OK && expect("insertedAtMiddle/Size", 11, s.getSize());
        OK = OK && expect("insertedAtMiddle/Cap", 20, s.getCapacity());
        OK = OK && expect("AterInsertNew5", "new String 5", s.itemAt(5));
        OK = OK && expect("afterInsertnew6", "String number 5", s.itemAt(6));



        return OK;
    }

}