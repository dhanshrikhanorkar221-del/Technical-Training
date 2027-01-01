// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.ArrayList;

class ArrayListDemo {
   ArrayListDemo() {
   }

   public static void main(String[] var0) {
      ArrayList var1 = new ArrayList();
      var1.add("R");
      var1.add(120);
      var1.add("R");
      var1.add((Object)null);
      System.out.println(var1);
      var1.remove(2);
      System.out.println(var1);
      var1.add(2, "M");
      var1.add("N");
      System.out.println(var1);
      var1.removeAll(var1);
      System.out.println(var1);
   }
}
