package pertemuan14;

public class CafeVisitor03 {
  public static void listVisitor(String... vistorNames) {
    System.out.print("Visitor name list: ");
    for (int i = 0; i < vistorNames.length; i++) {
      System.out.println("- " + vistorNames[i]);
    }
  }

  public static void main(String[] args) {
    listVisitor("Ali", "Budi", "Citra");
    listVisitor("Andi");
    listVisitor("Doni", "Eti", "Fahmi", "Galih");
  }
}
