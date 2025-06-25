package generics;

public class Client {
    public static void main(String[] args) {
        IntegerPrinter printer=new IntegerPrinter(10);
        StringPrinter p1=new StringPrinter("Gurmeet");
        printer.print();
        p1.print();
        Printer<Integer> g1=new Printer(12);
        g1.print();
        Printer<String> g2=new Printer("Sumit");
        g2.print();
        g2.printData(200);
        g2.printData("Varsha");
        Printer.printData1("Gurmeet Chahal");


    }
}
