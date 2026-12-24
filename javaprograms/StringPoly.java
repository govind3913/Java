public class StringPoly {

    public void printString(String s) {
        System.out.println("String: " + s);
    }
    public void printString(Object o) {
        System.out.println("Object: " + o);
    }
    static void main(String[] args) {
        StringPoly sp = new StringPoly();
        sp.printString("Hello"); //String: Hello
        sp.printString(new String("Hello")); //String: Hello
        sp.printString(null); //Object: null
        sp.printString(234); //Object: 234

    }
}
