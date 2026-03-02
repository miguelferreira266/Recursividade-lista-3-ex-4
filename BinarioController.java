package controller;

public class BinarioController 
{
  public String toBinario(int n) 
  {
    if (n < 2) return String.valueOf(n); 
    return toBinario(n / 2) + String.valueOf(n % 2); 
  }
}
