package com.huerta.primitivetypes;

public class Exercise1 {
  public static void main(String[] args) {
    short num1 = 10;
    short num2 = 20;

    short result = (short) (num1 + num2);
    System.out.println(result);

    short num3 = 13;
    System.out.println(num3);

    int num4 = 13;
    // next line will cause an error
    // short num5 = num4;
  }
}
