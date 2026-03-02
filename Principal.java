package view;

import javax.swing.JOptionPane;
import controller.BinarioController;

public class Principal 
{
  public static void main(String[] args) 
  {
    BinarioController c = new BinarioController();
    int n = lerInt("0..2000", "Informe N (0..2000):", 0, 2000);
    String r = c.toBinario(n);
    JOptionPane.showMessageDialog(null, n + " em binário = " + r);
    System.exit(0);
  }
  private static int lerInt(String regra, String msg, int min, int max) {
    while (true) 
    {
      String s = JOptionPane.showInputDialog(msg);
      if (s == null) System.exit(0);
      try 
      {
        int v = Integer.parseInt(s);
        if (v >= min && v <= max) return v;
      } catch (Exception ignored) {}
      JOptionPane.showMessageDialog(null, "Entrada inválida. Regra: " + regra);
    }
  }
}
