package com.tnsif.Util;
import java.util.*;
public class InputHelper {
	public static int safeNextInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Please enter a valid integer: ");
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }

    public static long safeNextLong(Scanner sc) {
        while (!sc.hasNextLong()) {
            sc.next();
            System.out.print("Please enter a valid number: ");
        }
        long v = sc.nextLong();
        sc.nextLine();
        return v;
    }

    public static double safeNextDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Please enter a valid number: ");
        }
        double v = sc.nextDouble();
        sc.nextLine();
        return v;
    }

    public static String safeNextLine(Scanner sc) {
        return sc.nextLine().trim();
    }
}
